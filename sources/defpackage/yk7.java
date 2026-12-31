package defpackage;
public final class yk7 implements gj7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public yk7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final qq4 a() {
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
        if (obj != null && yk7.class == obj.getClass()) {
            yk7 yk7Var = (yk7) obj;
            if (this.a == yk7Var.a && this.b == yk7Var.b && this.c == yk7Var.c && this.d == yk7Var.d && this.e == yk7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int h = of4.h(this.b);
        int h2 = of4.h(this.c);
        int h3 = of4.h(this.d);
        return of4.h(this.e) + ((h3 + ((h2 + ((h + ((of4.h(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(cx6 cx6Var) {
    }
}
