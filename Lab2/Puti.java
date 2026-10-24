class Puti { //3.3 (путь к городу (ребра графа))
    City city; //целевой город
    int stoim; //сколько стоит в этот город
    Puti(City city, int stoim) {
        this.city = city;
        this.stoim = stoim;
    }
    public String toString() {
        return city.name + ":" + stoim;
    }
}