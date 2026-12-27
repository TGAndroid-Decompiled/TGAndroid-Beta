package defpackage;

import android.text.style.CharacterStyle;
public final class ws1 extends f31 {
    public final byte d;
    public final int e;
    public final wf2 f;
    public final rx1 g;
    public final Object h;

    public ws1(rx1 rx1Var, int i, Object obj, wf2 wf2Var, byte b) {
        this.d = b;
        this.g = rx1Var;
        this.e = i;
        this.h = obj;
        this.f = wf2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    an.i3(new bf(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    an.i3(new bf(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        wf2 wf2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        rx1 rx1Var = this.g;
        switch (b) {
            case 0:
                rx1Var.Gc = i;
                rx1Var.Hc = 1;
                rx1Var.Ic = (CharacterStyle) obj;
                wf2Var.invalidate();
                return;
            default:
                rx1Var.Gc = i;
                rx1Var.Hc = 3;
                rx1Var.Jc = (String) obj;
                wf2Var.invalidate();
                return;
        }
    }
}
