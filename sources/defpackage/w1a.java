package defpackage;
public final class w1a {
    public ea9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof w1a) {
            w1a w1aVar = (w1a) obj;
            if (this.b == w1aVar.b && this.a.h == w1aVar.a.h && this.d == w1aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
