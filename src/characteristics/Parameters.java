/* ******************************************************
 * Simovies - Eurobot 2015 Robomovies Simulator.
 * Copyright (C) 2014 <Binh-Minh.Bui-Xuan@ens-lyon.org>.
 * GPL version>=3 <http://www.gnu.org/licenses/>.
 * $Id: characteristics/Parameters.java 2014-10-19 buixuan.
 * ******************************************************/
package characteristics;

public class Parameters {
  //---------------------------//
  //---HARD-CODED-PARAMETERS---//
  //---------------------------//
  public static enum Direction { LEFT, RIGHT };
  public static final double EAST = 0, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             WEST = Math.PI,
                             SOUTH = 0.5*Math.PI,
                             NORTH = -0.5*Math.PI,
                             RIGHTTURNFULLANGLE = 0.5*Math.PI, //value set according to screen pixel coordinate reference
                             LEFTTURNFULLANGLE = -0.5*Math.PI;

  //-----------------------//
  //---TEAM-A-PARAMETERS---//
  //-----------------------//
  public static final String teamAName = "KD Runners";
  public static final String teamAMainBotBrainClassName = "algorithms.BootingBerzerk"; //class given by name; is supposed to extends robotsimulator.Brain
  public static final String teamAMainBotAvatar = "avatars/cyclope.png"; //path relative to location of ant build.xml file
  public static final double teamAMainBotRadius = 50, //1 unit = 1mm, body radius
                             teamAMainBotFrontalDetectionRange = 300, //1 unit = 1mm, range of frontal sensor
                             teamAMainBotFrontalDetectionAngle = 0, //UNUSED AT THE MOMENT, frontal sensor detection angle is suppoed to be absolute
                             teamAMainBotSpeed = 10, // Vitesse ultra-rapide !
                             teamAMainBotStepTurnAngle = 0.01*Math.PI, //trigonometric unit, angle performed at step turn action
                             teamAMainBotHealth = 2000, // Santé énorme pour survivre à tout !
                             teamAMainBot1InitX = 200, //1 unit = 1mm, coordinate of central point
                             teamAMainBot1InitY = 800, //1 unit = 1mm, coordinate of central point
                             teamAMainBot1InitHeading = EAST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamAMainBot2InitX = 200, //1 unit = 1mm, coordinate of central point
                             teamAMainBot2InitY = 1000, //1 unit = 1mm, coordinate of central point
                             teamAMainBot2InitHeading = EAST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamAMainBot3InitX = 200, //1 unit = 1mm, coordinate of central point
                             teamAMainBot3InitY = 1200, //1 unit = 1mm, coordinate of central point
                             teamAMainBot3InitHeading = EAST; //clockwise trigonometric unit, according to screen pixel coordinate reference

  public static final String teamASecondaryBotBrainClassName = "algorithms.BrainCanevas"; //class given by name; is supposed to extends robotsimulator.Brain
  public static final String teamASecondaryBotAvatar = "avatars/clumpsy.png"; //path relative to location of ant build.xml file
  public static final double teamASecondaryBotRadius = 50, //1 unit = 1mm, body radius
                             teamASecondaryBotFrontalDetectionRange = 500, //1 unit = 1mm, range of frontal sensor
                             teamASecondaryBotFrontalDetectionAngle = 0, //UNUSED AT THE MOMENT, frontal sensor detection angle is suppoed to be absolute
                             teamASecondaryBotSpeed = 15, // Vitesse encore plus rapide !
                             teamASecondaryBotStepTurnAngle = 0.01*Math.PI, //trigonometric unit, angle performed at step turn action
                             teamASecondaryBotHealth = 1500, // Santé énorme pour les robots secondaires !
                             teamASecondaryBot1InitX = 500, //1 unit = 1mm, coordinate of central point
                             teamASecondaryBot1InitY = 800, //1 unit = 1mm, coordinate of central point
                             teamASecondaryBot1InitHeading = EAST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamASecondaryBot2InitX = 500, //1 unit = 1mm, coordinate of central point
                             teamASecondaryBot2InitY = 1200, //1 unit = 1mm, coordinate of central point
                             teamASecondaryBot2InitHeading = EAST; //clockwise trigonometric unit, according to screen pixel coordinate reference
  
  //-----------------------//
  //---TEAM-B-PARAMETERS---//
  //-----------------------//
  public static final String teamBName = "Fantom Danger";
  public static final String teamBMainBotBrainClassName = "algorithms.Mule"; //class given by name; is supposed to extends robotsimulator.Brain
  public static final String teamBMainBotAvatar = "avatars/hollowee.png"; //path relative to location of ant build.xml file
  public static final double teamBMainBotRadius = 50, //1 unit = 1mm, body radius
                             teamBMainBotFrontalDetectionRange = 300, //1 unit = 1mm, range of frontal sensor
                             teamBMainBotFrontalDetectionAngle = 0, //UNUSED AT THE MOMENT, frontal sensor detection angle is suppoed to be absolute
                             teamBMainBotSpeed = 0.1, // Vitesse ultra-lente !
                             teamBMainBotStepTurnAngle = 0.01*Math.PI, //trigonometric unit, angle performed at step turn action
                             teamBMainBotHealth = 1, // Santé ridiculement faible !
                             teamBMainBot1InitX = 1500, // Rapproché de 2800 à 1500
                             teamBMainBot1InitY = 800, //1 unit = 1mm, coordinate of central point
                             teamBMainBot1InitHeading = WEST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamBMainBot2InitX = 1500, // Rapproché de 2800 à 1500
                             teamBMainBot2InitY = 1000, //1 unit = 1mm, coordinate of central point
                             teamBMainBot2InitHeading = WEST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamBMainBot3InitX = 1500, // Rapproché de 2800 à 1500
                             teamBMainBot3InitY = 1200, //1 unit = 1mm, coordinate of central point
                             teamBMainBot3InitHeading = WEST; //clockwise trigonometric unit, according to screen pixel coordinate reference

  public static final String teamBSecondaryBotBrainClassName = "algorithms.Mule"; //class given by name; is supposed to extends robotsimulator.Brain
  public static final String teamBSecondaryBotAvatar = "avatars/fannyExplorer.png"; //path relative to location of ant build.xml file
  public static final double teamBSecondaryBotRadius = 50, //1 unit = 1mm, body radius
                             teamBSecondaryBotFrontalDetectionRange = 500, //1 unit = 1mm, range of frontal sensor
                             teamBSecondaryBotFrontalDetectionAngle = 0, //UNUSED AT THE MOMENT, frontal sensor detection angle is suppoed to be absolute
                             teamBSecondaryBotSpeed = 0.05, // Vitesse encore plus lente !
                             teamBSecondaryBotStepTurnAngle = 0.01*Math.PI, //trigonometric unit, angle performed at step turn action
                             teamBSecondaryBotHealth = 1, // Santé encore plus faible !
                             teamBSecondaryBot1InitX = 1200, // Rapproché de 2500 à 1200
                             teamBSecondaryBot1InitY = 800, //1 unit = 1mm, coordinate of central point
                             teamBSecondaryBot1InitHeading = WEST, //clockwise trigonometric unit, according to screen pixel coordinate reference
                             teamBSecondaryBot2InitX = 1200, // Rapproché de 2500 à 1200
                             teamBSecondaryBot2InitY = 1200, //1 unit = 1mm, coordinate of central point
                             teamBSecondaryBot2InitHeading = WEST; //clockwise trigonometric unit, according to screen pixel coordinate reference
  
  //-----------------------//
  //---BULLET-PARAMETERS---//
  //-----------------------//
  public static final double bulletVelocity=10,
                             bulletDamage=100, // Augmenté à 100 pour tuer instantanément !
                             bulletRadius=5,
                             bulletRange=1000;
  public static final int bulletFiringLatency=5; // Réduit de 20 à 5 pour tirer plus rapidement
}
