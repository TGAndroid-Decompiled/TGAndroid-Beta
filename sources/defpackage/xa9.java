package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class xa9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ca7 ca7Var = (ca7) view;
        ca7Var.a((TLObject) cecVar.H, cecVar.A, true);
        ca7Var.setOnClickListener(cecVar.E);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ca7 ca7Var = new ca7(context);
        ca7Var.setBackground(xtb.L0(false));
        return ca7Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }
}
