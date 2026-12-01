package defpackage;
public final class zu7 {
    public final Object a;
    public int b;
    public final av7 c;

    public zu7(av7 av7Var, int i) {
        this.c = av7Var;
        this.a = av7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        av7 av7Var = this.c;
        if (i == -1 || i >= av7Var.c || !m0f.a(obj, av7Var.a[i])) {
            this.b = av7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return av7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zu7) {
            zu7 zu7Var = (zu7) obj;
            if (a() == zu7Var.a() && m0f.a(this.a, zu7Var.a)) {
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
