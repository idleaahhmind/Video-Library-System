import javafx.application.Application;//allows program to create a Javafx program//
import javafx.geometry.Insets;//allows to add space so that it is not cramped
import javafx.scene.Scene;//main content area inside the window(what the user sees)
import javafx.scene.control.*;//gives the UI tools//
import javafx.scene.layout.GridPane;//arrange in a grid//
import javafx.stage.Stage;//actual window frame//

import java.util.ArrayList;//lets you store multiple items in a dynamic list//

public class Main extends Application {

    private ArrayList<Genre> genreListData = new ArrayList<>();
    private ArrayList<Movie> movieListData = new ArrayList<>();//stores movies
    private ArrayList<Customer> customerListData = new ArrayList<>();//stores customer
    private ArrayList<Rental> rentalListData = new ArrayList<>();//stores all movie rentals//

    @Override
    public void start(Stage stage) {//runs automatically when the app opens//

        TabPane tabPane = new TabPane();//this creates the container that holds all the tabs

        Tab genresTab = createGenresTab();
        Tab moviesTab = createMoviesTab();      //creates four sections of the app
        Tab customersTab = createCustomersTab();
        Tab rentalsTab = createRentalsTab();

        tabPane.getTabs().addAll(genresTab, moviesTab, customersTab, rentalsTab); //puts all tabs into the window

        Scene scene = new Scene(tabPane, 750, 500); //creates the screen size
        stage.setTitle("Video Library System"); //window title//
        stage.setScene(scene); //puts the UI inside the window//
        stage.show(); // displays the window on the screen//
    }

    private Tab createGenresTab() {
        Tab tab = new Tab("Genres"); //creates a tab called genres//

        TextField input = new TextField();//a box where the user types the genre name//
        input.setPromptText("Genre name");

        Button btn = new Button("Add"); //a button that adds genre//

        ListView<Genre> list = new ListView<>();// a box that shows all genres added//
        ComboBox<Genre> box = new ComboBox<>();

        GridPane layout = createGrid();//creates layout grid(grid system for positioning)

        layout.add(new Label("Genre:"), 0, 0);
        layout.add(input, 1, 0);
        layout.add(btn, 2, 0);

        layout.add(list, 1, 1, 2, 1);

        btn.setOnAction(e -> {
            if (!input.getText().isBlank()) {
                Genre g = new Genre(input.getText());

                genreListData.add(g);
                list.getItems().add(g);
                box.getItems().add(g);

                input.clear();
            }
        });

        tab.setContent(layout);
        tab.setClosable(false);
        return tab;
    }

    private Tab createMoviesTab() {
        Tab tab = new Tab("Movies");

        TextField input = new TextField();
        ComboBox<Genre> genreDrop = new ComboBox<>();
        Button btn = new Button("Add Movie");

        ListView<Movie> list = new ListView<>();

        GridPane layout = createGrid();

        layout.add(new Label("Title:"), 0, 0);
        layout.add(input, 1, 0);

        layout.add(new Label("Genre:"), 0, 1);
        layout.add(genreDrop, 1, 1);

        layout.add(btn, 2, 1);
        layout.add(list, 1, 2, 2, 1);

        btn.setOnAction(e -> {
            if (!input.getText().isEmpty() && genreDrop.getValue() != null) {
                Movie m = new Movie(input.getText(), genreDrop.getValue());

                movieListData.add(m);
                list.getItems().add(m);

                input.clear();
            }
        });

        tab.setContent(layout);
        tab.setClosable(false);
        return tab;
    }

    private Tab createCustomersTab() {
        Tab tab = new Tab("Customers");

        TextField input = new TextField();
        Button btn = new Button("Add");

        ListView<Customer> list = new ListView<>();
        ComboBox<Customer> box = new ComboBox<>();

        GridPane layout = createGrid();

        layout.add(new Label("Name:"), 0, 0);
        layout.add(input, 1, 0);
        layout.add(btn, 2, 0);

        layout.add(list, 1, 1, 2, 1);

        btn.setOnAction(e -> {
            if (!input.getText().isBlank()) {
                Customer c = new Customer(input.getText());

                customerListData.add(c);
                list.getItems().add(c);
                box.getItems().add(c);

                input.clear();
            }
        });

        tab.setContent(layout);
        tab.setClosable(false);
        return tab;
    }

    private Tab createRentalsTab() {
        Tab tab = new Tab("Rentals");

        ComboBox<Customer> customerDrop = new ComboBox<>();
        ListView<Movie> movieListView = new ListView<>();
        ListView<Rental> rentalListView = new ListView<>();

        Button rent = new Button("Rent");
        Button giveBack = new Button("Return");

        GridPane layout = createGrid();

        layout.add(new Label("Customer:"), 0, 0);
        layout.add(customerDrop, 1, 0);

        layout.add(new Label("Movie:"), 0, 1);
        layout.add(movieListView, 1, 1);

        layout.add(rent, 0, 2);
        layout.add(giveBack, 1, 2);

        layout.add(rentalListView, 1, 3, 2, 1);

        rent.setOnAction(e -> {
            Customer c = customerDrop.getValue();
            Movie m = movieListView.getSelectionModel().getSelectedItem();

            if (c != null && m != null) {
                Rental r = new Rental(m, c);
                rentalListData.add(r);
                rentalListView.getItems().add(r);
            }
        });

        giveBack.setOnAction(e -> {
            Rental r = rentalListView.getSelectionModel().getSelectedItem();

            if (r != null) {
                r.returnMovie();
                rentalListView.refresh();
            }
        });

        tab.setContent(layout);
        tab.setClosable(false);
        return tab;
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);
        return grid;
    }

    public static void main(String[] args) {
        launch();
    }
}