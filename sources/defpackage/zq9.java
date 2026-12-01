package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class zq9 implements vk9 {
    public final dr9 a;

    public zq9(dr9 dr9Var) {
        this.a = dr9Var;
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        wk9 wk9Var2 = this.a.f;
        wk9Var2.O();
        wk9Var2.setSelection(wk9Var2.length());
        return true;
    }

    @Override
    public final void P(CharSequence charSequence) {
        ar9 ar9Var = this.a.E;
        if (ar9Var != null) {
            rm9 rm9Var = (rm9) ar9Var;
            if (charSequence != null && charSequence.length() > 0) {
                rm9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        dr9 dr9Var = this.a;
        if (dr9Var.y != null) {
            dr9Var.v();
            ar9 ar9Var = dr9Var.E;
            if (ar9Var != null) {
                hn9 hn9Var = ((rm9) ar9Var).a;
                ul9 ul9Var = hn9Var.R3;
                if (ul9Var != null) {
                    ul9Var.g();
                }
                hn9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = dr9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                dr9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                dr9Var.invalidate();
                int measuredWidth = dr9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (dr9Var.e(measuredWidth, dr9Var.getPaddingBottom() + dr9Var.h.getMeasuredHeight() + dr9Var.b.getMeasuredHeight() + dr9Var.getPaddingTop()) == dr9Var.P) {
                        return;
                    }
                }
                dr9Var.requestLayout();
            }
        }
    }

    @Override
    public final void W(wk9 wk9Var) {
        xk0 xk0Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && (xk0Var = dr9Var.y) != null) {
            ((rm9) ar9Var).a.Z3(xk0Var);
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final void e(wk9 wk9Var) {
        ar9 ar9Var = this.a.E;
        if (ar9Var != null) {
            hn9 hn9Var = ((rm9) ar9Var).a;
            hn9Var.o4(wk9Var);
            hn9Var.p3.g(wk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && dr9Var.y != null) {
            return ((rm9) ar9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        ul9 ul9Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && dr9Var.y != null && (ul9Var = ((rm9) ar9Var).a.R3) != null) {
            ul9Var.f(i, i2);
        }
    }

    @Override
    public final void u(wk9 wk9Var, int i, int i2) {
        ar9 ar9Var;
        erb textSelectionHelper;
        dr9 dr9Var = this.a;
        if (!dr9Var.n && i != i2 && (ar9Var = dr9Var.E) != null && (textSelectionHelper = ((rm9) ar9Var).a.getTextSelectionHelper()) != null) {
            wk9Var.post(new tz0(this, wk9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }
}
