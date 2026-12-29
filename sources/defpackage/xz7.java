package defpackage;
public final class xz7 extends u8a {
    public final c08 d;

    public xz7(c08 c08Var) {
        this.d = c08Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        c08 c08Var = this.d;
        vbf vbfVar = c08Var.y0;
        int i = c08Var.L;
        if (vbfVar != null) {
            return (CharSequence) vbfVar.a(Integer.valueOf(i));
        }
        return c08Var.d(i);
    }
}
