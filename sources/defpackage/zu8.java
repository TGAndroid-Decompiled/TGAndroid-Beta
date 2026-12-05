package defpackage;
public final class zu8 {
    public static final yu8 Companion = new Object();
    public final int a;
    public final String b;

    public zu8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        l4f.a(i, 3, xu8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu8)) {
            return false;
        }
        zu8 zu8Var = (zu8) obj;
        if (this.a == zu8Var.a && yv5.a(this.b, zu8Var.b)) {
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

    public zu8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
