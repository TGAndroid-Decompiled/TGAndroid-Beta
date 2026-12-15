package defpackage;
public abstract class zmb {
    public fcc b;
    public eb4 c;
    public uz7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final sz7 a = new sz7();
    public rq4 j = new rq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(t68 t68Var) {
        byte[] bArr = t68Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                t68Var.O(4);
                t68Var.I();
            }
            int b = ywe.b(i, t68Var);
            t68Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(t68 t68Var, long j, rq4 rq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new rq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
