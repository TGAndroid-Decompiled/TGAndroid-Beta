package defpackage;
public final class xn7 implements fm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public xn7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final fs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xn7.class == obj.getClass()) {
            xn7 xn7Var = (xn7) obj;
            if (this.a == xn7Var.a && this.b == xn7Var.b && this.c == xn7Var.c && this.d == xn7Var.d && this.e == xn7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = t3f.b(this.b);
        int b2 = t3f.b(this.c);
        int b3 = t3f.b(this.d);
        return t3f.b(this.e) + ((b3 + ((b2 + ((b + ((t3f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(nz6 nz6Var) {
    }
}
