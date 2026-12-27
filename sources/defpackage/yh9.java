package defpackage;
public final class yh9 {
    public final Class a;
    public final Class b;

    public yh9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static yh9 a(Class cls) {
        return new yh9(xh9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yh9.class == obj.getClass()) {
            yh9 yh9Var = (yh9) obj;
            if (this.b.equals(yh9Var.b)) {
                return this.a.equals(yh9Var.a);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == xh9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
