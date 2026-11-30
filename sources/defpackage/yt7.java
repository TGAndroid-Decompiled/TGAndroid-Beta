package defpackage;
public final class yt7 {
    public final Object a;
    public int b;
    public final zt7 c;

    public yt7(zt7 zt7Var, int i) {
        this.c = zt7Var;
        this.a = zt7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        zt7 zt7Var = this.c;
        if (i == -1 || i >= zt7Var.c || !mze.a(obj, zt7Var.a[i])) {
            this.b = zt7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return zt7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yt7) {
            yt7 yt7Var = (yt7) obj;
            if (a() == yt7Var.a() && mze.a(this.a, yt7Var.a)) {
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
