package defpackage;
public final class x58 extends tga {
    public final c68 d;

    public x58(c68 c68Var) {
        this.d = c68Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        c68 c68Var = this.d;
        rhe rheVar = c68Var.y0;
        int i = c68Var.L;
        if (rheVar != null) {
            return (CharSequence) rheVar.a(Integer.valueOf(i));
        }
        return c68Var.d(i);
    }
}
