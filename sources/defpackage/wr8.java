package defpackage;
public final class wr8 {
    public static final vr8 Companion = new Object();
    public final int a;
    public final String b;

    public wr8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        n0f.a(i, 3, ur8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr8)) {
            return false;
        }
        wr8 wr8Var = (wr8) obj;
        if (this.a == wr8Var.a && xt5.a(this.b, wr8Var.b)) {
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

    public wr8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
