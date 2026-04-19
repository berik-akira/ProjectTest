import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<? extends Number> list = new ArrayList<Integer>();

        Number n = list.get(0);
}



static class Product {
    String name;
    int price;
    Product (String name, int price) {
        this.name = name;
        this.price = price;
    }
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Product)) return false;
        Product product = (Product) o;
        return Objects.equals(name,product.name);
        }

    @Override
    public int hashCode() {
        return Objects.hash(name);
        }
    }
}
class Box<T> {

    T value;
    // поле типа T
    // мы пока не знаем, что это будет:
    // String? Integer? User?

    void set(T value) {
        // метод принимает значение типа T
        this.value = value;
        // сохраняем в поле
    }

    T get() {
        // возвращаем значение типа T
        return value;
    }
}
class testUser {
    String name;
}

class User {
    String name;
    int age;
    User(String name,int age) {
       this.name=name;
       this.age= age;
    }
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof User)) return false;
        User user = (User) o;
        return (age == user.age && name.equals(user.name));
    }
    public int hashCode() {
        return name.hashCode()+ age;
    }
}
class Cars {
    int year;
    String brand;

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cars)) return false;
        Cars cars = (Cars) o;
        return (year == cars.year &&
                brand.equals(cars.brand));
    }
    public int hashCode() {
        return brand.hashCode()+ year;
    }
}
class Books {
    String title;
    String author;
    int pages;
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Books)) return false;
        Books books = (Books) o;
        return (Objects.equals(title,books.title) &&
                Objects.equals(author,books.author));
    }
    public int hashCode () {
        return Objects.hash(title, author);
    }
}
class Order {
    int id;
    String product;
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Order)) return false;
        Order order = (Order) o;
        return id == order.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}