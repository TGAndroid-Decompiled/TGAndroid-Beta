package defpackage;

import android.view.ViewGroup;
public final class w7 extends do4 {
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
                return cxa.a(((x7) viewGroup).getSpeed()) + "x  " + jh6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                k6a k6aVar = ((l6a) viewGroup).y;
                if (k6aVar == null) {
                    return null;
                }
                return k6aVar.getContentDescription();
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
                int h0 = ((l6a) this.f).y.h0();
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
                td2 td2Var = (td2) viewGroup;
                id2 id2Var = td2Var.F4;
                if (td2Var.S5.J3()) {
                    f = id2Var.b;
                    i = id2Var.f;
                    i2 = i6a.E;
                } else if (ca7.R4(td2Var.S5.k)) {
                    if (td2Var.E4) {
                        o6a o6aVar = td2Var.G4;
                        return o6aVar.a / o6aVar.g;
                    }
                    f = id2Var.b;
                    i = id2Var.f;
                    i2 = i6a.E;
                } else if (td2Var.S5.h4()) {
                    return td2Var.S5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((l6a) viewGroup).getProgress();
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
                td2 td2Var = (td2) viewGroup;
                o6a o6aVar = td2Var.G4;
                id2 id2Var = td2Var.F4;
                if (td2Var.S5.J3()) {
                    id2Var.g(f);
                } else if (ca7.R4(td2Var.S5.k)) {
                    if (td2Var.E4) {
                        o6aVar.f(false, f);
                    } else {
                        id2Var.g(f);
                    }
                } else if (td2Var.S5.h4()) {
                    if (td2Var.E4) {
                        if (o6aVar != null) {
                            o6aVar.f(false, f);
                        }
                    } else if (id2Var != null) {
                        id2Var.g(f);
                    }
                    td2Var.S5.b0 = f;
                } else {
                    return;
                }
                td2Var.f(f);
                td2Var.invalidate();
                return;
            default:
                l6a l6aVar = (l6a) viewGroup;
                l6aVar.x = true;
                l6aVar.setProgress(f);
                l6aVar.f(true, f);
                l6aVar.x = false;
                return;
        }
    }

    public w7(l6a l6aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = l6aVar;
    }
}
