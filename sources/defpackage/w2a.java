package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class w2a implements hx9 {
    public final f3a a;
    public final c3a b;

    public w2a(c3a c3aVar, f3a f3aVar) {
        this.b = c3aVar;
        this.a = f3aVar;
    }

    @Override
    public final void G(final ix9 ix9Var, final int i, final int i2) {
        cz9 cz9Var;
        final qpd textSelectionHelper;
        final int l;
        c3a c3aVar = this.b;
        if (!c3aVar.K && i != i2 && (cz9Var = c3aVar.I) != null && (textSelectionHelper = cz9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != c3aVar) && (l = c3aVar.l(this.a.b)) >= 0) {
                c3aVar.post(new Runnable() {
                    @Override
                    public final void run() {
                        c3a c3aVar2 = w2a.this.b;
                        ix9 ix9Var2 = ix9Var;
                        int length = ix9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && ix9Var2.getSelectionStart() != ix9Var2.getSelectionEnd() && textSelectionHelper.i0(c3aVar2, l, i, i3)) {
                            c3aVar2.K = true;
                            ix9Var2.setSelection(i3);
                            c3aVar2.K = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override
    public final boolean Q1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void a1(CharSequence charSequence) {
        cz9 cz9Var = this.b.I;
        if (cz9Var != null && charSequence != null && charSequence.length() > 0) {
            cz9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void e(ix9 ix9Var) {
        cz9 cz9Var = this.b.I;
        if (cz9Var != null) {
            uz9 uz9Var = cz9Var.a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override
    public final boolean p() {
        c3a c3aVar = this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null) {
            return cz9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void v(int i, int i2) {
        iy9 iy9Var;
        c3a c3aVar = this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null && (iy9Var = cz9Var.a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    @Override
    public final void z1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            qmd.d(pagetablecell, editable);
        }
        c3a c3aVar = this.b;
        c3aVar.w.requestLayout();
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null) {
            cz9Var.a();
        }
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void I1(ix9 ix9Var) {
    }
}
