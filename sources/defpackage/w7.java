package defpackage;

import android.view.ViewGroup;
public final class w7 extends ms4 {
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
                return n6b.a(((x7) viewGroup).getSpeed()) + "x  " + on6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                mfa mfaVar = ((nfa) viewGroup).y;
                if (mfaVar == null) {
                    return null;
                }
                return mfaVar.getContentDescription();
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
                int g0 = ((nfa) this.f).y.g0();
                if (g0 > 0) {
                    return 1.0f / g0;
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
                bf2 bf2Var = (bf2) viewGroup;
                qe2 qe2Var = bf2Var.J4;
                if (bf2Var.W5.N3()) {
                    f = qe2Var.b;
                    i = qe2Var.f;
                    i2 = jfa.E;
                } else if (ug7.W4(bf2Var.W5.k)) {
                    if (bf2Var.I4) {
                        qfa qfaVar = bf2Var.K4;
                        return qfaVar.a / qfaVar.g;
                    }
                    f = qe2Var.b;
                    i = qe2Var.f;
                    i2 = jfa.E;
                } else if (bf2Var.W5.l4()) {
                    return bf2Var.W5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((nfa) viewGroup).getProgress();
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
                bf2 bf2Var = (bf2) viewGroup;
                qfa qfaVar = bf2Var.K4;
                qe2 qe2Var = bf2Var.J4;
                if (bf2Var.W5.N3()) {
                    qe2Var.g(f);
                } else if (ug7.W4(bf2Var.W5.k)) {
                    if (bf2Var.I4) {
                        qfaVar.f(false, f);
                    } else {
                        qe2Var.g(f);
                    }
                } else if (bf2Var.W5.l4()) {
                    if (bf2Var.I4) {
                        if (qfaVar != null) {
                            qfaVar.f(false, f);
                        }
                    } else if (qe2Var != null) {
                        qe2Var.g(f);
                    }
                    bf2Var.W5.b0 = f;
                } else {
                    return;
                }
                bf2Var.e(f);
                bf2Var.invalidate();
                return;
            default:
                nfa nfaVar = (nfa) viewGroup;
                nfaVar.x = true;
                nfaVar.setProgress(f);
                nfaVar.f(true, f);
                nfaVar.x = false;
                return;
        }
    }

    public w7(nfa nfaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = nfaVar;
    }
}
