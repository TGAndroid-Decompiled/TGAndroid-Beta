package defpackage;
public final class xz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final m88 f;
    public final m88 g;
    public int h;
    public int i;

    public xz0(m88 m88Var, m88 m88Var2, boolean z) {
        this.g = m88Var;
        this.f = m88Var2;
        this.e = z;
        m88Var2.N(12);
        this.a = m88Var2.E();
        m88Var.N(12);
        this.i = m88Var.E();
        gze.a("first_chunk must be 1", m88Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        long C;
        int i;
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == this.a) {
            return false;
        }
        boolean z = this.e;
        m88 m88Var = this.f;
        if (z) {
            C = m88Var.G();
        } else {
            C = m88Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            m88 m88Var2 = this.g;
            this.c = m88Var2.E();
            m88Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = m88Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}
