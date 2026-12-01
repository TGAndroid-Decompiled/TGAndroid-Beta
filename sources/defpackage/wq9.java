package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class wq9 implements sk9 {
    public final ar9 a;

    public wq9(ar9 ar9Var) {
        this.a = ar9Var;
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        tk9 tk9Var2 = this.a.f;
        tk9Var2.O();
        tk9Var2.setSelection(tk9Var2.length());
        return true;
    }

    @Override
    public final void P(CharSequence charSequence) {
        xq9 xq9Var = this.a.E;
        if (xq9Var != null) {
            om9 om9Var = (om9) xq9Var;
            if (charSequence != null && charSequence.length() > 0) {
                om9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        ar9 ar9Var = this.a;
        if (ar9Var.y != null) {
            ar9Var.v();
            xq9 xq9Var = ar9Var.E;
            if (xq9Var != null) {
                en9 en9Var = ((om9) xq9Var).a;
                rl9 rl9Var = en9Var.R3;
                if (rl9Var != null) {
                    rl9Var.g();
                }
                en9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = ar9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                ar9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                ar9Var.invalidate();
                int measuredWidth = ar9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (ar9Var.e(measuredWidth, ar9Var.getPaddingBottom() + ar9Var.h.getMeasuredHeight() + ar9Var.b.getMeasuredHeight() + ar9Var.getPaddingTop()) == ar9Var.P) {
                        return;
                    }
                }
                ar9Var.requestLayout();
            }
        }
    }

    @Override
    public final void W(tk9 tk9Var) {
        xk0 xk0Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && (xk0Var = ar9Var.y) != null) {
            ((om9) xq9Var).a.Z3(xk0Var);
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final void e(tk9 tk9Var) {
        xq9 xq9Var = this.a.E;
        if (xq9Var != null) {
            en9 en9Var = ((om9) xq9Var).a;
            en9Var.o4(tk9Var);
            en9Var.p3.g(tk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && ar9Var.y != null) {
            return ((om9) xq9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rl9 rl9Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && ar9Var.y != null && (rl9Var = ((om9) xq9Var).a.R3) != null) {
            rl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(tk9 tk9Var, int i, int i2) {
        xq9 xq9Var;
        brb textSelectionHelper;
        ar9 ar9Var = this.a;
        if (!ar9Var.n && i != i2 && (xq9Var = ar9Var.E) != null && (textSelectionHelper = ((om9) xq9Var).a.getTextSelectionHelper()) != null) {
            tk9Var.post(new tz0(this, tk9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean z(tk9 tk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }
}
