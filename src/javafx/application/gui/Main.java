package javafx.application.gui;
import java.sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
//import javafx.application.gui.css.*;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.TextField;
import java.lang.*;



class Database
{
	//private String task;
	private String sqldb;
	private Connection cn;

	Database(String dbName) {
        //this.task = task;
        this.sqldb = dbName;
        this.cn = SqlConnect.getConnection();
    }
	
	public void creatingDatabase()
	{
		SqlConnect.createDatabase(sqldb);		
	}
	
	
	public void run()
	{
		SqlConnect.insertTable();
		//SqlConnect.insertStudent("Vinod",26,"abc@gmail.com");
		//insertStudent("Vinayak",26,"abc@gmail.com");
		SqlConnect.extractStudent();
	}    
}

class SqlConnect {
	
	private static final String URL = "jdbc:mysql://localhost:3306";
    private static final String USER = "root";   // change if different
    private static final String PASSWORD = "yourpassword"; // change to your MySQL password
    
    public static Connection getConnection() {
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Connection getConnection(String nameURL) {
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL+nameURL, USER, PASSWORD);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void createDatabase(String db)
    {
    	String sql = "CREATE DATABASE "+db;
    	
    	try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

               //stmt.setString(1, name);
               //stmt.setInt(2, age);
               //stmt.setString(3, email);

               int rows = stmt.executeUpdate();
               System.out.println(rows + " database created successfully.");

           } catch (Exception e) {
               e.printStackTrace();
           }
    	
    }
    
    public static void insertStudent(String username, String password) {
        String sql = "INSERT INTO students_sql(username, password) VALUES (?, ?)";
        
        System.out.println(sql);
        try (Connection conn = getConnection("/studentdb");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            //stmt.setString(3, email);

            int rows = stmt.executeUpdate();
            System.out.println(rows + " student inserted successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    public static void insertTable() {
        String sql = "CREATE TABLE students_sql (username VARCHAR(50), password VARCHAR(50))";
        String sql1 = "USE studentdb";
        
        try
        {
        	Connection conn = getConnection("/studentdb");
        	Statement statement = conn.createStatement();

               //stmt.setString(1, name);
               //stmt.setInt(2, age);
               //stmt.setString(3, email);

               //int rows = stmt.executeUpdate();
               statement.executeUpdate(sql1);               
               //System.out.println(rows + " Using student database.");

           } catch (Exception e) {
               e.printStackTrace();
           }

        try  {
        	
        	Connection conn = getConnection("/studentdb");
            //PreparedStatement stmt = conn.prepareStatement(sql)
        	
        	Statement statement = conn.createStatement();

            //stmt.setString(1, name);
            //stmt.setInt(2, age);
            //stmt.setString(3, email);

            //int rows = stmt.executeUpdate();
            //System.out.println(rows + " student inserted successfully.");
        	statement.executeUpdate(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void extractStudent() {
        String sql = "SELECT * FROM studentdb.students_sql;";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            //stmt.setString(1, name);
            //stmt.setInt(2, age);
            //stmt.setString(3, email);

            //int rows = stmt.executeUpdate();
        	
        	ResultSet rs = stmt.executeQuery();
        	rs.next();
            System.out.println(rs.getString("name")+rs.getInt("age")+rs.getString("email"));
            //ResultSet rs = stmt.executeQuery();
        	rs.next();
            System.out.println(rs.getString("name")+rs.getInt("age")+rs.getString("email"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
}


public class Main extends Application {
	
	private Scene scene;
	
	
    @Override
    public void start(Stage stage) {
        Label label = new Label("Hello JavaFX!");
        label.setTranslateX(-95);
        label.setTranslateY(190);
        
        Image image = new Image("HDFC.jpg");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(120);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);
        imageView.setLayoutX(100);
        imageView.setLayoutY(50);
        imageView.setTranslateX(50);
        imageView.setTranslateY(140);
        
        //MouseButton b1;
        Button b1 = new Button("Login");
        Button b2 = new Button("Sign up");
        TextField t1=new TextField();
        t1.setPromptText("Username");
        TextField t2=new TextField();
        t2.setPromptText("Password");
        t1.setTranslateX(-250);
        t1.setTranslateY(220);
        t2.setTranslateX(350);
        t2.setTranslateY(180);        
        b1.setTranslateX(300);
        b1.setTranslateY(290);
        b2.setTranslateX(250);
        b2.setTranslateY(290);
        
        TilePane t=new TilePane(); 
        
        
        t.getChildren().add(b1);
        t.getChildren().add(b2);
        t.getChildren().add(imageView);
        t.getChildren().add(label);
        t.getChildren().add(t1);
        t.getChildren().add(t2);

        Scene scene = new Scene(t, 800, 500);

        scene.getStylesheets().add(getClass().getResource("background.css").toExternalForm());
        //scene.getStylesheets().add(getClass().getResource("main.html").toExternalForm());
        stage.setTitle("HDFC Bank");
        stage.setScene(scene);
        b1.setOnAction(event -> {
            System.out.println("Button was clicked!");
            System.out.println(t1.getText());
            System.out.println(t2.getText());
            
            SqlConnect.insertStudent(t1.getText(),t2.getText());
            TilePane t4=new TilePane();
            Scene scene2 = new Scene(t4, 800, 500);
            scene2.getStylesheets().add(getClass().getResource("background.css").toExternalForm());
            stage.setTitle("HDFC");
            stage.setScene(scene2);
            stage.show();
        });
        b2.setOnAction(event -> {
        	
        	Image image1 = new Image("HDFC.jpg");
            ImageView imageView2 = new ImageView(image1);
            imageView2.setFitWidth(120);
            imageView2.setFitHeight(150);
            imageView2.setPreserveRatio(true);
            imageView2.setLayoutX(100);
            imageView2.setLayoutY(50);
            imageView2.setTranslateX(500);
            imageView2.setTranslateY(500);
        	
        	Button b3 = new Button("Submit");
        	Button b4 = new Button("Back");
        	TextField t4=new TextField();
            t4.setPromptText("Username");
            TextField t5=new TextField();
            t5.setPromptText("Password");
            TextField t6=new TextField();
            t6.setPromptText("Email ID");
            TextField t7=new TextField();
            t7.setPromptText("Mobile Number");
            
            t4.setTranslateX(0);
            t4.setTranslateY(200);
            t5.setTranslateX(-150);
            t5.setTranslateY(230);
            t6.setTranslateX(-298);
            t6.setTranslateY(290);
            t7.setTranslateX(300);
            t7.setTranslateY(180);
            b3.setTranslateX(260);
            b3.setTranslateY(320);
            b4.setTranslateX(180);
            b4.setTranslateY(320);
            System.out.println("Button was clicked!");
            System.out.println(t1.getText());
            System.out.println(t2.getText());
            
            SqlConnect.insertStudent(t1.getText(),t2.getText());
            TilePane t3=new TilePane();
            t3.getChildren().add(b3);
            t3.getChildren().add(b4);
            t3.getChildren().add(t4);
            t3.getChildren().add(t5);
            t3.getChildren().add(t6);
            t3.getChildren().add(t7);
            t3.getChildren().add(imageView2);
            Scene scene2 = new Scene(t3, 800, 500);
            scene2.getStylesheets().add(getClass().getResource("background.css").toExternalForm());
            stage.setTitle("HDFC");
            stage.setScene(scene2);
            stage.show();
            
            
            b4.setOnAction(keyboard -> {
            	
            	stage.setScene(scene);
            });
            
        });
        
        
        
        
        stage.show();
    }
     
    public static void main(String[] args) {
    	
    	//Thread t1=new Thread(new SqlConnectAdd("JavaFx"));
        //t1.start();
        //t1.join();
    	SqlConnect.createDatabase("studentdb");
    	SqlConnect.getConnection();
    	SqlConnect.insertTable();
    	
        launch();
        
        
        
        //Main.insertStudent("Vinod", 28, "abc@gmail.com");
        
    }
}