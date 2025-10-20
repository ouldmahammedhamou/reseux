/* ******************************************************
 * Simovies - Eurobot 2015 Robomovies Simulator.
 * Copyright (C) 2014 <Binh-Minh.Bui-Xuan@ens-lyon.org>.
 * GPL version>=3 <http://www.gnu.org/licenses/>.
 * $Id: algorithms/BrainCanevas.java 2014-10-19 buixuan.
 * ******************************************************/
package algorithms;

import robotsimulator.Brain;
import characteristics.IFrontSensorResult;
import characteristics.Parameters;

public class BrainCanevas extends Brain {
  public BrainCanevas() { super(); }

  public void activate() {
    //---PARTIE A MODIFIER/ECRIRE---//
    move();
    sendLogMessage("BrainCanevas activé - Mode agressif !");
  }
  public void step() {
    //---PARTIE A MODIFIER/ECRIRE---//
    // Tirer dans toutes les directions pour maximiser les chances de toucher
    if (Math.random() < 0.8) { // 80% de chance de tirer à chaque step !
      fire(Math.random() * Math.PI * 2); // Tir dans une direction aléatoire
      sendLogMessage("Tir destructeur !");
    }
    
    if (detectFront().getObjectType()==IFrontSensorResult.Types.NOTHING) {
      move();
    } else {
      // Si obstacle détecté, tirer et tourner
      fire(getHeading());
      stepTurn(Parameters.Direction.RIGHT);
      sendLogMessage("Obstacle détecté - Tir et rotation !");
    }
  }
}
