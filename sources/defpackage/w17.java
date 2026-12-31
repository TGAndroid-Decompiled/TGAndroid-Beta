package defpackage;

import android.text.TextUtils;
public final class w17 implements f27 {
    public final byte a;
    public final g27 b;
    public final Object c;

    public w17(g27 g27Var, Object obj, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = obj;
    }

    @Override
    public final void a(l07 l07Var) {
        byte b = this.a;
        Object obj = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                n17 n17Var = g27Var.j;
                n17Var.t();
                ((kn2) obj).e(n17Var.t);
                return;
            default:
                String str = ((fw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    log.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                n17 n17Var2 = g27Var.j;
                n17Var2.t();
                yl8 yl8Var = n17Var2.t;
                if (!yl8Var.m0(17)) {
                    log.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                zye y0 = yl8Var.y0();
                yye yyeVar = new yye();
                for (int i = 0; i < y0.o(); i++) {
                    if (TextUtils.equals(y0.m(i, yyeVar, 0L).b.a, str)) {
                        yl8Var.O(i);
                        return;
                    }
                }
                return;
        }
    }
}
