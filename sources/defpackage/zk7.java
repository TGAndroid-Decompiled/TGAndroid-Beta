package defpackage;
public final class zk7 implements dj7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public zk7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final jq4 a() {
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
        if (obj != null && zk7.class == obj.getClass()) {
            zk7 zk7Var = (zk7) obj;
            if (this.a == zk7Var.a && this.b == zk7Var.b && this.c == zk7Var.c && this.d == zk7Var.d && this.e == zk7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = pye.b(this.b);
        int b2 = pye.b(this.c);
        int b3 = pye.b(this.d);
        return pye.b(this.e) + ((b3 + ((b2 + ((b + ((pye.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(ow6 ow6Var) {
    }
}
