package defpackage;
public final class zl5 implements hg4 {
    public final ig4 a;
    public final ig4 b;
    public final fp0 c;
    public final fp0 d;
    public final u9d e;
    public final rb5 f;
    public boolean h;

    public zl5(u9d u9dVar, rb5 rb5Var) {
        m93 m93Var = m93.h;
        this.a = new ig4(1, this, m93Var, 350L);
        this.b = new ig4(2, this, m93Var, 350L);
        this.c = new fp0(0, this, m93Var, 350L, true);
        this.d = new fp0(3, this, m93Var, 350L, true);
        this.h = true;
        this.e = u9dVar;
        this.f = rb5Var;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2;
        u9d u9dVar = this.e;
        if (i == 1) {
            u9dVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            u9dVar.setTranslationY(this.b.f);
        }
        fp0 fp0Var = this.d;
        fp0 fp0Var2 = this.c;
        if (i == 0) {
            u9dVar.setAlpha(cn.V1(0.5f, 1.0f, fp0Var.e) * fp0Var2.e);
            u9dVar.setScaleX(cn.V1(0.3f, 1.0f, f));
            u9dVar.setScaleY(cn.V1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            u9dVar.setVisibility(i2);
        }
        if (i == 3) {
            u9dVar.setAlpha(cn.V1(0.5f, 1.0f, fp0Var.e) * fp0Var2.e);
        }
        rb5 rb5Var = this.f;
        if (rb5Var != null) {
            rb5Var.run();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
