package defpackage;
public final class xq1 implements st8 {
    public boolean a = true;
    public final hf9 b;

    public xq1(hf9 hf9Var) {
        this.b = hf9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        hf9 hf9Var = this.b;
        if (i == 0 && !this.a) {
            hf9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            hf9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
