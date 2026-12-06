package defpackage;

import android.view.ViewGroup;
public final class w7 extends zn4 {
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
                return mwa.a(((x7) viewGroup).getSpeed()) + "x  " + fg6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                w5a w5aVar = ((x5a) viewGroup).y;
                if (w5aVar == null) {
                    return null;
                }
                return w5aVar.getContentDescription();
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
                int h0 = ((x5a) this.f).y.h0();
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
                qd2 qd2Var = (qd2) viewGroup;
                fd2 fd2Var = qd2Var.F4;
                if (qd2Var.S5.J3()) {
                    f = fd2Var.b;
                    i = fd2Var.f;
                    i2 = u5a.E;
                } else if (k97.R4(qd2Var.S5.k)) {
                    if (qd2Var.E4) {
                        a6a a6aVar = qd2Var.G4;
                        return a6aVar.a / a6aVar.g;
                    }
                    f = fd2Var.b;
                    i = fd2Var.f;
                    i2 = u5a.E;
                } else if (qd2Var.S5.h4()) {
                    return qd2Var.S5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((x5a) viewGroup).getProgress();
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
                qd2 qd2Var = (qd2) viewGroup;
                a6a a6aVar = qd2Var.G4;
                fd2 fd2Var = qd2Var.F4;
                if (qd2Var.S5.J3()) {
                    fd2Var.g(f);
                } else if (k97.R4(qd2Var.S5.k)) {
                    if (qd2Var.E4) {
                        a6aVar.f(false, f);
                    } else {
                        fd2Var.g(f);
                    }
                } else if (qd2Var.S5.h4()) {
                    if (qd2Var.E4) {
                        if (a6aVar != null) {
                            a6aVar.f(false, f);
                        }
                    } else if (fd2Var != null) {
                        fd2Var.g(f);
                    }
                    qd2Var.S5.b0 = f;
                } else {
                    return;
                }
                qd2Var.f(f);
                qd2Var.invalidate();
                return;
            default:
                x5a x5aVar = (x5a) viewGroup;
                x5aVar.x = true;
                x5aVar.setProgress(f);
                x5aVar.f(true, f);
                x5aVar.x = false;
                return;
        }
    }

    public w7(x5a x5aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = x5aVar;
    }
}
