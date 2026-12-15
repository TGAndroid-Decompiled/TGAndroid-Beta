package defpackage;
public final class zq1 implements zr8 {
    public boolean a = true;
    public final jd9 b;

    public zq1(jd9 jd9Var) {
        this.b = jd9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        jd9 jd9Var = this.b;
        if (i == 0 && !this.a) {
            jd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            jd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
