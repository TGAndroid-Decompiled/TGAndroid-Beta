package defpackage;
public final class wf5 implements qb4 {
    public final rb4 a;
    public final rb4 b;
    public final on0 c;
    public final on0 d;
    public final wwc e;
    public final xb5 f;
    public boolean h;

    public wf5(wwc wwcVar, xb5 xb5Var) {
        f73 f73Var = f73.h;
        this.a = new rb4(1, this, f73Var, 350L);
        this.b = new rb4(2, this, f73Var, 350L);
        this.c = new on0(0, this, f73Var, 350L, true);
        this.d = new on0(3, this, f73Var, 350L, true);
        this.h = true;
        this.e = wwcVar;
        this.f = xb5Var;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2;
        wwc wwcVar = this.e;
        if (i == 1) {
            wwcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            wwcVar.setTranslationY(this.b.f);
        }
        on0 on0Var = this.d;
        on0 on0Var2 = this.c;
        if (i == 0) {
            wwcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
            wwcVar.setScaleX(bm.U1(0.3f, 1.0f, f));
            wwcVar.setScaleY(bm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wwcVar.setVisibility(i2);
        }
        if (i == 3) {
            wwcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
        }
        xb5 xb5Var = this.f;
        if (xb5Var != null) {
            xb5Var.run();
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
