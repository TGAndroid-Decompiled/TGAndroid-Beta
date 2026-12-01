package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class w72 extends lm8 {
    public final int G;
    public final c30 H;

    public w72(c30 c30Var, Context context, int i, vsb vsbVar, int i2) {
        super(context, i, null, vsbVar);
        this.H = c30Var;
        this.G = i2;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        b82 b82Var = (b82) this.H.e;
        if (!b82Var.J && this.G == 11 && bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.D6(menu, ((ov1) b82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        q53 q53Var = b82.E1;
        ((b82) this.H.e).p0(this, z);
    }

    @Override
    public final void k(lm8 lm8Var) {
        q53 q53Var = b82.E1;
        ((b82) this.H.e).q0(lm8Var);
    }

    @Override
    public final void l(bz bzVar) {
        ((b82) this.H.e).d.A0(bzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        b82 b82Var = (b82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < b82Var.V) {
            for (int length = b82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = b82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            b82Var.W[i] = (CharSequence) arrayList.remove(0);
            b82Var.b0++;
            i++;
        }
        q53 q53Var = b82.E1;
        b82Var.B0();
        b82Var.w0 = (b82Var.F0 + i) - 1;
        b82Var.L.setItemAnimator(b82Var.M);
        b82Var.K.f();
        return true;
    }
}
