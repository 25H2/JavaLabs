class Person { //задача 2.2: Человек с именем
    Name name; //Теперь имя - это не String, а объект класса Name!
    int height;
    Person(Name name, int height) {
        this.name = name;
        this.height = height;
    }
    public String toString() {
        return name + ", рост: " + height;
    }
}