package defpackage;
public final class xs1 extends f31 {
    public final byte d;
    public final int e;
    public final wf2 f;
    public final rx1 g;

    public xs1(rx1 rx1Var, int i, wf2 wf2Var, byte b) {
        this.d = b;
        this.g = rx1Var;
        this.e = i;
        this.f = wf2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    an.i3(new bf(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    an.i3(new bf(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    an.i3(new bf(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        wf2 wf2Var = this.f;
        int i = this.e;
        rx1 rx1Var = this.g;
        switch (b) {
            case 0:
                rx1Var.Gc = i;
                rx1Var.Hc = 6;
                wf2Var.invalidate();
                return;
            case 1:
                rx1Var.Gc = i;
                rx1Var.Hc = 5;
                rx1Var.Jc = null;
                wf2Var.invalidate();
                return;
            default:
                rx1Var.Gc = i;
                rx1Var.Hc = 7;
                wf2Var.invalidate();
                return;
        }
    }
}
