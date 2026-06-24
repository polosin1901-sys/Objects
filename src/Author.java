public class Author {
    private String nameOfAuthor;
    private String surname;

    public Author(String nameOfAuthor, String surname) {
        this.nameOfAuthor = nameOfAuthor;
        this.surname = surname;
    }

    public String getName() {
        return this.nameOfAuthor;
    }

    public String getSurname() {
        return this.surname;
    }
}
