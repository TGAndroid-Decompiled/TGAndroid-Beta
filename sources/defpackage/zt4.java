package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class zt4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final au4 e;

    public zt4(au4 au4Var, Context context, int i) {
        this.e = au4Var;
        this.d = context;
        this.b = i;
        int M = cm.M(18.0f);
        this.c = M;
        cu4 cu4Var = au4Var.Q;
        ot4 ot4Var = cu4.p;
        LinearLayout b = cu4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
