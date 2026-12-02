package defpackage;
public final class x1a {
    public fa9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof x1a) {
            x1a x1aVar = (x1a) obj;
            if (this.b == x1aVar.b && this.a.h == x1aVar.a.h && this.d == x1aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
