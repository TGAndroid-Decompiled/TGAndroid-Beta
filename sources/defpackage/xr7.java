package defpackage;
public final class xr7 extends d1a {
    public final cs7 d;

    public xr7(cs7 cs7Var) {
        this.d = cs7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        cs7 cs7Var = this.d;
        hfc hfcVar = cs7Var.v0;
        int i = cs7Var.I;
        if (hfcVar != null) {
            return (CharSequence) hfcVar.a(Integer.valueOf(i));
        }
        return cs7Var.d(i);
    }
}
