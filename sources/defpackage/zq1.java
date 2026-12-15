package defpackage;
public final class zq1 implements wr8 {
    public boolean a = true;
    public final gd9 b;

    public zq1(gd9 gd9Var) {
        this.b = gd9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        gd9 gd9Var = this.b;
        if (i == 0 && !this.a) {
            gd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            gd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
