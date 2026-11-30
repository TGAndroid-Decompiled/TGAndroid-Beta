package defpackage;
public final class w4c {
    public static final w4c b;
    public static final String c;
    public final op5 a;

    static {
        mp5 mp5Var = op5.b;
        b = new w4c(rb9.e);
        String str = xec.a;
        c = "0";
    }

    public w4c(rb9 rb9Var) {
        this.a = op5.q(rb9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            op5 op5Var = this.a;
            if (i2 >= op5Var.size()) {
                return false;
            }
            v4c v4cVar = (v4c) op5Var.get(i2);
            boolean[] zArr = v4cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (v4cVar.b.c == i) {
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
        if (obj != null && w4c.class == obj.getClass()) {
            return this.a.equals(((w4c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
