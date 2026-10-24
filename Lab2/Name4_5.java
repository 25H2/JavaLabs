class Name4_5 {
    String fam;
    String name;
    String otch;
    Name4_5(String name) {
        this.name = name;
    }
    Name4_5(String name, String fam) {
        this.name = name;
        this.fam = fam;
    }
    Name4_5(String name, String fam, String otch) {
        this.name = name;
        this.fam = fam;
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