package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x89 extends pb9 {
    public final Context c;
    public final b99 d;

    public x89(b99 b99Var, Context context) {
        this.d = b99Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        b99 b99Var = this.d;
        int i2 = b99Var.f;
        if (b99Var.e < 0) {
            i = b99Var.getMediaDataController().h.size();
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
        b99 b99Var = this.d;
        if (i == b99Var.c) {
            return 2;
        }
        if (i == b99Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        b99 b99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) b99Var.getMediaDataController().h.get(i - b99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) b99Var).currentAccount;
        boolean contains = str.contains(nv6.d0(i2).S());
        i3 = ((e) b99Var).currentAccount;
        ((hb0) vc9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        wn5 wn5Var;
        a99 a99Var;
        b99 b99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            wn5Var = ((e) b99Var).parentLayout;
            svb svbVar = new svb(context, wn5Var, 2);
            svbVar.setImportantForAccessibility(4);
            svbVar.x = b99Var;
            a99Var = svbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    a99Var = new hb0(context, true, true);
                } else {
                    View u72Var = new u72(context, (byte) 22);
                    u72Var.setTag(-33024);
                    a99Var = u72Var;
                }
            } else {
                a99 a99Var2 = new a99(b99Var, context);
                a99Var2.a(false);
                a99Var = a99Var2;
            }
        } else {
            iqb iqbVar = new iqb(context);
            iqbVar.setText(ue6.M0(2131751309, null));
            a99Var = iqbVar;
        }
        return new vc9(a99Var);
    }
}
