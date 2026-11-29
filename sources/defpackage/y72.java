package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class y72 extends lk8 {
    public final int G;
    public final s30 H;

    public y72(s30 s30Var, Context context, int i, wqb wqbVar, int i2) {
        super(context, i, null, wqbVar);
        this.H = s30Var;
        this.G = i2;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        d82 d82Var = (d82) this.H.e;
        if (!d82Var.n && this.G == 11 && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.E6(menu, ((zv1) d82Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((d82) this.H.e).b0(this, z);
    }

    @Override
    public final void k(lk8 lk8Var) {
        ((d82) this.H.e).c0(lk8Var);
    }

    @Override
    public final void l(pz pzVar) {
        ((d82) this.H.e).b.d1(pzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        d82 d82Var = (d82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < d82Var.K) {
            for (int length = d82Var.L.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = d82Var.L;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            d82Var.L[i] = (CharSequence) arrayList.remove(0);
            d82Var.N++;
            i++;
        }
        d82Var.n0();
        d82Var.l0 = (d82Var.u0 + i) - 1;
        d82Var.s.setItemAnimator(d82Var.w);
        d82Var.r.f();
        return true;
    }
}
