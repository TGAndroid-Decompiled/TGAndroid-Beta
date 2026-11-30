package defpackage;

import android.content.Context;
public final class zhd implements dr2, it3 {
    @Override
    public final rc0 a(Context context, String str, ht3 ht3Var) {
        rc0 rc0Var = new rc0();
        int a = ht3Var.a(context, str, true);
        rc0Var.b = a;
        if (a != 0) {
            rc0Var.c = 1;
            return rc0Var;
        }
        int b = ht3Var.b(context, str);
        rc0Var.a = b;
        if (b != 0) {
            rc0Var.c = -1;
        }
        return rc0Var;
    }

    @Override
    public final Object b0(km2 km2Var) {
        return new b64(km2Var.d(wi7.class));
    }
}
