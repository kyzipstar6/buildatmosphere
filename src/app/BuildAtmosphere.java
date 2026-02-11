package app;      
      
import java.util.concurrent.atomic.AtomicReference;      
      
      
import java.util.Random;      
import java.util.Stack;      
      
import javafx.scene.control.*;      
import javafx.application.*;      
import javafx.stage.*;      
import javafx.scene.paint.Color;      
import javafx.scene.layout.*;      
import javafx.geometry.Insets;      
import javafx.scene.image.Image;      
import javafx.scene.image.ImageView;      
import javafx.scene.Scene;      
import javafx.scene.input.KeyEvent;      
import javafx.scene.input.KeyCode;      
import javafx.scene.input.MouseEvent;      
      
      
import javafx.animation.Timeline;      
      
import java.util.concurrent.atomic.AtomicBoolean;      
import javafx.util.Duration;      
import javafx.animation.Animation;      
import javafx.animation.KeyFrame;      
      
import java.nio.file.Files;      
import java.util.Arrays;      
import java.io.*;   
   
import java.util.List;      
import java.util.ArrayList;      
      
import java.util.concurrent.atomic.AtomicInteger;      
      
import app.Atmosphere;      
      
public class BuildAtmosphere extends Application {      
    public void start (Stage stg){      
        Pane tb = new Pane();      
        BorderPane bp = new BorderPane();      
        tb.setPrefSize(1200,700);      
              
        Image object1= new Image("buildatmosphere/files/imgs/clock.png");      
        Image object2 = new Image("buildatmosphere/files/imgs/table.png");      
        Image background = new Image("buildatmosphere/files/imgs/space.png");      
      
        ImageView table = new ImageView(object2);      
        ImageView object = new ImageView(object1);      
      
        List <Image> possibleobjects = new ArrayList<>();      
        possibleobjects.add(object1);        possibleobjects.add(object2);      
      
        AtomicReference<Image> currentScene = new AtomicReference<>(background);      
        AtomicReference<Image> currentTable = new AtomicReference<>(object2);      
        AtomicReference<Image> currentObject = new AtomicReference<>(object1);      
      
        List <AtomicReference<Image>> possibleobjectsrefs = new ArrayList<>();      
      
        List <ImageView> currentObjectViews = new ArrayList<>();      
        currentObjectViews.add(table); currentObjectViews.add(object);      
      
        possibleobjectsrefs.add(currentTable); possibleobjectsrefs.add(currentObject);      
        BackgroundImage bgi = new BackgroundImage(background, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);      
        bp.setBackground(new Background(bgi));      
             
      
              
        table.setLayoutX(100); table.setFitHeight(500); table.setFitWidth(800);table.setLayoutY(400);      
        tb.getChildren().addAll(currentObjectViews);      
              
              
              
        object.setLayoutX(500); object.setFitHeight(200); object.setFitWidth(200);      
              
        Atmosphere at1 = new Atmosphere(9.8);      
        Atmosphere at2 = new Atmosphere(3.7);      
      
        double curgravity = at2.getGravity();      
        ImageView [] movab = {table, object};      
        AtomicInteger curmove = new AtomicInteger(-1);      
        AtomicReference<Double> currentGravity = new AtomicReference<>(curgravity);      
        AtomicReference<Atmosphere> currentAtmosphere = new AtomicReference<>(at1);      
        for(ImageView img : movab){      
            img.setOnMouseClicked(e -> {      
                curmove.set(java.util.Arrays.asList(movab).indexOf(img));      
                new Timeline(new KeyFrame(Duration.millis(1000), ev -> {      
                    curmove.set(-1);      
                })).play();      
            });      
                
        }      
        Timeline atmosphericaleffects = new Timeline(new KeyFrame(Duration.millis(50), e -> {      
            for (int i = 0; i < currentObjectViews.size(); i++) {      
                int updpersec = 1000/50;      
                 double actgrav = currentAtmosphere.get().getGravity();      
                int fi = i;      
                if(currentObjectViews.get(fi).getLayoutY() < 550){      
                if(fi!=curmove.get())currentObjectViews.get(fi).setLayoutY(currentObjectViews.get(fi).getLayoutY() + actgrav);      
            }      
        }      
        }));      
        tb.addEventFilter(MouseEvent.MOUSE_MOVED, e -> {      
            if (curmove.get() != -1) {      
                movab[curmove.get()].setLayoutX(e.getX()-50);      
                movab[curmove.get()].setLayoutY(e.getY() -50);      
            }      
        });      
        tb.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> {      
            if (curmove.get() != -1) {      
                movab[curmove.get()].setLayoutX(e.getX()-50);      
                movab[curmove.get()].setLayoutY(e.getY() -50);      
            }      
        });      
        MenuBar mb = buildMenuBar(atmosphericaleffects, currentGravity, currentAtmosphere, possibleobjects,       
        possibleobjectsrefs, currentObjectViews, tb,bp, currentScene);      
        mb.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> {      
            mb.setOpacity(1);      
        });      
        mb.addEventFilter(MouseEvent.MOUSE_EXITED, e -> {      
            mb.setOpacity(0);      
        });      
        bp.setTop(mb);      
        atmosphericaleffects.setCycleCount(5000);      
        StackPane atmosinfo = buildAtmosphereDescription(currentAtmosphere);      
        atmosinfo.setLayoutX(950); atmosinfo.setLayoutY(100);      
        tb.getChildren().add(atmosinfo);      
        bp.setCenter(tb);      
        stg.setScene(new Scene(bp));      
        stg.setOnCloseRequest(e -> {      
            saveLastAtmosphere(currentAtmosphere.get(), currentScene);      
            saveAllObjects(possibleobjectsrefs);      
        });      
        stg.show();      
        new Timeline(new KeyFrame(Duration.millis(11000), e -> {      
            loadLastAtmosphere(currentAtmosphere.get(), currentScene); stg.setTitle(currentAtmosphere.get().getID() + " Atmosphere");      
        }),      
        //    private void loadAllObjects( List<AtomicReference<Image>> possibleobjectsrefs, List <Image> loadedobjects,      
        //List <ImageView> currentObjectViews, Pane tb){      
      
        new KeyFrame(Duration.millis(25000), e -> {      
            BackgroundImage bgj = new BackgroundImage(currentScene.get(), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);      
            bp.setBackground(new Background(bgj));    
            System.out.println("Loaded last atmosphere and background");     
            Platform.runLater(() -> {      
            loadAllObjects(possibleobjectsrefs, possibleobjects, currentObjectViews, tb);              
            });      
        })).play();      
      
    }      
    private MenuBar buildMenuBar(Timeline atmosphericaleffects, AtomicReference<Double> currentGravity, AtomicReference<Atmosphere> currentAtmosphere,      
     List<Image> possibleobjects, List <AtomicReference<Image>> possibleobjectsrefs, List <ImageView> currentObjectViews, Pane tb,      
     BorderPane bp, AtomicReference<Image> currentScene){ {      
        MenuBar mb = new MenuBar();      
        Menu simulation = new Menu("Simulation");      
        Menu build = new Menu("Atmosphere");      
        MenuItem start = new MenuItem("Start");      
        MenuItem stop = new MenuItem("Stop");      
        MenuItem buildat = new MenuItem("Build Atmosphere");      
      
        Atmosphere earthatmos = new Atmosphere(9.8, 101.325, 15.0, 1.225, 1.81e-5, 78.08, "Nitrogen", 20.95, "Oxygen", 0.93, "Argon", 0.04, "Carbon Dioxide", "Earth");      
        Atmosphere marsatmos = new Atmosphere(3.7, 0.0000000000000000000000000000000000000000001, -63.0, 0.02, 1.81e-5, 95.0, "Carbon Dioxide", 2.7, "Nitrogen", 1.6, "Argon", 0.3, "Oxygen", "Mars");      
        MenuItem setmarsatmos = new MenuItem("Set Martian atmosphere");      
        MenuItem setearthatmos = new MenuItem("Set Earth atmosphere");      
        MenuItem setmercuryatmos = new MenuItem("Set Mercurian atmosphere");      
        MenuItem setvenusatmos = new MenuItem("Set Venusian atmosphere");      
        MenuItem setiuppiteratmos = new MenuItem("Set Iuppiter atmosphere");      
        MenuItem setsaturnatmos = new MenuItem("Set Saturn atmosphere");      
        MenuItem seturanusatmos = new MenuItem("Set Uranian atmosphere");      
        MenuItem setneptunatmos = new MenuItem("Set Neptunian atmosphere");      
      
        MenuItem setObjects = new MenuItem("Set objects");      
        MenuItem setOutdoor = new MenuItem("Set outdoor");      
      
      
        Atmosphere mercAtmosphere = new Atmosphere(3.7, 0.0000000000000000000000000000000000000000001, 167.0, 0.0000000000000000000000000000000000000000001,      
        1.81e-5, 42.0, "Oxygen", 42.0, "Sodium", 16.0, "Hydrogen", 0.0000000000000000000000000000000000000000001, "Carbon Dioxide"      
        , "Mercury");      
        Atmosphere venusAtmosphere = new Atmosphere(8.87, 9200.0, 464.0, 65.0,      
         1.81e-5, 96.5, "Carbon Dioxide", 3.5, "Nitrogen", 0.015,       
         "Sulfur Dioxide", 0.015, "Argon", "Venus");      
         Atmosphere iuppiterAtmosphere = new Atmosphere(24.79, 100000.0, -145.0, 0.16,      
         1.81e-5, 90.0, "Hydrogen", 10.0, "Helium", 0.3, "Methane", 0.7, "Ammonia", "Iuppiter");      
         Atmosphere saturnAtmosphere = new Atmosphere(10.44, 140000.0, -178.0, 0.19,      
         1.81e-5, 96.0, "Hydrogen", 3.0, "Helium", 0.4, "Methane", 0.6, "Ammonia", "Saturn");      
            Atmosphere uranusAtmosphere = new Atmosphere(8.69, 110000.0, -195.0, 0.42,      
            1.81e-5, 83.0, "Hydrogen", 15.0, "Helium", 2.0, "Methane", 0.3, "Ammonia", "Uranus");      
            Atmosphere neptuneAtmosphere = new Atmosphere(11.15, 110000.0, -200.0, 0.45,      
            1.81e-5, 80.0, "Hydrogen", 19.0, "Helium", 1.5, "Methane", 0.5, "Ammonia", "Neptune");      
      
        setmarsatmos.setOnAction(e -> {      
            currentGravity.set(marsatmos.getGravity());      
            currentAtmosphere.set(marsatmos);      
        });      
        setearthatmos.setOnAction(e -> {      
            currentGravity.set(earthatmos.getGravity());      
            currentAtmosphere.set(earthatmos);      
        });      
        setmercuryatmos.setOnAction(e -> {      
            currentGravity.set(mercAtmosphere.getGravity());      
            currentAtmosphere.set(mercAtmosphere);      
        });      
        setvenusatmos.setOnAction(e -> {      
            currentGravity.set(venusAtmosphere.getGravity());      
            currentAtmosphere.set(venusAtmosphere);      
        });      
        setiuppiteratmos.setOnAction(e -> {      
            currentGravity.set(iuppiterAtmosphere.getGravity());      
            currentAtmosphere.set(iuppiterAtmosphere);      
        });      
        setsaturnatmos.setOnAction(e -> {      
            currentGravity.set(saturnAtmosphere.getGravity());      
            currentAtmosphere.set(saturnAtmosphere);      
        });      
        seturanusatmos.setOnAction(e -> {      
            currentGravity.set(uranusAtmosphere.getGravity());      
            currentAtmosphere.set(uranusAtmosphere);      
        });      
        setneptunatmos.setOnAction(e -> {      
            currentGravity.set(neptuneAtmosphere.getGravity());      
            currentAtmosphere.set(neptuneAtmosphere);      
        });      
        buildat.setOnAction(e -> {      
            Atmosphere customAtm = buildCustomAtmospherePrompt();      
            currentGravity.set(customAtm.getGravity());      
            currentAtmosphere.set(customAtm);      
        });       
        setObjects.setOnAction(e -> {      
            setAddObjects(possibleobjects, possibleobjectsrefs, currentObjectViews, tb);      
        });      
        setOutdoor.setOnAction(e -> {      
            Image bg = setBackgroundImage(currentAtmosphere.get(), bp, currentScene);      
            if(bg!=null){      
                currentScene.set(bg);      
            }      
        });      
      
        start.setOnAction(e -> atmosphericaleffects.play());      
        stop.setOnAction(e -> atmosphericaleffects.pause());      
        simulation.getItems().addAll(start, stop,setObjects, setOutdoor);      
        build.getItems().addAll(buildat, setmarsatmos, setearthatmos, setmercuryatmos, setvenusatmos, setiuppiteratmos, setsaturnatmos, seturanusatmos, setneptunatmos);      
        mb.getMenus().addAll(simulation, build);      
        mb.setOpacity(0);      
        mb.setStyle("-fx-background-color: transparent;");      
        return mb;      
    }      
    }      
    private void setAddObjects(List<Image> possibleobjects, List <AtomicReference<Image>> possibleobjectsrefs,      
     List <ImageView> allviews, Pane tb){      
        Stage stg = new Stage();      
        stg.setTitle("Set objects");      
        VBox vb = new VBox(10);      
        ToggleGroup tg = new ToggleGroup();      
        for(int i = 0; i < possibleobjects.size(); i++){      
            int fi= i;      
            AtomicReference<Image> imgref = possibleobjectsrefs.get(i);      
            RadioButton rb = new RadioButton("Object " + (i+1));      
            rb.setToggleGroup(tg);      
            rb.setOnAction(e -> {      
                possibleobjectsrefs.get(fi).set(possibleobjects.get(fi));      
            });      
            Button loadimg = new Button("Load custom image");      
            loadimg.setOnAction(e -> {      
                FileChooser fc = new FileChooser();      
                fc.setTitle("Select object image");      
                File selectedFile = fc.showOpenDialog(stg);      
                if (selectedFile != null) {      
                    try {      
                        Image customimg = new Image(new FileInputStream(selectedFile));      
                        possibleobjectsrefs.get(fi).set(customimg);      
                    } catch (FileNotFoundException ex) {      
                        ex.printStackTrace();      
                    }      
                }      
            });      
            vb.getChildren().add(new HBox(rb, loadimg));      
        }      
        Button addobject = new Button("Add object");      
        addobject.setOnAction(e -> {      
            Image customimg = new Image("file:imgs/null.png");      
            AtomicReference<Image> newobjref = new AtomicReference<>(customimg);      
            FileChooser fc = new FileChooser();      
            fc.setTitle("Select object image");      
            File selectedFile = fc.showOpenDialog(stg);      
            if (selectedFile != null) {      
                try {      
                    newobjref.set(new Image(new FileInputStream(selectedFile)));      
                    possibleobjects.add(newobjref.get());      
                    AtomicReference<Image> customimgref = new AtomicReference<>(newobjref.get());      
                    possibleobjectsrefs.add(newobjref);      
                } catch (FileNotFoundException ex) {      
                    ex.printStackTrace();      
                }      
            }      
            TextField [] dimensionsInputs = {new TextField(), new TextField()};      
            Label [] lbls = {new Label(), new Label()};      
            for(int i = 0; i < dimensionsInputs.length; i++){      
                  
            if(i%2==0){ lbls[i].setText("Width:");dimensionsInputs[i].setText("120");}      
             else {lbls[i].setText("Height:");dimensionsInputs[i].setText("120");}      
                  
        }      
        Button applyobj = new Button("Apply This Object");      
        applyobj.setOnAction(e2 -> {      
            new File("files").mkdirs();      
            try {      
                double width = Double.parseDouble(dimensionsInputs[0].getText());      
                double height = Double.parseDouble(dimensionsInputs[1].getText());      
                FileWriter fw = new FileWriter("files/customobjectssizes.txt",true);      
                fw.write(String.join(",", dimensionsInputs[0].getText(), dimensionsInputs[1].getText()));      
                fw.close();      
                ImageView newobjview = new ImageView(newobjref.get());      
                newobjview.setFitWidth(width);      
                newobjview.setFitHeight(height);      
                tb.getChildren().add(newobjview);      
                allviews.add(newobjview);      
            } catch (IOException ex) {      
                ex.printStackTrace();      
            }      
        });      
        HBox hb = new HBox(10, lbls[0], dimensionsInputs[0], lbls[1], dimensionsInputs[1], applyobj);      
        vb.getChildren().add(hb);      
                  
        });      
        Button removeobject = new Button("Remove last object");      
        removeobject.setOnAction(e -> {      
            if(possibleobjectsrefs.size()>0){      
                possibleobjectsrefs.remove(possibleobjectsrefs.size()-1);      
                possibleobjects.remove(possibleobjects.size()-1);      
                allviews.remove(allviews.size()-1);      
                tb.getChildren().remove(tb.getChildren().size()-1);      
            }      
        });      
        vb.getChildren().addAll(addobject,removeobject);      
        StackPane sp = new StackPane(vb);      
        sp.setPadding(new Insets(20));      
        Scene scene = new Scene((possibleobjectsrefs.size()>5)?new ScrollPane(sp):sp, 400, 400);      
        stg.setScene(scene);      
        stg.show();      
    }      
    private void saveAllObjects(List<AtomicReference<Image>> possibleobjectsrefs){      
        try {      
            new File("files").mkdirs();      
            FileWriter fw = new FileWriter("files/customobjects.txt");      
            for(AtomicReference<Image> imgref : possibleobjectsrefs){      
                fw.write(imgref.get().toURI() + "\n");      
            }      
            fw.close();      
        } catch (IOException e) {      
            e.printStackTrace();      
        }      
    }      
    private void loadAllObjects( List<AtomicReference<Image>> possibleobjectsrefs, List <Image> loadedobjects,List <ImageView> currentObjectViews, Pane tb){      
              
        try {      
            List<String> lines = Files.readAllLines(new File("files/customobjects.txt").toPath());      
            for(String line : lines){   
                System.out.println("Loading object from: " + line);    
                loadedobjects.add(new Image(line));      
                possibleobjectsrefs.add(new AtomicReference<>(new Image(line)));      
            }      
            List<String> sizes = Files.readAllLines(new File("files/customobjectssizes.txt").toPath());      
            for(String line : sizes){      
               double width = Double.parseDouble(line.split(",")[0]);      
               double height = Double.parseDouble(line.split(",")[1]);      
               ImageView newobjview = new ImageView(loadedobjects.get(loadedobjects.size()-1));      
               newobjview.setFitWidth(width);      
               newobjview.setFitHeight(height);      
               currentObjectViews.add(newobjview);      
               tb.getChildren().add(newobjview);      
            }      
        } catch (IOException e) {      
            e.printStackTrace();      
        }      
             
    }      
    private Image setBackgroundImage(Atmosphere at, BorderPane bp, AtomicReference<Image> currentScene){      
        Stage stg = new Stage();      
        BorderPane tempbp = new BorderPane();      
        TextField pathfield = new TextField();      
        Button apply = new Button("Apply");      
        Button choosefile = new Button("Choose file");      
        HBox hb = new HBox(10, pathfield, choosefile);      
        VBox vb = new VBox(10, hb, apply);      
        choosefile.setOnAction(e -> {      
            FileChooser fc = new FileChooser();      
            fc.setTitle("Select background image");      
            File selectedFile = fc.showOpenDialog(stg);      
            if (selectedFile != null) {      
                pathfield.setText(selectedFile.getAbsolutePath());      
            }      
        });      
        apply.setOnAction(e -> {      
            stg.close();      
        });      
        tempbp.setCenter(vb);      
        stg.setScene(new Scene(tempbp, 400, 150));      
        stg.showAndWait();      
        try { bp.setBackground(new Background(new BackgroundImage(new Image(new FileInputStream(pathfield.getText())), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT)));      
            currentScene.set(new Image(new FileInputStream(pathfield.getText())));      
                    saveLastAtmosphere(at, currentScene);      
      
            return new Image(new FileInputStream(pathfield.getText()));      
                 
        } catch (FileNotFoundException e) {      
            e.printStackTrace();      
            return null;      
        }      
      
    }      
    private StackPane buildAtmosphereDescription(AtomicReference<Atmosphere> at){      
        Label title = new Label(at.get().getID() + " Atmosphere");      
        Label gravity = new Label("Gravity: " + at.get().getGravity() + " " + at.get().gravityUnit);      
        Label pressure = new Label("Pressure: " + at.get().getPressure() + " " + at.get().pressureUnit);      
        Label temperature = new Label("Temperature: " + at.get().getTemperature() + " °C");      
        Label density = new Label("Density: " + at.get().getDensity() + " kg/m^3");      
        Label viscosity = new Label("Viscosity: " + at.get().getViscosity() + " kg/(m·s)");      
        Label gases = new Label("Gas Composition: " + at.get().getGasComposition());      
        Label [] labels = {title, gravity, pressure, temperature, density, viscosity, gases};      
        for(Label l : labels){      
            l.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");      
        }      
        VBox vb = new VBox(10, title, gravity, pressure, temperature, density, viscosity, gases);      
        vb.setPadding(new Insets(20));      
        StackPane sp = new StackPane(vb);      
        sp.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> {      
            sp.setVisible(true);      
        });      
         sp.addEventFilter(MouseEvent.MOUSE_EXITED, e -> {      
            sp.setVisible(false);      
         });      
        Timeline keeplabelsupdated = new Timeline(new KeyFrame(Duration.millis(1000), e -> {      
            title.setText(at.get().getID() + " Atmosphere");      
            gravity.setText("Gravity: " + at.get().getGravity() + " " + at.get().gravityUnit);      
            pressure.setText("Pressure: " + at.get().getPressure() + " " + at.get().pressureUnit);      
            temperature.setText("Temperature: " + at.get().getTemperature() + " °C");      
            density.setText("Density: " + at.get().getDensity() + " kg/m^3");      
            viscosity.setText("Viscosity: " + at.get().getViscosity() + " kg/(m·s)");      
            gases.setText("Gas Composition: " + at.get().getGasComposition());      
        }));      
        keeplabelsupdated.setCycleCount(Timeline.INDEFINITE);      
        keeplabelsupdated.play();      
        return sp;      
    }      
    public void loadLastAtmosphere(Atmosphere at, AtomicReference<Image> currentScene){      
        try {      
            List<String> lines = Files.readAllLines(new File("files/lastatmosphere.txt").toPath());      
            String id = lines.get(0);      
            double gravity = Double.parseDouble(lines.get(1));      
            double pressure = Double.parseDouble(lines.get(2));      
            double temperature = Double.parseDouble(lines.get(3));      
            double density = Double.parseDouble(lines.get(4));      
            double viscosity = Double.parseDouble(lines.get(5));      
            String[] gascomp = lines.get(6).split(", ");      
            double gas1per = Double.parseDouble(gascomp[0].split(" ")[0]);      
            String gas1nam = gascomp[0].split(" ")[1];      
            double gas2per = Double.parseDouble(gascomp[1].split(" ")[0]);      
            String gas2nam = gascomp[1].split(" ")[1];      
            double gas3per = Double.parseDouble(gascomp[2].split(" ")[0]);      
            String gas3nam = gascomp[2].split(" ")[1];      
            double gas4per = Double.parseDouble(gascomp[3].split(" ")[0]);      
            String gas4nam = gascomp[3].split(" ")[1];      
            at.setAll(gravity, pressure, temperature, density, viscosity, gas1per, gas1nam, gas2per, gas2nam, gas3per, gas3nam, gas4per, gas4nam, id);      
            currentScene.set(new Image(new FileInputStream(lines.get(7))));      
        } catch (IOException e) {      
            e.printStackTrace();      
        }      
    }      
    public void saveLastAtmosphere(Atmosphere at, AtomicReference<Image> currentScene){      
        try  {      
           new File("\\files").mkdirs();      
            FileWriter fw = new FileWriter("files/lastatmosphere.txt");      
            fw.write(at.getID() + "\n");      
            fw.write(at.getGravity() + "\n");      
            fw.write(at.getPressure() + "\n");      
            fw.write(at.getTemperature() + "\n");      
            fw.write(at.getDensity() + "\n");      
            fw.write(at.getViscosity() + "\n");      
            fw.write(at.getGasComposition() + "\n");      
            fw.write(currentScene.get().getUrl() + "\n");      
            fw.close();      
        } catch (IOException e) {      
            e.printStackTrace();}      
        }      
    public Atmosphere buildCustomAtmospherePrompt(){      
        Stage stg = new Stage();      
        stg.setTitle("Build Custom Atmosphere");      
        VBox vb = new VBox(10);      
        String [] fields = {"Gravity (m/s^2)", "Pressure (kPa)", "Temperature (°C)", "Density (kg/m^3)", "Viscosity (kg/(m·s))", "Gas 1 percentage (%)", "Gas 1 name", "Gas 2 percentage (%)", "Gas 2 name", "Gas 3 percentage (%)", "Gas 3 name", "Gas 4 percentage (%)", "Gas 4 name","Atmosphere name"};      
        TextField [] textFields = new TextField[fields.length];      
        Atmosphere defaultAtm = new Atmosphere(9.8, 101.325, 15.0, 1.225, 1.81e-5, 78.08, "Nitrogen", 20.95, "Oxygen", 0.93, "Argon", 0.04, "Carbon Dioxide", "Earth");      
        String [] defaultValues = defaultAtm.getAll();      
        for(int i = 0; i < fields.length; i++){      
            Label lbl = new Label(fields[i]);      
            TextField tf = new TextField(defaultValues[i]);      
            textFields[i] = tf;      
            HBox hb = new HBox(10, lbl, tf);      
            vb.getChildren().add(hb);      
        }      
        Button apply = new Button("Apply");      
        apply.setOnAction(e ->{       
        double gravity = Double.parseDouble(textFields[0].getText());      
        double pressure = Double.parseDouble(textFields[1].getText());      
        double temperature = Double.parseDouble(textFields[2].getText());      
        double density = Double.parseDouble(textFields[3].getText());      
        double viscosity = Double.parseDouble(textFields[4].getText());      
        double gas1per = Double.parseDouble(textFields[5].getText());      
        String gas1nam = textFields[6].getText();      
        double gas2per = Double.parseDouble(textFields[7].getText());      
        String gas2nam = textFields[8].getText();      
        double gas3per = Double.parseDouble(textFields[9].getText());      
        String gas3nam = textFields[10].getText();      
        double gas4per = Double.parseDouble(textFields[11].getText());      
        String gas4nam = textFields[12].getText();      
            defaultAtm.setAll(gravity, pressure, temperature, density, viscosity, gas1per, gas1nam, gas2per, gas2nam, gas3per, gas3nam, gas4per, gas4nam, textFields[13].getText());      
        stg.close();});      
        vb.getChildren().add(apply);      
        Scene scene = new Scene(vb, 400, 600);      
        stg.setScene(scene);      
        stg.showAndWait();      
              
        return defaultAtm;       
    }      
}      
