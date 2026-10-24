import java.util.ArrayList;
class City { //3.3 (вершина графа)
    String name; //название города
    ArrayList<Puti> puties; //набор путей к след городам
    City(String name) {
        this.name = name;
        this.puties = new ArrayList<>();
    }
    void AddPuti(City city, int stoim) { //метод добавления: новый объект Puti и ложим в список
        puties.add(new Puti(city, stoim));
    }
    public String toString() {
        String res = name + ": ";
        for (int i = 0; i < puties.size(); i++) { //проход по всем исходящим путям
            res += puties.get(i);
            if (i < puties.size() - 1) {
                res += ", "; //зпт для всех, кроме ласт
            }
        }
        return res;
    }
}
