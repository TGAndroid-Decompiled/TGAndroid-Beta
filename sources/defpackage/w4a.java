package defpackage;
public final class w4a {
    public final long a;
    public final long b;

    public w4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w4a.class == obj.getClass()) {
            w4a w4aVar = (w4a) obj;
            if (this.a == w4aVar.a && this.b == w4aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
