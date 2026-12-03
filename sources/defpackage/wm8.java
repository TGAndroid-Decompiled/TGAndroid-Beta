package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class wm8 extends en8 {
    public final zm8 G;

    public wm8(zm8 zm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = zm8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(en8 en8Var) {
        this.G.d.p0(en8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        bn8 bn8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        oz ozVar = this.d;
        ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < bn8Var.n) {
            for (int length = bn8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = bn8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            bn8Var.w[i] = (CharSequence) arrayList.remove(0);
            bn8Var.E++;
            i++;
        }
        bn8Var.v0();
        bn8Var.h0 = (bn8Var.o0 + i) - 1;
        bn8Var.b.f();
        return true;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
    }
}
