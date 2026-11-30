package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class wb extends jdc {
    public final byte Q;
    public final Object R;

    public wb(KeyEvent.Callback callback, ra9 ra9Var, Context context, int i, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, context, i, 0, false, ggcVar, trbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        qb6 qb6Var;
        vb6 vb6Var;
        switch (this.Q) {
            case 2:
                super.t(ub9Var, i);
                h88 h88Var = (h88) this.R;
                if (h88Var.E) {
                    View view = ub9Var.a;
                    if ((view instanceof qb6) && (vb6Var = (qb6Var = (qb6) view).L) != null && vb6Var.a == h88Var.y) {
                        qb6Var.a();
                        h88Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(ub9Var, i);
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i == 42) {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = xrb.L6;
                    trbVar = ((e) ccVar).resourceProvider;
                    oh5 oh5Var = new oh5(parentActivity, i2, 21, 0, false, trbVar);
                    oh5Var.setHeight(25);
                    return new ub9(oh5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                pg1 pg1Var = (pg1) obj;
                if (i == 42) {
                    oh5 oh5Var2 = new oh5(pg1Var.getParentActivity(), xrb.L6, 21, 0, false, pg1.B0(pg1Var));
                    oh5Var2.setHeight(25);
                    return new ub9(oh5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                dh9 dh9Var = (dh9) obj;
                if (i == 0) {
                    return new ub9(new oh5(dh9Var.getContext(), xrb.L6, 13, 12, 4, false, false, dh9Var.J0));
                }
                if (i == 42) {
                    return new ub9(new oh5(dh9Var.getContext(), xrb.L6, 13, 12, 4, false, true, dh9Var.J0));
                }
                return super.x(viewGroup, i);
            case 4:
                h3b h3bVar = (h3b) obj;
                if (i == 42) {
                    Activity parentActivity2 = h3bVar.getParentActivity();
                    int i3 = xrb.L6;
                    trbVar2 = ((e) h3bVar).resourceProvider;
                    oh5 oh5Var3 = new oh5(parentActivity2, i3, 21, 0, false, trbVar2);
                    oh5Var3.setHeight(25);
                    return new ub9(oh5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                qlb qlbVar = (qlb) obj;
                if (i == 42) {
                    Activity parentActivity3 = qlbVar.getParentActivity();
                    int i4 = xrb.L6;
                    trbVar3 = ((e) qlbVar).resourceProvider;
                    oh5 oh5Var4 = new oh5(parentActivity3, i4, 21, 0, false, trbVar3);
                    oh5Var4.setHeight(25);
                    return new ub9(oh5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        qb6 qb6Var;
        vb6 vb6Var;
        switch (this.Q) {
            case 2:
                super.y(ub9Var);
                h88 h88Var = (h88) this.R;
                if (h88Var.E) {
                    View view = ub9Var.a;
                    if ((view instanceof qb6) && (vb6Var = (qb6Var = (qb6) view).L) != null && vb6Var.a == h88Var.y) {
                        qb6Var.a();
                        h88Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(ub9Var);
                return;
        }
    }

    public wb(e35 e35Var, ra9 ra9Var, Activity activity, int i, int i2, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, activity, i, i2, true, ggcVar, trbVar);
        this.Q = b;
        this.R = e35Var;
    }
}
