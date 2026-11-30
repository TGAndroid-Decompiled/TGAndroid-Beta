package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class wp9 implements sj9 {
    public final aq9 a;

    public wp9(aq9 aq9Var) {
        this.a = aq9Var;
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        tj9 tj9Var2 = this.a.f;
        tj9Var2.O();
        tj9Var2.setSelection(tj9Var2.length());
        return true;
    }

    @Override
    public final void K(CharSequence charSequence) {
        xp9 xp9Var = this.a.E;
        if (xp9Var != null) {
            ol9 ol9Var = (ol9) xp9Var;
            if (charSequence != null && charSequence.length() > 0) {
                ol9Var.a.x4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        aq9 aq9Var = this.a;
        if (aq9Var.y != null) {
            aq9Var.v();
            xp9 xp9Var = aq9Var.E;
            if (xp9Var != null) {
                em9 em9Var = ((ol9) xp9Var).a;
                rk9 rk9Var = em9Var.R3;
                if (rk9Var != null) {
                    rk9Var.g();
                }
                em9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = aq9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                aq9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                aq9Var.invalidate();
                int measuredWidth = aq9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (aq9Var.e(measuredWidth, aq9Var.getPaddingBottom() + aq9Var.h.getMeasuredHeight() + aq9Var.b.getMeasuredHeight() + aq9Var.getPaddingTop()) == aq9Var.P) {
                        return;
                    }
                }
                aq9Var.requestLayout();
            }
        }
    }

    @Override
    public final void Q(tj9 tj9Var) {
        mk0 mk0Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && (mk0Var = aq9Var.y) != null) {
            ((ol9) xp9Var).a.W3(mk0Var);
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(tj9 tj9Var) {
        xp9 xp9Var = this.a.E;
        if (xp9Var != null) {
            em9 em9Var = ((ol9) xp9Var).a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override
    public final boolean h() {
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && aq9Var.y != null) {
            return ((ol9) xp9Var).a.Y4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rk9 rk9Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && aq9Var.y != null && (rk9Var = ((ol9) xp9Var).a.R3) != null) {
            rk9Var.f(i, i2);
        }
    }

    @Override
    public final void q(tj9 tj9Var, int i, int i2) {
        xp9 xp9Var;
        ypb textSelectionHelper;
        aq9 aq9Var = this.a;
        if (!aq9Var.n && i != i2 && (xp9Var = aq9Var.E) != null && (textSelectionHelper = ((ol9) xp9Var).a.getTextSelectionHelper()) != null) {
            tj9Var.post(new iz0(this, tj9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    @Override
    public final void F() {
    }
}
