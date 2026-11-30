package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x79 extends qa9 {
    public final Context c;
    public final b89 d;

    public x79(b89 b89Var, Context context) {
        this.d = b89Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        b89 b89Var = this.d;
        int i2 = b89Var.f;
        if (b89Var.e < 0) {
            i = b89Var.getMediaDataController().h.size();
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
        b89 b89Var = this.d;
        if (i == b89Var.c) {
            return 2;
        }
        if (i == b89Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        b89 b89Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) b89Var.getMediaDataController().h.get(i - b89Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) b89Var).currentAccount;
        boolean contains = str.contains(qu6.d0(i2).S());
        i3 = ((e) b89Var).currentAccount;
        ((xa0) ub9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        zm5 zm5Var;
        a89 a89Var;
        b89 b89Var = this.d;
        Context context = this.c;
        if (i == 0) {
            zm5Var = ((e) b89Var).parentLayout;
            qub qubVar = new qub(context, zm5Var, 2);
            qubVar.setImportantForAccessibility(4);
            qubVar.x = b89Var;
            a89Var = qubVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    a89Var = new xa0(context, true, true);
                } else {
                    View a72Var = new a72(context, (byte) 22);
                    a72Var.setTag(-33024);
                    a89Var = a72Var;
                }
            } else {
                a89 a89Var2 = new a89(b89Var, context);
                a89Var2.a(false);
                a89Var = a89Var2;
            }
        } else {
            fpb fpbVar = new fpb(context);
            fpbVar.setText(xd6.M0(2131751309, null));
            a89Var = fpbVar;
        }
        return new ub9(a89Var);
    }
}
