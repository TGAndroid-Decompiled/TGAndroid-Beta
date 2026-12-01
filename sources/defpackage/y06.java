package defpackage;
public final class y06 implements Comparable {
    public static final y06 b = new y06();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        y06 y06Var = (y06) obj;
        y06Var.getClass();
        return this.a - y06Var.a;
    }

    public final boolean equals(Object obj) {
        y06 y06Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof y06) {
            y06Var = (y06) obj;
        } else {
            y06Var = null;
        }
        if (y06Var != null && this.a == y06Var.a) {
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
