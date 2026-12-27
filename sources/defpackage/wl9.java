package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wl9 extends no9 {
    public final Context c;
    public final am9 d;

    public wl9(am9 am9Var, Context context) {
        this.d = am9Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        am9 am9Var = this.d;
        int i2 = am9Var.f;
        if (am9Var.e < 0) {
            i = am9Var.getMediaDataController().h.size();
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
        am9 am9Var = this.d;
        if (i == am9Var.c) {
            return 2;
        }
        if (i == am9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        am9 am9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) am9Var.getMediaDataController().h.get(i - am9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) am9Var).currentAccount;
        boolean contains = str.contains(q57.e0(i2).T());
        i3 = ((e) am9Var).currentAccount;
        ((pd0) pp9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        yw5 yw5Var;
        zl9 zl9Var;
        am9 am9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            yw5Var = ((e) am9Var).parentLayout;
            oud oudVar = new oud(context, yw5Var, 2);
            oudVar.setImportantForAccessibility(4);
            oudVar.y = am9Var;
            zl9Var = oudVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    zl9Var = new pd0(context, true, true);
                } else {
                    View ga2Var = new ga2(context, (byte) 22);
                    ga2Var.setTag(-33024);
                    zl9Var = ga2Var;
                }
            } else {
                zl9 zl9Var2 = new zl9(am9Var, context);
                zl9Var2.a(false);
                zl9Var = zl9Var2;
            }
        } else {
            xod xodVar = new xod(context);
            xodVar.setText(qo6.M0(2131751275, null));
            zl9Var = xodVar;
        }
        return new pp9(zl9Var);
    }
}
