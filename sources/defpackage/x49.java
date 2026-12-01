package defpackage;
public final class x49 {
    public final Class a;
    public final Class b;

    public x49(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static x49 a(Class cls) {
        return new x49(w49.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x49.class == obj.getClass()) {
            x49 x49Var = (x49) obj;
            if (this.b.equals(x49Var.b)) {
                return this.a.equals(x49Var.a);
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
        if (cls2 == w49.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
