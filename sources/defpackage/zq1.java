package defpackage;
public final class zq1 implements as8 {
    public boolean a = true;
    public final kd9 b;

    public zq1(kd9 kd9Var) {
        this.b = kd9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        kd9 kd9Var = this.b;
        if (i == 0 && !this.a) {
            kd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            kd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
