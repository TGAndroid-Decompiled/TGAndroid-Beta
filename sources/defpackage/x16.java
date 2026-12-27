package defpackage;
public final class x16 extends yl2 {
    public final i61 s;
    public sa7 w;
    public long x;
    public volatile boolean y;

    public x16(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, i61 i61Var) {
        super(ec3Var, kc3Var, 2, cx4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = i61Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            kc3 b = this.b.b(this.x);
            jlb jlbVar = this.r;
            pg3 pg3Var = new pg3(jlbVar, b.e, jlbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(pg3Var, i61.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = pg3Var.d - this.b.e;
            this.s.a();
        } finally {
            lpg.a(this.r);
        }
    }

    @Override
    public final void p() {
        this.y = true;
    }
}
