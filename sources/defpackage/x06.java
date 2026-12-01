package defpackage;
public final class x06 implements Comparable {
    public static final x06 b = new x06();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        x06 x06Var = (x06) obj;
        x06Var.getClass();
        return this.a - x06Var.a;
    }

    public final boolean equals(Object obj) {
        x06 x06Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof x06) {
            x06Var = (x06) obj;
        } else {
            x06Var = null;
        }
        if (x06Var != null && this.a == x06Var.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
