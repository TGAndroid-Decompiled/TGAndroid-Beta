package defpackage;
public final class xs8 {
    public static final ws8 Companion = new Object();
    public final int a;
    public final String b;

    public xs8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        n1f.a(i, 3, vs8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs8)) {
            return false;
        }
        xs8 xs8Var = (xs8) obj;
        if (this.a == xs8Var.a && uu5.a(this.b, xs8Var.b)) {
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

    public xs8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
