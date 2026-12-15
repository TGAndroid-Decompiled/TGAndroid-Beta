package defpackage;

import android.view.ViewGroup;
public final class w7 extends to4 {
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
                return oya.a(((x7) viewGroup).getSpeed()) + "x  " + hi6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                r7a r7aVar = ((s7a) viewGroup).y;
                if (r7aVar == null) {
                    return null;
                }
                return r7aVar.getContentDescription();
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
                int p0 = ((s7a) this.f).y.p0();
                if (p0 > 0) {
                    return 1.0f / p0;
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
                yd2 yd2Var = (yd2) viewGroup;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = p7a.E;
                } else if (ab7.T4(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        v7a v7aVar = yd2Var.H4;
                        return v7aVar.a / v7aVar.g;
                    }
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = p7a.E;
                } else if (yd2Var.T5.i4()) {
                    return yd2Var.T5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((s7a) viewGroup).getProgress();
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
                yd2 yd2Var = (yd2) viewGroup;
                v7a v7aVar = yd2Var.H4;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    nd2Var.g(f);
                } else if (ab7.T4(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        v7aVar.f(false, f);
                    } else {
                        nd2Var.g(f);
                    }
                } else if (yd2Var.T5.i4()) {
                    if (yd2Var.F4) {
                        if (v7aVar != null) {
                            v7aVar.f(false, f);
                        }
                    } else if (nd2Var != null) {
                        nd2Var.g(f);
                    }
                    yd2Var.T5.b0 = f;
                } else {
                    return;
                }
                yd2Var.f(f);
                yd2Var.invalidate();
                return;
            default:
                s7a s7aVar = (s7a) viewGroup;
                s7aVar.x = true;
                s7aVar.setProgress(f);
                s7aVar.f(true, f);
                s7aVar.x = false;
                return;
        }
    }

    public w7(s7a s7aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = s7aVar;
    }
}
