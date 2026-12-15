package defpackage;
public final class yf5 implements qb4 {
    public final rb4 a;
    public final rb4 b;
    public final on0 c;
    public final on0 d;
    public final ywc e;
    public final ra5 f;
    public boolean h;

    public yf5(ywc ywcVar, ra5 ra5Var) {
        f73 f73Var = f73.h;
        this.a = new rb4(1, this, f73Var, 350L);
        this.b = new rb4(2, this, f73Var, 350L);
        this.c = new on0(0, this, f73Var, 350L, true);
        this.d = new on0(3, this, f73Var, 350L, true);
        this.h = true;
        this.e = ywcVar;
        this.f = ra5Var;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2;
        ywc ywcVar = this.e;
        if (i == 1) {
            ywcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            ywcVar.setTranslationY(this.b.f);
        }
        on0 on0Var = this.d;
        on0 on0Var2 = this.c;
        if (i == 0) {
            ywcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
            ywcVar.setScaleX(bm.U1(0.3f, 1.0f, f));
            ywcVar.setScaleY(bm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ywcVar.setVisibility(i2);
        }
        if (i == 3) {
            ywcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
        }
        ra5 ra5Var = this.f;
        if (ra5Var != null) {
            ra5Var.run();
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
