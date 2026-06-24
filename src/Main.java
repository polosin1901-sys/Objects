//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        1 автор
        Author dostoevsky = new Author("Фёдор", "Достоевский");
        System.out.println("dostoevsky.getName() = " + dostoevsky.getName());
        System.out.println("dostoevsky.getSurname() = " + dostoevsky.getSurname());
        System.out.println();
//       1 книга
        Book idiot = new Book("Идиот", 1888, dostoevsky);
        System.out.println("idiot.getName() = " + idiot.getName());
        System.out.println("idiot.getYearOfPublication() = " + idiot.getYearOfPublication());
        System.out.println();
//        2 автор
        Author pushkin = new Author("Александр", "Пушкин");
        System.out.println("pushkin.getName() = " + pushkin.getName());
        System.out.println("pushkin.getSurname() = " + pushkin.getSurname());
        System.out.println();
//        2 книга
        Book dubrovsky = new Book("Дубровский", 1841, pushkin);
        System.out.println("dubrovsky.getName() = " + dubrovsky.getName());
        System.out.println("dubrovsky.getYearOfPublication() = " + dubrovsky.getYearOfPublication());
        System.out.println();
        idiot.setYearOfPublication(1894);
        System.out.println(idiot.getYearOfPublication());
    }
}