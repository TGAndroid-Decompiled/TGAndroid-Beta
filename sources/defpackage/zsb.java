package defpackage;
public final class zsb {
    public final int a;
    public final int b;

    public zsb(int i, int i2) {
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
        if (obj == null || zsb.class != obj.getClass()) {
            return false;
        }
        zsb zsbVar = (zsb) obj;
        if (this.b == zsbVar.b && this.a == zsbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
