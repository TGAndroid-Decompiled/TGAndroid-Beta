package defpackage;

import android.content.Context;
public final class ymd implements ju2, iy3 {
    public ymd(Context context) {
    }

    @Override
    public final le0 a(Context context, String str, hy3 hy3Var) {
        le0 le0Var = new le0();
        int a = hy3Var.a(context, str, true);
        le0Var.b = a;
        if (a != 0) {
            le0Var.c = 1;
            return le0Var;
        }
        int b = hy3Var.b(context, str);
        le0Var.a = b;
        if (b != 0) {
            le0Var.c = -1;
        }
        return le0Var;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        return new mb4(pp2Var.e(vs7.class));
    }
}
