package defpackage;

import android.view.ViewGroup;
public final class w7 extends qt4 {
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
                return k7b.a(((x7) viewGroup).getSpeed()) + "x  " + uo6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                cga cgaVar = ((dga) viewGroup).y;
                if (cgaVar == null) {
                    return null;
                }
                return cgaVar.getContentDescription();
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
                int e0 = ((dga) this.f).y.e0();
                if (e0 > 0) {
                    return 1.0f / e0;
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
                dg2 dg2Var = (dg2) viewGroup;
                sf2 sf2Var = dg2Var.J4;
                if (dg2Var.W5.U3()) {
                    f = sf2Var.b;
                    i = sf2Var.f;
                    i2 = aga.E;
                } else if (qh7.d5(dg2Var.W5.k)) {
                    if (dg2Var.I4) {
                        gga ggaVar = dg2Var.K4;
                        return ggaVar.a / ggaVar.g;
                    }
                    f = sf2Var.b;
                    i = sf2Var.f;
                    i2 = aga.E;
                } else if (dg2Var.W5.s4()) {
                    return dg2Var.W5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((dga) viewGroup).getProgress();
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
                dg2 dg2Var = (dg2) viewGroup;
                gga ggaVar = dg2Var.K4;
                sf2 sf2Var = dg2Var.J4;
                if (dg2Var.W5.U3()) {
                    sf2Var.g(f);
                } else if (qh7.d5(dg2Var.W5.k)) {
                    if (dg2Var.I4) {
                        ggaVar.g(false, f);
                    } else {
                        sf2Var.g(f);
                    }
                } else if (dg2Var.W5.s4()) {
                    if (dg2Var.I4) {
                        if (ggaVar != null) {
                            ggaVar.g(false, f);
                        }
                    } else if (sf2Var != null) {
                        sf2Var.g(f);
                    }
                    dg2Var.W5.b0 = f;
                } else {
                    return;
                }
                dg2Var.Y(f);
                dg2Var.invalidate();
                return;
            default:
                dga dgaVar = (dga) viewGroup;
                dgaVar.x = true;
                dgaVar.setProgress(f);
                dgaVar.f(true, f);
                dgaVar.x = false;
                return;
        }
    }

    public w7(dga dgaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = dgaVar;
    }
}
