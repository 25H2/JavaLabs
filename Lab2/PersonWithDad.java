class PersonWithDad { //2.3
    Name name;
    int height;
    PersonWithDad dad; //ссылка на объект отца этого же класса
    PersonWithDad(Name name) { //констр1 - только имя
        this.name = name;
    }
    PersonWithDad(Name name, int height) { //констр2 - имя рост
        this.name = name;
        this.height = height;
    }
    PersonWithDad(Name name, int height, PersonWithDad dad) { //констр3 - имя рост отец
        this.name = name;
        this.height = height;
        this.dad = dad;
    }
    public String toString() {
        if (dad != null && dad.name != null && name != null) {
            if (name.fam == null && dad.name.fam != null) {
                name.fam = dad.name.fam;
            }
            if (name.otch == null && dad.name.name != null) {
                name.otch = dad.name.name + "ович";
            }
        }
        if (height > 0) {
            return name + ", рост: " + height;
        } else {
            return name.toString();
        }
    }
}