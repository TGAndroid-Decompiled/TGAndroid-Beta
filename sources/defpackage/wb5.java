package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class wb5 implements vd, xmc {
    public final byte a;
    public final yb5 b;

    public wb5(yb5 yb5Var, byte b) {
        this.a = b;
        this.b = yb5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        yb5 yb5Var = this.b;
        if (!yb5Var.c.h(iicVar)) {
            int i = iicVar.d;
            if (i != 2 && iicVar.a != 17) {
                if (i == 1) {
                    yb5Var.r = !yb5Var.r;
                    yb5Var.b.h3.O(true);
                    yb5Var.a0(true);
                    return;
                } else if (i == 3) {
                    d61 d61Var = yb5Var.c;
                    yb5Var.s = true;
                    d61Var.h = true;
                    yb5Var.b.h3.O(true);
                    yb5Var.a0(true);
                    return;
                } else if (i == 4) {
                    d61 d61Var2 = yb5Var.c;
                    yb5Var.s = false;
                    d61Var2.h = false;
                    yb5Var.b.h3.O(true);
                    yb5Var.a0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", yb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            yb5Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        yb5 yb5Var = this.b;
        switch (b) {
            case 0:
                yb5Var.d0();
                return;
            default:
                yb5Var.finishFragment();
                return;
        }
    }
}
