package defpackage;
public final class xy5 implements Comparable {
    public static final xy5 b = new xy5();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        xy5 xy5Var = (xy5) obj;
        xy5Var.getClass();
        return this.a - xy5Var.a;
    }

    public final boolean equals(Object obj) {
        xy5 xy5Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof xy5) {
            xy5Var = (xy5) obj;
        } else {
            xy5Var = null;
        }
        if (xy5Var != null && this.a == xy5Var.a) {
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
