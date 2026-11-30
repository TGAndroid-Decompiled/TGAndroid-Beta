package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class xt9 extends xc3 {
    @Override
    public final void a(Context context, int i, x30 x30Var, Handler handler, w64 w64Var, ArrayList arrayList) {
        arrayList.add(new pn6(context, this.b, handler, w64Var, x30Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, w64 w64Var, ArrayList arrayList) {
        eo6 eo6Var = new eo6(context);
        eo6Var.c = this.b;
        eo6Var.d = (short) 5000;
        eo6Var.e = handler;
        eo6Var.f = w64Var;
        eo6Var.g = (byte) 50;
        arrayList.add(new go6(eo6Var));
    }
}
