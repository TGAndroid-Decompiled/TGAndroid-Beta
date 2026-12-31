package defpackage;

import android.view.ViewGroup;
public final class w7 extends cn4 {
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
                return dsa.a(((x7) viewGroup).getSpeed()) + "x  " + rf6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                u2a u2aVar = ((v2a) viewGroup).y;
                if (u2aVar == null) {
                    return null;
                }
                return u2aVar.getContentDescription();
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
                int h0 = ((v2a) this.f).y.h0();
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
                hc2 hc2Var = (hc2) viewGroup;
                wb2 wb2Var = hc2Var.J4;
                if (hc2Var.W5.W3()) {
                    f = wb2Var.b;
                    i = wb2Var.f;
                    i2 = r2a.E;
                } else if (z77.f5(hc2Var.W5.k)) {
                    if (hc2Var.I4) {
                        y2a y2aVar = hc2Var.K4;
                        return y2aVar.a / y2aVar.g;
                    }
                    f = wb2Var.b;
                    i = wb2Var.f;
                    i2 = r2a.E;
                } else if (hc2Var.W5.u4()) {
                    return hc2Var.W5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((v2a) viewGroup).getProgress();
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
                hc2 hc2Var = (hc2) viewGroup;
                y2a y2aVar = hc2Var.K4;
                wb2 wb2Var = hc2Var.J4;
                if (hc2Var.W5.W3()) {
                    wb2Var.g(f);
                } else if (z77.f5(hc2Var.W5.k)) {
                    if (hc2Var.I4) {
                        y2aVar.g(false, f);
                    } else {
                        wb2Var.g(f);
                    }
                } else if (hc2Var.W5.u4()) {
                    if (hc2Var.I4) {
                        if (y2aVar != null) {
                            y2aVar.g(false, f);
                        }
                    } else if (wb2Var != null) {
                        wb2Var.g(f);
                    }
                    hc2Var.W5.b0 = f;
                } else {
                    return;
                }
                hc2Var.g(f);
                hc2Var.invalidate();
                return;
            default:
                v2a v2aVar = (v2a) viewGroup;
                v2aVar.x = true;
                v2aVar.setProgress(f);
                v2aVar.f(true, f);
                v2aVar.x = false;
                return;
        }
    }

    public w7(v2a v2aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = v2aVar;
    }
}
