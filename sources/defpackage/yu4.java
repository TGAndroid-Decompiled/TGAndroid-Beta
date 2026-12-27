package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class yu4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final zu4 e;

    public yu4(zu4 zu4Var, Context context, int i) {
        this.e = zu4Var;
        this.d = context;
        this.b = i;
        int M = an.M(18.0f);
        this.c = M;
        bv4 bv4Var = zu4Var.Q;
        nu4 nu4Var = bv4.p;
        LinearLayout b = bv4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
