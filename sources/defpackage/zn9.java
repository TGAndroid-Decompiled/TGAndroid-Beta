package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class zn9 implements li9 {
    public final io9 a;
    public final fo9 b;

    public zn9(fo9 fo9Var, io9 io9Var) {
        this.b = fo9Var;
        this.a = io9Var;
    }

    @Override
    public final boolean F(mi9 mi9Var) {
        return false;
    }

    @Override
    public final void M(CharSequence charSequence) {
        fk9 fk9Var = this.b.F;
        if (fk9Var != null && charSequence != null && charSequence.length() > 0) {
            fk9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final void Q(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            plb.d(pagetablecell, editable);
        }
        fo9 fo9Var = this.b;
        fo9Var.w.requestLayout();
        fk9 fk9Var = fo9Var.F;
        if (fk9Var != null && fo9Var.a != null) {
            fk9Var.a();
        }
    }

    @Override
    public final boolean W(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(mi9 mi9Var) {
        fk9 fk9Var = this.b.F;
        if (fk9Var != null) {
            xk9 xk9Var = fk9Var.a;
            xk9Var.l4(mi9Var);
            xk9Var.p3.j(mi9Var, true);
        }
    }

    @Override
    public final boolean i() {
        fo9 fo9Var = this.b;
        fk9 fk9Var = fo9Var.F;
        if (fk9Var != null && fo9Var.a != null) {
            return fk9Var.a.Y4();
        }
        return false;
    }

    @Override
    public final void l(int i, int i2) {
        kj9 kj9Var;
        fo9 fo9Var = this.b;
        fk9 fk9Var = fo9Var.F;
        if (fk9Var != null && fo9Var.a != null && (kj9Var = fk9Var.a.R3) != null) {
            kj9Var.f(i, i2);
        }
    }

    @Override
    public final void s(final mi9 mi9Var, final int i, final int i2) {
        fk9 fk9Var;
        final qob textSelectionHelper;
        final int m;
        fo9 fo9Var = this.b;
        if (!fo9Var.H && i != i2 && (fk9Var = fo9Var.F) != null && (textSelectionHelper = fk9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != fo9Var) && (m = fo9Var.m(this.a.b)) >= 0) {
                fo9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        fo9 fo9Var2 = zn9.this.b;
                        mi9 mi9Var2 = mi9Var;
                        int length = mi9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && mi9Var2.getSelectionStart() != mi9Var2.getSelectionEnd() && textSelectionHelper.i0(fo9Var2, m, i, i3)) {
                            fo9Var2.H = true;
                            mi9Var2.setSelection(i3);
                            fo9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void U(mi9 mi9Var) {
    }
}
