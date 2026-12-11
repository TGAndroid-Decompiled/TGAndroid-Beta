package defpackage;
public final class ye5 implements za4 {
    public final ab4 a;
    public final ab4 b;
    public final on0 c;
    public final on0 d;
    public final suc e;
    public final cb5 f;
    public boolean h;

    public ye5(suc sucVar, cb5 cb5Var) {
        r63 r63Var = r63.h;
        this.a = new ab4(1, this, r63Var, 350L);
        this.b = new ab4(2, this, r63Var, 350L);
        this.c = new on0(0, this, r63Var, 350L, true);
        this.d = new on0(3, this, r63Var, 350L, true);
        this.h = true;
        this.e = sucVar;
        this.f = cb5Var;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2;
        suc sucVar = this.e;
        if (i == 1) {
            sucVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            sucVar.setTranslationY(this.b.f);
        }
        on0 on0Var = this.d;
        on0 on0Var2 = this.c;
        if (i == 0) {
            sucVar.setAlpha(am.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
            sucVar.setScaleX(am.U1(0.3f, 1.0f, f));
            sucVar.setScaleY(am.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            sucVar.setVisibility(i2);
        }
        if (i == 3) {
            sucVar.setAlpha(am.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
        }
        cb5 cb5Var = this.f;
        if (cb5Var != null) {
            cb5Var.run();
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
