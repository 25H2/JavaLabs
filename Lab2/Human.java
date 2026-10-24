class Human { //задача 1.2
    String name;
    int height;
    Human(String name, int height) {
        this.name = name;
        this.height = height;
    }
    public String toString() {
        return name + ", рост: " + height;
    }
}