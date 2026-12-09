package defpackage;
public final class wx7 extends p6a {
    public final by7 d;

    public wx7(by7 by7Var) {
        this.d = by7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        by7 by7Var = this.d;
        hlc hlcVar = by7Var.v0;
        int i = by7Var.I;
        if (hlcVar != null) {
            return (CharSequence) hlcVar.a(Integer.valueOf(i));
        }
        return by7Var.d(i);
    }
}
