package defpackage;
public final class zu7 extends c4a {
    public final ev7 d;

    public zu7(ev7 ev7Var) {
        this.d = ev7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ev7 ev7Var = this.d;
        qic qicVar = ev7Var.v0;
        int i = ev7Var.I;
        if (qicVar != null) {
            return (CharSequence) qicVar.a(Integer.valueOf(i));
        }
        return ev7Var.d(i);
    }
}
