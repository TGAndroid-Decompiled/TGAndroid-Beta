package defpackage;
public final class w0b implements Runnable {
    public final byte a;
    public final h3b b;
    public final kw1 c;
    public final long d;

    public w0b(h3b h3bVar, kw1 kw1Var, long j, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = kw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        kw1 kw1Var = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(kw1Var).I(2131624029, kh6.M0(2131749837, null), bm.V2(kh6.a0(null, null, 2131749838, h3bVar.n1(), gi3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                e41 I2 = m41.b0(kw1Var).I(2131624029, kh6.M0(2131749837, null), bm.V2(kh6.a0(null, null, 2131749838, h3bVar.n1(), gi3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
