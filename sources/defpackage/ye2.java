package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ye2 extends ie9 {
    public final Context c;
    public final ze2 d;

    public ye2(ze2 ze2Var, Context context) {
        this.d = ze2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ze2 ze2Var = this.d;
        if (!ze2Var.d.isEmpty()) {
            i = ze2Var.n.size() + 1;
        } else {
            i = 0;
        }
        return i + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        View view = ef9Var.a;
        int d = d(i);
        ze2 ze2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ze2Var.n.get(i - 3);
                    boolean contains = ze2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ze2Var).currentAccount;
                    ((ac0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((vj5) view).setText(fg6.M0(2131747497, null));
            return;
        }
        atb atbVar = (atb) view;
        qwb.X(atbVar.getTextView(), svb.B6, null);
        int i3 = ze2Var.s;
        if (i3 == 1) {
            atbVar.setText(fg6.M0(2131751105, null));
        } else if (i3 == 0) {
            atbVar.setText(fg6.M0(2131751117, null));
        } else if (i3 == 2) {
            atbVar.setText(fg6.M0(2131751387, null));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new ef9(new ac0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ze2 ze2Var = this.d;
                ul.D2(ze2Var.r);
                frameLayout.addView(ze2Var.r);
                frameLayout.setLayoutParams(new qe9(-1, -2));
                return new ef9(frameLayout);
            }
            return new ef9(new vj5(context, 23));
        }
        return new ef9(new atb(context));
    }
}
