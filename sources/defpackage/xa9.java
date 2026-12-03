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
        da7 da7Var = (da7) view;
        da7Var.a((TLObject) cecVar.H, cecVar.A, true);
        da7Var.setOnClickListener(cecVar.E);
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
        da7 da7Var = new da7(context);
        da7Var.setBackground(wtb.L0(false));
        return da7Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }
}
