package defpackage;
public final class y06 extends el2 {
    public final o51 s;
    public yk2 w;
    public long x;
    public volatile boolean y;

    public y06(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, o51 o51Var) {
        super(ib3Var, ob3Var, 2, ew4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o51Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ob3 b = this.b.b(this.x);
            sjb sjbVar = this.r;
            tf3 tf3Var = new tf3(sjbVar, b.e, sjbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(tf3Var, o51.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = tf3Var.d - this.b.e;
            this.s.a();
        } finally {
            o3f.a(this.r);
        }
    }

    @Override
    public final void g() {
        this.y = true;
    }
}
