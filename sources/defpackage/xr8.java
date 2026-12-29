package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class xr8 extends ds8 {
    public final yr8 J;

    public xr8(yr8 yr8Var, Context context, int i, cr6 cr6Var) {
        super(context, i, cr6Var, null);
        this.J = yr8Var;
    }

    @Override
    public final boolean f() {
        ci9 W;
        as8 as8Var = this.J.d;
        ome omeVar = as8Var.c;
        View I = omeVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = omeVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = as8Var.H;
            if (i == as8Var.n && b == (as8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(ds8 ds8Var) {
        ci9 W;
        int b;
        as8 as8Var = this.J.d;
        ome omeVar = as8Var.c;
        View I = omeVar.I(ds8Var);
        if (I == null) {
            W = null;
        } else {
            W = omeVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return as8Var.x[b - as8Var.r0];
        }
        return false;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(ds8 ds8Var, boolean z) {
        ci9 W;
        int b;
        as8 as8Var = this.J.d;
        as8Var.c.getChildCount();
        if (z && as8Var.P) {
            Arrays.fill(as8Var.x, false);
            for (int i = as8Var.r0; i < as8Var.r0 + as8Var.H; i++) {
                ci9 N = as8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ds8) {
                        ((ds8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ds8Var, z);
        ome omeVar = as8Var.c;
        View I = omeVar.I(ds8Var);
        if (I == null) {
            W = null;
        } else {
            W = omeVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            as8Var.x[b - as8Var.r0] = z;
        }
        as8Var.s0();
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ds8 ds8Var) {
        this.J.d.x0(ds8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        as8 as8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            as8Var.c.getClass();
            int U = RecyclerView.U(this) - as8Var.r0;
            if (U >= 0) {
                p00 p00Var = this.d;
                p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < as8Var.n) {
                    for (int length = as8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = as8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    as8Var.w[i] = (CharSequence) arrayList.remove(0);
                    as8Var.H++;
                    i++;
                }
                as8Var.D0();
                as8Var.k0 = (as8Var.r0 + i) - 1;
                as8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return this.J.d.P;
    }
}
