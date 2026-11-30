package defpackage;
public final class zj7 implements di7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public zj7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final np4 a() {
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
        if (obj != null && zj7.class == obj.getClass()) {
            zj7 zj7Var = (zj7) obj;
            if (this.a == zj7Var.a && this.b == zj7Var.b && this.c == zj7Var.c && this.d == zj7Var.d && this.e == zj7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = pxe.b(this.b);
        int b2 = pxe.b(this.c);
        int b3 = pxe.b(this.d);
        return pxe.b(this.e) + ((b3 + ((b2 + ((b + ((pxe.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(rv6 rv6Var) {
    }
}
