package defpackage;

import android.content.Context;
public final class wld implements os2, cv3 {
    @Override
    public final ud0 a(Context context, String str, bv3 bv3Var) {
        ud0 ud0Var = new ud0();
        int a = bv3Var.a(context, str, true);
        ud0Var.b = a;
        if (a != 0) {
            ud0Var.c = 1;
            return ud0Var;
        }
        int b = bv3Var.b(context, str);
        ud0Var.a = b;
        if (b != 0) {
            ud0Var.c = -1;
        }
        return ud0Var;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        return new v74(vn2Var.e(il7.class));
    }
}
