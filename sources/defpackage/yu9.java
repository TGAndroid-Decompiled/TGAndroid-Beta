package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class yu9 implements uo9 {
    public final cv9 a;

    public yu9(cv9 cv9Var) {
        this.a = cv9Var;
    }

    @Override
    public final void F1(vo9 vo9Var) {
        wl0 wl0Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && (wl0Var = cv9Var.y) != null) {
            ((qq9) zu9Var).a.a4(wl0Var);
        }
    }

    @Override
    public final void I(vo9 vo9Var, int i, int i2) {
        zu9 zu9Var;
        yvb textSelectionHelper;
        cv9 cv9Var = this.a;
        if (!cv9Var.n && i != i2 && (zu9Var = cv9Var.E) != null && (textSelectionHelper = ((qq9) zu9Var).a.getTextSelectionHelper()) != null) {
            vo9Var.post(new q01(this, vo9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        zu9 zu9Var = this.a.E;
        if (zu9Var != null) {
            qq9 qq9Var = (qq9) zu9Var;
            if (charSequence != null && charSequence.length() > 0) {
                qq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(vo9 vo9Var) {
        zu9 zu9Var = this.a.E;
        if (zu9Var != null) {
            gr9 gr9Var = ((qq9) zu9Var).a;
            gr9Var.p4(vo9Var);
            gr9Var.q3.r(vo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && cv9Var.y != null) {
            return ((qq9) zu9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        cv9 cv9Var = this.a;
        if (cv9Var.y != null) {
            cv9Var.v();
            zu9 zu9Var = cv9Var.E;
            if (zu9Var != null) {
                gr9 gr9Var = ((qq9) zu9Var).a;
                tp9 tp9Var = gr9Var.S3;
                if (tp9Var != null) {
                    tp9Var.g();
                }
                gr9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = cv9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                cv9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                cv9Var.invalidate();
                int measuredWidth = cv9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (cv9Var.e(measuredWidth, cv9Var.getPaddingBottom() + cv9Var.h.getMeasuredHeight() + cv9Var.b.getMeasuredHeight() + cv9Var.getPaddingTop()) == cv9Var.P) {
                        return;
                    }
                }
                cv9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        vo9 vo9Var2 = this.a.f;
        vo9Var2.P();
        vo9Var2.setSelection(vo9Var2.length());
        return true;
    }

    @Override
    public final void z(int i, int i2) {
        tp9 tp9Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && cv9Var.y != null && (tp9Var = ((qq9) zu9Var).a.S3) != null) {
            tp9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }
}
