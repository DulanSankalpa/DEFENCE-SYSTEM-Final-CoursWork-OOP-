/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Demo;

import java.util.ArrayList;
import javax.lang.model.SourceVersion;

/**
 *
 * @author user
 */
interface DefenceObseverbleInterface {
    public void UpdateButtons();
    public void getMsgMain(String msg);
    public void AreaClear(boolean clear);
    public void setPosition(int position);
}
class DefenceObsevrble implements DefenceObseverbleInterface{
    int position;
    
    private final ArrayList<DefenceObsever>obseverList=new ArrayList<>();
    public void addDefenceObsever(DefenceObsever dov){
        obseverList.add(dov);
    }

    @Override
    public void UpdateButtons() {
       
    }


    @Override
    public void getMsgMain(String msg) {
        for (DefenceObsever defenceObsever : obseverList) {
            defenceObsever.getMsgMain(msg);
        }
    }

    @Override
    public void AreaClear(boolean clear) {
        for (DefenceObsever defenceObsever : obseverList) {
            defenceObsever.AreaClearLabel(clear);
        }
    }

    @Override
    public void setPosition(int position) {
        if(this.position!=position){
            this.position=position;
            notifyDefence();
        }
    }
    public void notifyDefence(){
        for (DefenceObsever defenceObsever : obseverList) {
            defenceObsever.Update(position);
            UpdateButtons();
        }
    }
    
}


public class Defence{
    public static void main(String[] args) {
        DefenceObsevrble dob=new DefenceObsevrble();
        dob.addDefenceObsever(new Helicopter());
        new MainController(dob).setVisible(true);
    }
}