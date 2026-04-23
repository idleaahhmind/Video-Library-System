public class Rental {

    private Movie movie;
    private Customer customer;
    private boolean returned;

    public Rental(Movie movie, Customer customer) {
        this.movie = movie;
        this.customer = customer;
        this.returned = false;
    }

    public Movie getMovie() {
        return movie;
    }

    public Customer getCustomer() {
        return customer;
    }

    public boolean isReturned() {
        return returned;
    }

    public void returnMovie() {
        this.returned = true;
    }

    @Override
    public String toString() {
        String status = returned ? "RETURNED" : "BORROWED";
        return customer.getName() + " → " + movie.getTitle() + " [" + status + "]";
    }
}