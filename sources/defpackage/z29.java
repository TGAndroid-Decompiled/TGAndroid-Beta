package defpackage;
public final class z29 {
    public final Class a;
    public final Class b;

    public z29(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static z29 a(Class cls) {
        return new z29(y29.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z29.class == obj.getClass()) {
            z29 z29Var = (z29) obj;
            if (this.b.equals(z29Var.b)) {
                return this.a.equals(z29Var.a);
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
        if (cls2 == y29.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
