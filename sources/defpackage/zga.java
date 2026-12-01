package defpackage;

import android.content.Context;
import android.view.View;
public final class zga extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        Object obj = fdcVar.H;
        if (obj instanceof ww8) {
            ww8 ww8Var = (ww8) obj;
            ((bha) view).b(fdcVar.m, ww8Var.d, ww8Var.e, z);
        } else if (obj instanceof sf7) {
            ((bha) view).a(fdcVar.m, ((sf7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new bha(context);
    }
}
