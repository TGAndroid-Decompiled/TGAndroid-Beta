package defpackage;
public final class w5e {
    public static final w5e d = new w5e(new v5e[0]);
    public static final String e;
    public final int a;
    public final tq9 b;
    public int c;

    static {
        String str = ghe.a;
        e = "0";
    }

    public w5e(v5e... v5eVarArr) {
        tq9 r = t06.r(v5eVarArr);
        this.b = r;
        this.a = v5eVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((v5e) r.get(i)).equals(r.get(i3))) {
                    rmf.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final v5e a(int i) {
        return (v5e) this.b.get(i);
    }

    public final int b(v5e v5eVar) {
        int indexOf = this.b.indexOf(v5eVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w5e.class == obj.getClass()) {
                w5e w5eVar = (w5e) obj;
                if (this.a == w5eVar.a && this.b.equals(w5eVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.c;
        if (i == 0) {
            int hashCode = this.b.hashCode();
            this.c = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b.toString();
    }
}
