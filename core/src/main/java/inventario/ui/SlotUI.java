package inventario.ui;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;

import inventario.InventoryManager;
import inventario.Slot;
import itemHandling.ItemInstance;

public class SlotUI extends Actor{

	private Slot slot;
	private boolean arrastrando = false;
	private float arrastrarX, arrastrarY;
	
	private BitmapFont bmf = new BitmapFont();
	private float anchoSlot,altoSlot,aumentoTamanio;
	
	private float posOriginalX,posOriginalY;
	
	public SlotUI(Slot slot) {
		super();
		this.slot = slot;
		anchoSlot = slot.getWidth();
		altoSlot = slot.getHeight();
		aumentoTamanio = (float) (slot.getHeight() + slot.getHeight()*0.1);
		
		setSize(anchoSlot,altoSlot);
		
		addListener(new InputListener() {
			@Override
		    public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
				anchoSlot = aumentoTamanio;
				altoSlot = aumentoTamanio;
		    }
		
		    @Override
		    public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
		    	anchoSlot=slot.getWidth();
				altoSlot=slot.getHeight();
		    }
			
		    public boolean touchDown(InputEvent event, float x, float y,
                                    int pointer, int button) {
			
				if (slot.isEmpty()) return false;

				arrastrando = true;
				arrastrarX = event.getStageX() - getX();
				arrastrarY = event.getStageY() - getY();
				getParent().toFront();
				toFront(); 
				InventoryManager.setItemSeleccionado(slot.getItem());;
				return true;
		    }

			@Override
		    public void touchDragged(InputEvent event,
			                        float x, float y,
			                        int pointer) {
				if (!arrastrando) return;
				setTouchable(Touchable.disabled);
				setPosition(
				    event.getStageX() - arrastrarX,
					event.getStageY() - arrastrarY
				);
		    }

		
		    public void touchUp(InputEvent event, float x, float y,
		                       int pointer, int button) {
		
				arrastrando = false;
					
				Stage stage = getStage();
				Actor hit = stage.hit(
					  event.getStageX(),
					  event.getStageY(),
					  true
			          );
					
				SlotUI targetUI = null;

				while (hit != null) {
					
					  if (hit instanceof SlotUI) {
					     targetUI = (SlotUI) hit;
					     break;
					  }
					     hit = hit.getParent();
				}
				if (targetUI != null) {
					  if(getSlot() != targetUI.getSlot()) {
					 InventoryManager.intercambio(getSlot(),targetUI.getSlot());
					  }
				}				
				setTouchable(Touchable.enabled);
				setPosition(posOriginalX,posOriginalY);
			}
			
		});
	}
	public void setPosSlotUI(float x, float y) {
		this.setPosition(x, y);
		posOriginalX = x;
		posOriginalY = y;
	}

	public void draw(Batch batch, float parentAlpha) {
		batch.draw(slot.getFondo_slot(), posOriginalX, posOriginalY, anchoSlot, altoSlot);
        
        ItemInstance item = slot.getItem();
        
        if (item != null) {
        	batch.draw(item.getDefinicion().getIconTexture(), getX(), getY(), anchoSlot, altoSlot);
            
            if(item.getDefinicion().stackeable && item.getCantidad()>1) {
	            bmf.draw(
				           batch,
				           "x"+ item.getCantidad(),
				           getX() + getWidth() - 28,
				           getY() + 18
				);
            } 
            if(item.getCantidad_mejoras() > 1) {
            	bmf.draw(
				           batch,
				           "+"+ item.getCantidad_mejoras(),
				           getX() + slot.getWidth() - 21,//getWidth() - 28,
				           getY() + slot.getHeight() - 5
				);
            }
            
        }
        
	}

	public Slot getSlot() {
		return slot;
	}
	
	
}
