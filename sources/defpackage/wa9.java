package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class wa9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ba7 ba7Var = (ba7) view;
        ba7Var.a((TLObject) becVar.H, becVar.A, true);
        ba7Var.setOnClickListener(becVar.E);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.C == becVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        ba7 ba7Var = new ba7(context);
        ba7Var.setBackground(wtb.L0(false));
        return ba7Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.C == becVar2.C) {
            return true;
        }
        return false;
    }
}
