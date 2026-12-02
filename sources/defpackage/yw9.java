package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class yw9 extends ne3 {
    @Override
    public final void a(Context context, int i, u40 u40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        arrayList.add(new jq6(context, this.b, handler, o84Var, u40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        yq6 yq6Var = new yq6(context);
        yq6Var.c = this.b;
        yq6Var.d = (short) 5000;
        yq6Var.e = handler;
        yq6Var.f = o84Var;
        yq6Var.g = (byte) 50;
        arrayList.add(new ar6(yq6Var));
    }
}
