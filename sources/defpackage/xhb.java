package defpackage;
public abstract class xhb {
    public a7c b;
    public n94 c;
    public sv7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final qv7 a = new qv7();
    public whb j = new whb((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(m28 m28Var) {
        byte[] bArr = m28Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                m28Var.O(4);
                m28Var.I();
            }
            int b = kre.b(i, m28Var);
            m28Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(m28 m28Var, long j, whb whbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new whb((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
