package defpackage;
public final class wsb {
    public final int a;
    public final int b;

    public wsb(int i, int i2) {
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
        if (obj == null || wsb.class != obj.getClass()) {
            return false;
        }
        wsb wsbVar = (wsb) obj;
        if (this.b == wsbVar.b && this.a == wsbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
