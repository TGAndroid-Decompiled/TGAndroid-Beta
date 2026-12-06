package defpackage;
public final class x9c {
    public static final x9c b;
    public static final String c;
    public final ys5 a;

    static {
        ws5 ws5Var = ys5.b;
        b = new x9c(ig9.e);
        String str = dkc.a;
        c = "0";
    }

    public x9c(ig9 ig9Var) {
        this.a = ys5.q(ig9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            ys5 ys5Var = this.a;
            if (i2 >= ys5Var.size()) {
                return false;
            }
            w9c w9cVar = (w9c) ys5Var.get(i2);
            boolean[] zArr = w9cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (w9cVar.b.c == i) {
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
        if (obj != null && x9c.class == obj.getClass()) {
            return this.a.equals(((x9c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
