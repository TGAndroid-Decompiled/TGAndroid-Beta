package defpackage;
public final class vv7 implements ot7 {
    public final long a;
    public final long b;
    public final long c;

    public vv7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override
    public final ix4 a() {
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
        if (!(obj instanceof vv7)) {
            return false;
        }
        vv7 vv7Var = (vv7) obj;
        if (this.a == vv7Var.a && this.b == vv7Var.b && this.c == vv7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = ghf.b(this.b);
        return ghf.b(this.c) + ((b + ((ghf.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public vv7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(y67 y67Var) {
    }
}
