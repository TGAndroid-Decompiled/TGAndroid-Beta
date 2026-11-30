package defpackage;
public final class w1a {
    public final long a;
    public final long b;

    public w1a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w1a.class == obj.getClass()) {
            w1a w1aVar = (w1a) obj;
            if (this.a == w1aVar.a && this.b == w1aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
