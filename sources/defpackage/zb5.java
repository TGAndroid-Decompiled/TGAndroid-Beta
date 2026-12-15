package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class zb5 implements vd, anc {
    public final byte a;
    public final ac5 b;

    public zb5(ac5 ac5Var, byte b) {
        this.a = b;
        this.b = ac5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ac5 ac5Var = this.b;
        if (!ac5Var.c.h(kicVar)) {
            int i = kicVar.d;
            if (i != 2 && kicVar.a != 17) {
                if (i == 1) {
                    ac5Var.r = !ac5Var.r;
                    ac5Var.b.h3.O(true);
                    ac5Var.a0(true);
                    return;
                } else if (i == 3) {
                    d61 d61Var = ac5Var.c;
                    ac5Var.s = true;
                    d61Var.h = true;
                    ac5Var.b.h3.O(true);
                    ac5Var.a0(true);
                    return;
                } else if (i == 4) {
                    d61 d61Var2 = ac5Var.c;
                    ac5Var.s = false;
                    d61Var2.h = false;
                    ac5Var.b.h3.O(true);
                    ac5Var.a0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ac5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            ac5Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ac5 ac5Var = this.b;
        switch (b) {
            case 0:
                ac5Var.d0();
                return;
            default:
                ac5Var.finishFragment();
                return;
        }
    }
}
