package defpackage;
public final class xi7 implements ah7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public xi7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final ip4 a() {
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
        if (obj != null && xi7.class == obj.getClass()) {
            xi7 xi7Var = (xi7) obj;
            if (this.a == xi7Var.a && this.b == xi7Var.b && this.c == xi7Var.c && this.d == xi7Var.d && this.e == xi7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = qve.b(this.b);
        int b2 = qve.b(this.c);
        int b3 = qve.b(this.d);
        return qve.b(this.e) + ((b3 + ((b2 + ((b + ((qve.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(pu6 pu6Var) {
    }
}
