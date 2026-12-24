package defpackage;
public final class w46 implements Comparable {
    public static final w46 b = new w46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        w46 w46Var = (w46) obj;
        w46Var.getClass();
        return this.a - w46Var.a;
    }

    public final boolean equals(Object obj) {
        w46 w46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof w46) {
            w46Var = (w46) obj;
        } else {
            w46Var = null;
        }
        if (w46Var != null && this.a == w46Var.a) {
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
