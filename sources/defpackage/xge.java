package defpackage;
public final class xge {
    public final int a;
    public final int b;

    public xge(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xge.class != obj.getClass()) {
            return false;
        }
        xge xgeVar = (xge) obj;
        if (this.b == xgeVar.b && this.a == xgeVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
