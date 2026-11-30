package defpackage;
public final class y39 {
    public final Class a;
    public final Class b;

    public y39(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static y39 a(Class cls) {
        return new y39(x39.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y39.class == obj.getClass()) {
            y39 y39Var = (y39) obj;
            if (this.b.equals(y39Var.b)) {
                return this.a.equals(y39Var.a);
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
        if (cls2 == x39.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
