package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class wh5 implements we, iyc {
    public final byte a;
    public final xh5 b;

    public wh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        xh5 xh5Var = this.b;
        if (!xh5Var.c.h(htcVar)) {
            int i = htcVar.d;
            if (i != 2 && htcVar.a != 17) {
                if (i == 1) {
                    xh5Var.r = !xh5Var.r;
                    xh5Var.b.j3.O(true);
                    xh5Var.g0(true);
                    return;
                } else if (i == 3) {
                    u71 u71Var = xh5Var.c;
                    xh5Var.s = true;
                    u71Var.h = true;
                    xh5Var.b.j3.O(true);
                    xh5Var.g0(true);
                    return;
                } else if (i == 4) {
                    u71 u71Var2 = xh5Var.c;
                    xh5Var.s = false;
                    u71Var2.h = false;
                    xh5Var.b.j3.O(true);
                    xh5Var.g0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xh5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            xh5Var.presentFragment(new yx1(bundle));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.j0();
                return;
            default:
                xh5Var.finishFragment();
                return;
        }
    }
}
