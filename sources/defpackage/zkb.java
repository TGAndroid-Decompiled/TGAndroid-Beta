package defpackage;
public abstract class zkb {
    public axe b;
    public yb4 c;
    public a08 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final yz7 a = new yz7();
    public ck9 j = new ck9((byte) 8, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(z68 z68Var) {
        byte[] bArr = z68Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                z68Var.O(4);
                z68Var.I();
            }
            int b = blh.b(i, z68Var);
            z68Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(z68 z68Var, long j, ck9 ck9Var);

    public void d(boolean z) {
        if (z) {
            this.j = new ck9((byte) 8, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
