package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class xw9 extends ne3 {
    @Override
    public final void a(Context context, int i, u40 u40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        arrayList.add(new iq6(context, this.b, handler, o84Var, u40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        xq6 xq6Var = new xq6(context);
        xq6Var.c = this.b;
        xq6Var.d = (short) 5000;
        xq6Var.e = handler;
        xq6Var.f = o84Var;
        xq6Var.g = (byte) 50;
        arrayList.add(new zq6(xq6Var));
    }
}
