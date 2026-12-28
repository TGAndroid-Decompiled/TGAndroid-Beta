package defpackage;
public final class zn7 implements hm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public zn7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final dt4 a() {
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
        if (obj != null && zn7.class == obj.getClass()) {
            zn7 zn7Var = (zn7) obj;
            if (this.a == zn7Var.a && this.b == zn7Var.b && this.c == zn7Var.c && this.d == zn7Var.d && this.e == zn7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = frh.b(this.b);
        int b2 = frh.b(this.c);
        int b3 = frh.b(this.d);
        return frh.b(this.e) + ((b3 + ((b2 + ((b + ((frh.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
