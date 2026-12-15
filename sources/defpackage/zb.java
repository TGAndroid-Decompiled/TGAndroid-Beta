package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends rjc {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, dg9 dg9Var, Context context, int i, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, context, i, 0, false, qmcVar, yxbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        ag6 ag6Var;
        fg6 fg6Var;
        switch (this.Q) {
            case 2:
                super.t(eh9Var, i);
                sd8 sd8Var = (sd8) this.R;
                if (sd8Var.E) {
                    View view = eh9Var.a;
                    if ((view instanceof ag6) && (fg6Var = (ag6Var = (ag6) view).L) != null && fg6Var.a == sd8Var.y) {
                        ag6Var.a();
                        sd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(eh9Var, i);
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = cyb.F6;
                    yxbVar = ((e) fcVar).resourceProvider;
                    vl5 vl5Var = new vl5(parentActivity, i2, 21, 0, false, yxbVar);
                    vl5Var.setHeight(25);
                    return new eh9(vl5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i == 42) {
                    vl5 vl5Var2 = new vl5(zh1Var.getParentActivity(), cyb.F6, 21, 0, false, zh1.D0(zh1Var));
                    vl5Var2.setHeight(25);
                    return new eh9(vl5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                gm9 gm9Var = (gm9) obj;
                if (i == 0) {
                    return new eh9(new vl5(gm9Var.getContext(), cyb.F6, 13, 12, 4, false, false, gm9Var.H0));
                }
                if (i == 42) {
                    return new eh9(new vl5(gm9Var.getContext(), cyb.F6, 13, 12, 4, false, true, gm9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                j9b j9bVar = (j9b) obj;
                if (i == 42) {
                    Activity parentActivity2 = j9bVar.getParentActivity();
                    int i3 = cyb.F6;
                    yxbVar2 = ((e) j9bVar).resourceProvider;
                    vl5 vl5Var3 = new vl5(parentActivity2, i3, 21, 0, false, yxbVar2);
                    vl5Var3.setHeight(25);
                    return new eh9(vl5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                urb urbVar = (urb) obj;
                if (i == 42) {
                    Activity parentActivity3 = urbVar.getParentActivity();
                    int i4 = cyb.F6;
                    yxbVar3 = ((e) urbVar).resourceProvider;
                    vl5 vl5Var4 = new vl5(parentActivity3, i4, 21, 0, false, yxbVar3);
                    vl5Var4.setHeight(25);
                    return new eh9(vl5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(eh9 eh9Var) {
        ag6 ag6Var;
        fg6 fg6Var;
        switch (this.Q) {
            case 2:
                super.y(eh9Var);
                sd8 sd8Var = (sd8) this.R;
                if (sd8Var.E) {
                    View view = eh9Var.a;
                    if ((view instanceof ag6) && (fg6Var = (ag6Var = (ag6) view).L) != null && fg6Var.a == sd8Var.y) {
                        ag6Var.a();
                        sd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(eh9Var);
                return;
        }
    }

    public zb(h75 h75Var, dg9 dg9Var, Activity activity, int i, int i2, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, activity, i, i2, true, qmcVar, yxbVar);
        this.Q = b;
        this.R = h75Var;
    }
}
