package defpackage;
public final class yq1 implements bq8 {
    public boolean a = true;
    public final ib9 b;

    public yq1(ib9 ib9Var) {
        this.b = ib9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        ib9 ib9Var = this.b;
        if (i == 0 && !this.a) {
            ib9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ib9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
