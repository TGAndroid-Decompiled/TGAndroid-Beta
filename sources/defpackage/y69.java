package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y69 extends t99 {
    public final Context c;
    public final c79 d;

    public y69(c79 c79Var, Context context) {
        this.d = c79Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        c79 c79Var = this.d;
        int i2 = c79Var.f;
        if (c79Var.e < 0) {
            i = c79Var.getMediaDataController().h.size();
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
        c79 c79Var = this.d;
        if (i == c79Var.c) {
            return 2;
        }
        if (i == c79Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        c79 c79Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c79Var.getMediaDataController().h.get(i - c79Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) c79Var).currentAccount;
        boolean contains = str.contains(iu6.d0(i2).S());
        i3 = ((e) c79Var).currentAccount;
        ((xb0) xa9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        qm5 qm5Var;
        b79 b79Var;
        c79 c79Var = this.d;
        Context context = this.c;
        if (i == 0) {
            qm5Var = ((e) c79Var).parentLayout;
            vtb vtbVar = new vtb(context, qm5Var, 2);
            vtbVar.setImportantForAccessibility(4);
            vtbVar.x = c79Var;
            b79Var = vtbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    b79Var = new xb0(context, true, true);
                } else {
                    View w72Var = new w72(context, (byte) 22);
                    w72Var.setTag(-33024);
                    b79Var = w72Var;
                }
            } else {
                b79 b79Var2 = new b79(c79Var, context);
                b79Var2.a(false);
                b79Var = b79Var2;
            }
        } else {
            job jobVar = new job(context);
            jobVar.setText(nd6.M0(2131751285, null));
            b79Var = jobVar;
        }
        return new xa9(b79Var);
    }
}
