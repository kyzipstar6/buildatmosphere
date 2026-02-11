package app;        
        
public class Atmosphere {        
    final String gravityUnit = "m/s^2";        
    final String pressureUnit = "kPa";        
   double gravity = 9.8;        
   double pressure = 101.325;         
   double temperature = 15.0;        
   double density = 1.225;        
   double viscosity = 1.81e-5;        
   double gas1per = 78.08;        
   double gas2per = 20.95;        
   double gas3per = 0.93;        
   double gas4per = 0.04;        
    String gas1nam = "Nitrogen";        
    String gas2nam = "Oxygen";        
    String gas3nam = "Argon";        
    String gas4nam = "Carbon Dioxide";        
    String id = "Earth";        
    public Atmosphere(double gravity, double pressure, double temperature, double density, double viscosity, double gas1per,         
    String gas1nam, double gas2per, String gas2nam, double gas3per, String gas3nam, double gas4per, String gas4nam, String id){        
        this.gravity = gravity;        
        this.pressure = pressure;        
        this.temperature = temperature;        
        this.density = density;        
        this.viscosity = viscosity;        
        this.gas1per = gas1per;        
        this.gas1nam = gas1nam;        
        this.gas2per = gas2per;        
        this.gas2nam = gas2nam;        
        this.gas3per = gas3per;        
        this.gas3nam = gas3nam;        
        this.gas4per = gas4per;        
        this.gas4nam = gas4nam;        
        this.id = id;        
    }        
   public Atmosphere(double gravity){        
    this.gravity = gravity;        
   }        
   public void setGravity(double gravity){        
    this.gravity = gravity;        
   }        
   public double getGravity(){        
    return gravity;        
   }        
   public String getID(){        
    return id;        
   }        
   public void setID(String id){        
    this.id = id;        
   }        
   public void setPressure(double pressure){        
    this.pressure = pressure;        
   }        
   public double getPressure(){        
    return pressure;        
   }        
   public void setTemperature(double temperature){        
    this.temperature = temperature;        
   }        
   public void setDensity(double density){        
    this.density = density;        
   }        
   public void setViscosity(double viscosity){        
    this.viscosity = viscosity;        
   }        
   public void setGasComposition(double gas1per, String gas1nam, double gas2per, String gas2nam, double gas3per, String gas3nam, double gas4per, String gas4nam){        
    this.gas1per = gas1per;        
    this.gas1nam = gas1nam;        
    this.gas2per = gas2per;        
    this.gas2nam = gas2nam;        
    this.gas3per = gas3per;        
    this.gas3nam = gas3nam;        
    this.gas4per = gas4per;        
    this.gas4nam = gas4nam;        
   }            
   public double getTemperature(){        
    return temperature;        
   }        
   public double getDensity(){        
    return density;        
   }        
   public double getViscosity(){        
    return viscosity;        
   }        
   public String getGasComposition(){        
    return gas1per + "% " + gas1nam + ", " + gas2per + "% " + gas2nam + ", " + gas3per + "% " + gas3nam + ", " + gas4per + "% " + gas4nam;        
   }        
   public void setAll(double gravity, double pressure, double temperature, double density, double viscosity, double gas1per,         
    String gas1nam, double gas2per, String gas2nam, double gas3per, String gas3nam, double gas4per, String gas4nam, String id){        
        this.gravity = gravity;        
        this.pressure = pressure;        
        this.temperature = temperature;        
        this.density = density;        
        this.viscosity = viscosity;        
        this.gas1per = gas1per;        
        this.gas1nam = gas1nam;        
        this.gas2per = gas2per;        
        this.gas2nam = gas2nam;        
        this.gas3per = gas3per;        
        this.gas3nam = gas3nam;        
        this.gas4per = gas4per;        
        this.gas4nam = gas4nam;        
        this.id = id;        
   }        
   public String [] getAll(){        
    String [] all = {gravity + "", pressure + "", temperature + "", density + "", viscosity + "", gas1per + "", gas1nam, gas2per + "", gas2nam, gas3per + "", gas3nam, gas4per + "", gas4nam, id};        
    return all;        
   }        
           
}        
