package defpackage;
public final class xwe {
    public static final xwe d = new xwe(new wwe[0]);
    public static final String e;
    public final int a;
    public final oh9 b;
    public int c;

    static {
        String str = t7f.a;
        e = "0";
    }

    public xwe(wwe... wweVarArr) {
        oh9 r = dv5.r(wweVarArr);
        this.b = r;
        this.a = wweVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((wwe) r.get(i)).equals(r.get(i3))) {
                    cdg.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final wwe a(int i) {
        return (wwe) this.b.get(i);
    }

    public final int b(wwe wweVar) {
        int indexOf = this.b.indexOf(wweVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xwe.class == obj.getClass()) {
                xwe xweVar = (xwe) obj;
                if (this.a == xweVar.a && this.b.equals(xweVar.b)) {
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
