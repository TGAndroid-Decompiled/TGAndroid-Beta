package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class yw9 extends oe3 {
    @Override
    public final void a(Context context, int i, v40 v40Var, Handler handler, p84 p84Var, ArrayList arrayList) {
        arrayList.add(new kq6(context, this.b, handler, p84Var, v40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, p84 p84Var, ArrayList arrayList) {
        zq6 zq6Var = new zq6(context);
        zq6Var.c = this.b;
        zq6Var.d = (short) 5000;
        zq6Var.e = handler;
        zq6Var.f = p84Var;
        zq6Var.g = (byte) 50;
        arrayList.add(new br6(zq6Var));
    }
}
