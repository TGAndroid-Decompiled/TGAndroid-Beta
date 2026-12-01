package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z89 extends sb9 {
    public final Context c;
    public final d99 d;

    public z89(d99 d99Var, Context context) {
        this.d = d99Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        d99 d99Var = this.d;
        int i2 = d99Var.f;
        if (d99Var.e < 0) {
            i = d99Var.getMediaDataController().h.size();
        } else {
            i = 0;
        }
        return i2 + i + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        d99 d99Var = this.d;
        if (i == d99Var.c) {
            return 2;
        }
        if (i == d99Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        d99 d99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) d99Var.getMediaDataController().h.get(i - d99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) d99Var).currentAccount;
        boolean contains = str.contains(ov6.d0(i2).S());
        i3 = ((e) d99Var).currentAccount;
        ((hb0) yc9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        xn5 xn5Var;
        c99 c99Var;
        d99 d99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            xn5Var = ((e) d99Var).parentLayout;
            vvb vvbVar = new vvb(context, xn5Var, 2);
            vvbVar.setImportantForAccessibility(4);
            vvbVar.x = d99Var;
            c99Var = vvbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    c99Var = new hb0(context, true, true);
                } else {
                    View u72Var = new u72(context, (byte) 22);
                    u72Var.setTag(-33024);
                    c99Var = u72Var;
                }
            } else {
                c99 c99Var2 = new c99(d99Var, context);
                c99Var2.a(false);
                c99Var = c99Var2;
            }
        } else {
            lqb lqbVar = new lqb(context);
            lqbVar.setText(ve6.M0(2131751309, null));
            c99Var = lqbVar;
        }
        return new yc9(c99Var);
    }
}
