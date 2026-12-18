package defpackage;
public final class ykc {
    public static final ykc b;
    public static final String c;
    public final uz5 a;

    static {
        xu4 xu4Var = uz5.b;
        b = new ykc(hp9.e);
        String str = ovc.a;
        c = "0";
    }

    public ykc(hp9 hp9Var) {
        this.a = uz5.q(hp9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            uz5 uz5Var = this.a;
            if (i2 >= uz5Var.size()) {
                return false;
            }
            xkc xkcVar = (xkc) uz5Var.get(i2);
            boolean[] zArr = xkcVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (xkcVar.b.c == i) {
                        return true;
                    }
                } else {
                    i3++;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ykc.class == obj.getClass()) {
            return this.a.equals(((ykc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
