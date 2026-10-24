class Name { //задача 1.3
    String fam;
    String name;
    String otch;
    Name(String name) {
        this.name = name;
    }
    Name(String fam, String name) {
        this.fam = fam;
        this.name = name;
    }
    Name(String fam, String name, String otch) {
        this.fam = fam;
        this.name = name;
        this.otch = otch;
    }
    public String toString() {
        String res = "";
        if (fam != null) {
            res += fam;
        }
        if (name != null) {
            if (res.length() > 0) {
                res += " ";
            }
            res += name;
        }
        if (otch != null) {
            if (res.length() > 0) {
                res += " ";
            }
            res += otch;
        }
        return res;
    }
}