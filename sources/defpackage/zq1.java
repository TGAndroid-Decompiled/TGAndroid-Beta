package defpackage;
public final class zq1 implements cs8 {
    public boolean a = true;
    public final md9 b;

    public zq1(md9 md9Var) {
        this.b = md9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        md9 md9Var = this.b;
        if (i == 0 && !this.a) {
            md9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            md9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
