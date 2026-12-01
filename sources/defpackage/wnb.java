package defpackage;
public final class wnb {
    public final int a;
    public final int b;

    public wnb(int i, int i2) {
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
        if (obj == null || wnb.class != obj.getClass()) {
            return false;
        }
        wnb wnbVar = (wnb) obj;
        if (this.b == wnbVar.b && this.a == wnbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
