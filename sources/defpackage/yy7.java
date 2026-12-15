package defpackage;
public final class yy7 {
    public final Object a;
    public int b;
    public final zy7 c;

    public yy7(zy7 zy7Var, int i) {
        this.c = zy7Var;
        this.a = zy7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        zy7 zy7Var = this.c;
        if (i == -1 || i >= zy7Var.c || !w5f.a(obj, zy7Var.a[i])) {
            this.b = zy7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return zy7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yy7) {
            yy7 yy7Var = (yy7) obj;
            if (a() == yy7Var.a() && w5f.a(this.a, yy7Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode ^ a();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}
