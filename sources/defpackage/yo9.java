package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class yo9 implements ui9 {
    public final cp9 a;

    public yo9(cp9 cp9Var) {
        this.a = cp9Var;
    }

    @Override
    public final boolean E(vi9 vi9Var) {
        vi9 vi9Var2 = this.a.f;
        vi9Var2.O();
        vi9Var2.setSelection(vi9Var2.length());
        return true;
    }

    @Override
    public final void K(CharSequence charSequence) {
        zo9 zo9Var = this.a.E;
        if (zo9Var != null) {
            rk9 rk9Var = (rk9) zo9Var;
            if (charSequence != null && charSequence.length() > 0) {
                rk9Var.a.w4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        cp9 cp9Var = this.a;
        if (cp9Var.y != null) {
            cp9Var.v();
            zo9 zo9Var = cp9Var.E;
            if (zo9Var != null) {
                hl9 hl9Var = ((rk9) zo9Var).a;
                uj9 uj9Var = hl9Var.R3;
                if (uj9Var != null) {
                    uj9Var.g();
                }
                hl9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = cp9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                cp9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                cp9Var.invalidate();
                int measuredWidth = cp9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (cp9Var.e(measuredWidth, cp9Var.getPaddingBottom() + cp9Var.h.getMeasuredHeight() + cp9Var.b.getMeasuredHeight() + cp9Var.getPaddingTop()) == cp9Var.P) {
                        return;
                    }
                }
                cp9Var.requestLayout();
            }
        }
    }

    @Override
    public final void P(vi9 vi9Var) {
        ml0 ml0Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && (ml0Var = cp9Var.y) != null) {
            ((rk9) zo9Var).a.V3(ml0Var);
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(vi9 vi9Var) {
        zo9 zo9Var = this.a.E;
        if (zo9Var != null) {
            hl9 hl9Var = ((rk9) zo9Var).a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override
    public final boolean h() {
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && cp9Var.y != null) {
            return ((rk9) zo9Var).a.X4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        uj9 uj9Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && cp9Var.y != null && (uj9Var = ((rk9) zo9Var).a.R3) != null) {
            uj9Var.f(i, i2);
        }
    }

    @Override
    public final void q(vi9 vi9Var, int i, int i2) {
        zo9 zo9Var;
        cpb textSelectionHelper;
        cp9 cp9Var = this.a;
        if (!cp9Var.n && i != i2 && (zo9Var = cp9Var.E) != null && (textSelectionHelper = ((rk9) zo9Var).a.getTextSelectionHelper()) != null) {
            vi9Var.post(new h01(this, vi9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    @Override
    public final void F() {
    }
}
