package defpackage;
public final class zs5 extends ai2 {
    public final u41 s;
    public e17 w;
    public long x;
    public volatile boolean y;

    public zs5(t73 t73Var, z73 z73Var, qq4 qq4Var, int i, Object obj, u41 u41Var) {
        super(t73Var, z73Var, 2, qq4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = u41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            z73 b = this.b.b(this.x);
            w4b w4bVar = this.r;
            ec3 ec3Var = new ec3(w4bVar, b.e, w4bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(ec3Var, u41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = ec3Var.d - this.b.e;
            this.s.a();
        } finally {
            fsh.a(this.r);
        }
    }

    @Override
    public final void b() {
        this.y = true;
    }
}
