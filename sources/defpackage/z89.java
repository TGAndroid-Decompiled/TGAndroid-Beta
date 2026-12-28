package defpackage;
public final class z89 {
    public final Class a;
    public final Class b;

    public z89(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static z89 a(Class cls) {
        return new z89(y89.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z89.class == obj.getClass()) {
            z89 z89Var = (z89) obj;
            if (this.b.equals(z89Var.b)) {
                return this.a.equals(z89Var.a);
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
        if (cls2 == y89.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
