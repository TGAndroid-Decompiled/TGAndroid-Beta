package defpackage;
public final class z39 {
    public static final y39 Companion = new Object();
    public final int a;
    public final String b;

    public z39(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        jif.a(i, 3, x39.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z39)) {
            return false;
        }
        z39 z39Var = (z39) obj;
        if (this.a == z39Var.a && j36.a(this.b, z39Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public z39(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
