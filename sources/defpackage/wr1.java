package defpackage;
public final class wr1 implements ty8 {
    public boolean a = true;
    public final hk9 b;

    public wr1(hk9 hk9Var) {
        this.b = hk9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        hk9 hk9Var = this.b;
        if (i == 0 && !this.a) {
            hk9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            hk9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
