class Cat { //5.2
    String name;
    Cat(String name) { //констр: создание кота с указанием имени
        this.name = name;
    }
    public String toString() {
        return "кот: " + name;
    }
    void meow(int n) {
        if (n <= 0) {
            return;
        }
        String res = name + ": ";
        for (int i = 0; i < n; i++) {
            res += "мяу";
            if (i < n - 1) { //дефис между мяуканиями
                res += "-";
            }
        }
        res += "!";
        System.out.println(res);
    }
    void meow() {
        meow(1);
    }
}
