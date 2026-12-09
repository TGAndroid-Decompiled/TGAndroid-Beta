package defpackage;
public final class ye5 implements ab4 {
    public final bb4 a;
    public final bb4 b;
    public final nn0 c;
    public final nn0 d;
    public final bvc e;
    public final k75 f;
    public boolean h;

    public ye5(bvc bvcVar, k75 k75Var) {
        t63 t63Var = t63.h;
        this.a = new bb4(1, this, t63Var, 350L);
        this.b = new bb4(2, this, t63Var, 350L);
        this.c = new nn0(0, this, t63Var, 350L, true);
        this.d = new nn0(3, this, t63Var, 350L, true);
        this.h = true;
        this.e = bvcVar;
        this.f = k75Var;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        bvc bvcVar = this.e;
        if (i == 1) {
            bvcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            bvcVar.setTranslationY(this.b.f);
        }
        nn0 nn0Var = this.d;
        nn0 nn0Var2 = this.c;
        if (i == 0) {
            bvcVar.setAlpha(bm.U1(0.5f, 1.0f, nn0Var.e) * nn0Var2.e);
            bvcVar.setScaleX(bm.U1(0.3f, 1.0f, f));
            bvcVar.setScaleY(bm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bvcVar.setVisibility(i2);
        }
        if (i == 3) {
            bvcVar.setAlpha(bm.U1(0.5f, 1.0f, nn0Var.e) * nn0Var2.e);
        }
        k75 k75Var = this.f;
        if (k75Var != null) {
            k75Var.run();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
