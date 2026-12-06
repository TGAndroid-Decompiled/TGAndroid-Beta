package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class x95 implements td, kkc {
    public final byte a;
    public final y95 b;

    public x95(y95 y95Var, byte b) {
        this.a = b;
        this.b = y95Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        y95 y95Var = this.b;
        if (!y95Var.c.h(yfcVar)) {
            int i = yfcVar.d;
            if (i != 2 && yfcVar.a != 17) {
                if (i == 1) {
                    y95Var.r = !y95Var.r;
                    y95Var.b.h3.O(true);
                    y95Var.Z(true);
                    return;
                } else if (i == 3) {
                    y51 y51Var = y95Var.c;
                    y95Var.s = true;
                    y51Var.h = true;
                    y95Var.b.h3.O(true);
                    y95Var.Z(true);
                    return;
                } else if (i == 4) {
                    y51 y51Var2 = y95Var.c;
                    y95Var.s = false;
                    y51Var2.h = false;
                    y95Var.b.h3.O(true);
                    y95Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", y95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            y95Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        y95 y95Var = this.b;
        switch (b) {
            case 0:
                y95Var.c0();
                return;
            default:
                y95Var.finishFragment();
                return;
        }
    }
}
