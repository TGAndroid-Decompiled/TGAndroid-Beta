package defpackage;

import android.view.ViewGroup;
public final class w7 extends lt4 {
    public final byte e;
    public final ViewGroup f;

    public w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return c8b.a(((x7) viewGroup).getSpeed()) + "x  " + qo6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                uga ugaVar = ((vga) viewGroup).y;
                if (ugaVar == null) {
                    return null;
                }
                return ugaVar.getContentDescription();
        }
    }

    @Override
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int h0 = ((vga) this.f).y.h0();
                if (h0 > 0) {
                    return 1.0f / h0;
                }
                return 0.05f;
        }
    }

    @Override
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((x7) viewGroup).getSpeed();
            case 1:
                wf2 wf2Var = (wf2) viewGroup;
                lf2 lf2Var = wf2Var.J4;
                if (wf2Var.W5.U3()) {
                    f = lf2Var.b;
                    i = lf2Var.f;
                    i2 = sga.E;
                } else if (vh7.d5(wf2Var.W5.k)) {
                    if (wf2Var.I4) {
                        yga ygaVar = wf2Var.K4;
                        return ygaVar.a / ygaVar.g;
                    }
                    f = lf2Var.b;
                    i = lf2Var.f;
                    i2 = sga.E;
                } else if (wf2Var.W5.s4()) {
                    return wf2Var.W5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((vga) viewGroup).getProgress();
        }
    }

    @Override
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                return;
            case 1:
                wf2 wf2Var = (wf2) viewGroup;
                yga ygaVar = wf2Var.K4;
                lf2 lf2Var = wf2Var.J4;
                if (wf2Var.W5.U3()) {
                    lf2Var.g(f);
                } else if (vh7.d5(wf2Var.W5.k)) {
                    if (wf2Var.I4) {
                        ygaVar.g(false, f);
                    } else {
                        lf2Var.g(f);
                    }
                } else if (wf2Var.W5.s4()) {
                    if (wf2Var.I4) {
                        if (ygaVar != null) {
                            ygaVar.g(false, f);
                        }
                    } else if (lf2Var != null) {
                        lf2Var.g(f);
                    }
                    wf2Var.W5.b0 = f;
                } else {
                    return;
                }
                wf2Var.Y(f);
                wf2Var.invalidate();
                return;
            default:
                vga vgaVar = (vga) viewGroup;
                vgaVar.x = true;
                vgaVar.setProgress(f);
                vgaVar.f(true, f);
                vgaVar.x = false;
                return;
        }
    }

    public w7(vga vgaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = vgaVar;
    }
}
