package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class xm8 extends fn8 {
    public final an8 G;

    public xm8(an8 an8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = an8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(fn8 fn8Var) {
        this.G.d.p0(fn8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        cn8 cn8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < cn8Var.n) {
            for (int length = cn8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = cn8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            cn8Var.w[i] = (CharSequence) arrayList.remove(0);
            cn8Var.E++;
            i++;
        }
        cn8Var.v0();
        cn8Var.h0 = (cn8Var.o0 + i) - 1;
        cn8Var.b.f();
        return true;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
    }
}
