package defpackage;
public final class xa6 implements Comparable {
    public static final xa6 b = new xa6();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        xa6 xa6Var = (xa6) obj;
        xa6Var.getClass();
        return this.a - xa6Var.a;
    }

    public final boolean equals(Object obj) {
        xa6 xa6Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof xa6) {
            xa6Var = (xa6) obj;
        } else {
            xa6Var = null;
        }
        if (xa6Var != null && this.a == xa6Var.a) {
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
