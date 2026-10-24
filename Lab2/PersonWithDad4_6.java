class PersonWithDad4_6 { //4.6
    Name4_5 name; //объект имени
    int height;
    PersonWithDad4_6 dad; //ссылка на отца
    PersonWithDad4_6(String name, int height) { //констр1 имя строкой и рост
        this(new Name4_5(name), height, null); //null, так как отца нет
    }
    PersonWithDad4_6(String name, int height, PersonWithDad4_6 dad) { //констр2 имя строкой, рост, отец
        this(new Name4_5(name), height, dad);
    }
    PersonWithDad4_6(Name4_5 name, int height) { //констр3 имя объектом и рост
        this(name, height, null);
    }
    PersonWithDad4_6(Name4_5 name, int height, PersonWithDad4_6 dad) { //ГЛАВНЫЙ констр! принимает Name4_5, рост и отца
        if (dad != null && dad.name != null && name != null) { //если передан отец, проверяем фамилию, отчество
            if (name.fam == null && dad.name.fam != null) { //если фамилии нет, берем фамилию отца
                name.fam = dad.name.fam;
            }
            if (name.otch == null && dad.name.name != null) {
                if (dad.name.name.equals("Лев")) {
                    name.otch = "Львович";
                }
                else if (dad.name.name.endsWith("й")) {
                    name.otch = dad.name.name.substring(0, dad.name.name.length() - 1) + "евич";
                } else {
                    name.otch = dad.name.name + "ович";
                }
            }
        }
        this.name = name;
        this.height = height;
        this.dad = dad;
    }
    public String toString() {
        return name + ", рост: " + height;
    }
}