package defpackage;
public final class vy8 {
    public static final uy8 Companion = new Object();
    public final int a;
    public final String b;

    public vy8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        paf.a(i, 3, ty8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy8)) {
            return false;
        }
        vy8 vy8Var = (vy8) obj;
        if (this.a == vy8Var.a && ry5.a(this.b, vy8Var.b)) {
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

    public vy8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
