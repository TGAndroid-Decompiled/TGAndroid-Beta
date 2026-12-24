package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class zw9 implements vq9 {
    public final dx9 a;

    public zw9(dx9 dx9Var) {
        this.a = dx9Var;
    }

    @Override
    public final boolean E0(wq9 wq9Var) {
        wq9 wq9Var2 = this.a.f;
        wq9Var2.P();
        wq9Var2.setSelection(wq9Var2.length());
        return true;
    }

    @Override
    public final void H1(Editable editable) {
        dx9 dx9Var = this.a;
        if (dx9Var.y != null) {
            dx9Var.v();
            ax9 ax9Var = dx9Var.E;
            if (ax9Var != null) {
                ht9 ht9Var = ((rs9) ax9Var).a;
                wr9 wr9Var = ht9Var.R3;
                if (wr9Var != null) {
                    wr9Var.g();
                }
                ht9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = dx9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                dx9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                dx9Var.invalidate();
                int measuredWidth = dx9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (dx9Var.e(measuredWidth, dx9Var.getPaddingBottom() + dx9Var.h.getMeasuredHeight() + dx9Var.b.getMeasuredHeight() + dx9Var.getPaddingTop()) == dx9Var.P) {
                        return;
                    }
                }
                dx9Var.requestLayout();
            }
        }
    }

    @Override
    public final void J(wq9 wq9Var, int i, int i2) {
        ax9 ax9Var;
        qyb textSelectionHelper;
        dx9 dx9Var = this.a;
        if (!dx9Var.n && i != i2 && (ax9Var = dx9Var.E) != null && (textSelectionHelper = ((rs9) ax9Var).a.getTextSelectionHelper()) != null) {
            wq9Var.post(new n01(this, wq9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void T1(wq9 wq9Var) {
        vl0 vl0Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var != null && (vl0Var = dx9Var.y) != null) {
            ((rs9) ax9Var).a.b4(vl0Var);
        }
    }

    @Override
    public final boolean b2(boolean z) {
        return false;
    }

    @Override
    public final void d(wq9 wq9Var) {
        ax9 ax9Var = this.a.E;
        if (ax9Var != null) {
            ht9 ht9Var = ((rs9) ax9Var).a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override
    public final void i1(CharSequence charSequence) {
        ax9 ax9Var = this.a.E;
        if (ax9Var != null) {
            rs9 rs9Var = (rs9) ax9Var;
            if (charSequence != null && charSequence.length() > 0) {
                rs9Var.a.C4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean m() {
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var != null && dx9Var.y != null) {
            return ((rs9) ax9Var).a.d5();
        }
        return false;
    }

    @Override
    public final void y(int i, int i2) {
        wr9 wr9Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var != null && dx9Var.y != null && (wr9Var = ((rs9) ax9Var).a.R3) != null) {
            wr9Var.f(i, i2);
        }
    }

    @Override
    public final void F0() {
    }
}
