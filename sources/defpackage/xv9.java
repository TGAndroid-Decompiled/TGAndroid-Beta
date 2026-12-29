package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class xv9 implements vp9 {
    public final bw9 a;

    public xv9(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override
    public final void C1(wp9 wp9Var) {
        nm0 nm0Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && (nm0Var = bw9Var.y) != null) {
            ((pr9) yv9Var).a.c4(nm0Var);
        }
    }

    @Override
    public final void D(wp9 wp9Var, int i, int i2) {
        yv9 yv9Var;
        yje textSelectionHelper;
        bw9 bw9Var = this.a;
        if (!bw9Var.n && i != i2 && (yv9Var = bw9Var.H) != null && (textSelectionHelper = ((pr9) yv9Var).a.getTextSelectionHelper()) != null) {
            wp9Var.post(new z01(this, wp9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean F1(boolean z) {
        return false;
    }

    @Override
    public final void I0(CharSequence charSequence) {
        yv9 yv9Var = this.a.H;
        if (yv9Var != null) {
            pr9 pr9Var = (pr9) yv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                pr9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean M(wp9 wp9Var) {
        return false;
    }

    @Override
    public final void a(wp9 wp9Var) {
        yv9 yv9Var = this.a.H;
        if (yv9Var != null) {
            fs9 fs9Var = ((pr9) yv9Var).a;
            fs9Var.r4(wp9Var);
            fs9Var.s3.L(wp9Var, true);
        }
    }

    @Override
    public final boolean h() {
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && bw9Var.y != null) {
            return ((pr9) yv9Var).a.e5();
        }
        return false;
    }

    @Override
    public final void i1(Editable editable) {
        bw9 bw9Var = this.a;
        if (bw9Var.y != null) {
            bw9Var.v();
            yv9 yv9Var = bw9Var.H;
            if (yv9Var != null) {
                fs9 fs9Var = ((pr9) yv9Var).a;
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.g();
                }
                fs9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = bw9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                bw9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                bw9Var.invalidate();
                int measuredWidth = bw9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (bw9Var.e(measuredWidth, bw9Var.getPaddingBottom() + bw9Var.h.getMeasuredHeight() + bw9Var.b.getMeasuredHeight() + bw9Var.getPaddingTop()) == bw9Var.S) {
                        return;
                    }
                }
                bw9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean p0(wp9 wp9Var) {
        wp9 wp9Var2 = this.a.f;
        wp9Var2.P();
        wp9Var2.setSelection(wp9Var2.length());
        return true;
    }

    @Override
    public final void x(int i, int i2) {
        uq9 uq9Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && bw9Var.y != null && (uq9Var = ((pr9) yv9Var).a.U3) != null) {
            uq9Var.f(i, i2);
        }
    }

    @Override
    public final void q0() {
    }
}
