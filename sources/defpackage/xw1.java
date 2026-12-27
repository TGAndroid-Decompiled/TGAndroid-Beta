package defpackage;
public final class xw1 extends f31 {
    public final wf2 d;
    public final bx1 e;

    public xw1(bx1 bx1Var, wf2 wf2Var) {
        this.e = bx1Var;
        this.d = wf2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            an.i3(new vr1(this.e.a, (byte) 9), 250L);
        }
    }

    @Override
    public final void d() {
        rx1 rx1Var = this.e.a;
        wf2 wf2Var = this.d;
        rx1Var.Gc = wf2Var.getMessageObject().i1();
        rx1Var.Hc = 2;
        rx1Var.Ic = null;
        wf2Var.invalidate();
    }
}
