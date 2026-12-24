package defpackage;

import android.view.ViewGroup;
public final class w7 extends so4 {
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
                return p0b.a(((x7) viewGroup).getSpeed()) + "x  " + wi6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                p9a p9aVar = ((q9a) viewGroup).y;
                if (p9aVar == null) {
                    return null;
                }
                return p9aVar.getContentDescription();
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
                int m0 = ((q9a) this.f).y.m0();
                if (m0 > 0) {
                    return 1.0f / m0;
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
                md2 md2Var = yd2Var.G4;
                if (yd2Var.T5.S3()) {
                    f = md2Var.b;
                    i = md2Var.f;
                    i2 = n9a.E;
                } else if (fc7.b5(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        t9a t9aVar = yd2Var.H4;
                        return t9aVar.a / t9aVar.g;
                    }
                    f = md2Var.b;
                    i = md2Var.f;
                    i2 = n9a.E;
                } else if (yd2Var.T5.q4()) {
                    return yd2Var.T5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((q9a) viewGroup).getProgress();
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
                t9a t9aVar = yd2Var.H4;
                md2 md2Var = yd2Var.G4;
                if (yd2Var.T5.S3()) {
                    md2Var.g(f);
                } else if (fc7.b5(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        t9aVar.g(false, f);
                    } else {
                        md2Var.g(f);
                    }
                } else if (yd2Var.T5.q4()) {
                    if (yd2Var.F4) {
                        if (t9aVar != null) {
                            t9aVar.g(false, f);
                        }
                    } else if (md2Var != null) {
                        md2Var.g(f);
                    }
                    yd2Var.T5.b0 = f;
                } else {
                    return;
                }
                yd2Var.c(f);
                yd2Var.invalidate();
                return;
            default:
                q9a q9aVar = (q9a) viewGroup;
                q9aVar.x = true;
                q9aVar.setProgress(f);
                q9aVar.f(true, f);
                q9aVar.x = false;
                return;
        }
    }

    public w7(q9a q9aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = q9aVar;
    }
}
