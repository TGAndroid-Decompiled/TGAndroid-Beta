package defpackage;

import android.content.Context;
public final class wq6 implements ar6 {
    public final byte a;
    public final Context b;
    public final qq4 c;

    public wq6(Context context, qq4 qq4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = qq4Var;
    }

    @Override
    public final int a(Object obj) {
        byte b = this.a;
        qq4 qq4Var = this.c;
        Context context = this.b;
        sq6 sq6Var = (sq6) obj;
        switch (b) {
            case 0:
                String str = sq6Var.b;
                if ((!str.equals(qq4Var.t) && !str.equals(br6.c(qq4Var))) || !sq6Var.c(context, qq4Var, false) || !sq6Var.d(qq4Var)) {
                    return 0;
                }
                return 1;
            default:
                return sq6Var.e(context, qq4Var) ? 1 : 0;
        }
    }
}
