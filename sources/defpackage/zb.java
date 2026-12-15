package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends kjc {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, ag9 ag9Var, Context context, int i, jmc jmcVar, rxb rxbVar, byte b) {
        super(ag9Var, context, i, 0, false, jmcVar, rxbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        yf6 yf6Var;
        dg6 dg6Var;
        switch (this.Q) {
            case 2:
                super.t(bh9Var, i);
                pd8 pd8Var = (pd8) this.R;
                if (pd8Var.E) {
                    View view = bh9Var.a;
                    if ((view instanceof yf6) && (dg6Var = (yf6Var = (yf6) view).L) != null && dg6Var.a == pd8Var.y) {
                        yf6Var.a();
                        pd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(bh9Var, i);
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = vxb.F6;
                    rxbVar = ((e) fcVar).resourceProvider;
                    tl5 tl5Var = new tl5(parentActivity, i2, 21, 0, false, rxbVar);
                    tl5Var.setHeight(25);
                    return new bh9(tl5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i == 42) {
                    tl5 tl5Var2 = new tl5(zh1Var.getParentActivity(), vxb.F6, 21, 0, false, zh1.D0(zh1Var));
                    tl5Var2.setHeight(25);
                    return new bh9(tl5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                dm9 dm9Var = (dm9) obj;
                if (i == 0) {
                    return new bh9(new tl5(dm9Var.getContext(), vxb.F6, 13, 12, 4, false, false, dm9Var.H0));
                }
                if (i == 42) {
                    return new bh9(new tl5(dm9Var.getContext(), vxb.F6, 13, 12, 4, false, true, dm9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                g9b g9bVar = (g9b) obj;
                if (i == 42) {
                    Activity parentActivity2 = g9bVar.getParentActivity();
                    int i3 = vxb.F6;
                    rxbVar2 = ((e) g9bVar).resourceProvider;
                    tl5 tl5Var3 = new tl5(parentActivity2, i3, 21, 0, false, rxbVar2);
                    tl5Var3.setHeight(25);
                    return new bh9(tl5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                nrb nrbVar = (nrb) obj;
                if (i == 42) {
                    Activity parentActivity3 = nrbVar.getParentActivity();
                    int i4 = vxb.F6;
                    rxbVar3 = ((e) nrbVar).resourceProvider;
                    tl5 tl5Var4 = new tl5(parentActivity3, i4, 21, 0, false, rxbVar3);
                    tl5Var4.setHeight(25);
                    return new bh9(tl5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        yf6 yf6Var;
        dg6 dg6Var;
        switch (this.Q) {
            case 2:
                super.y(bh9Var);
                pd8 pd8Var = (pd8) this.R;
                if (pd8Var.E) {
                    View view = bh9Var.a;
                    if ((view instanceof yf6) && (dg6Var = (yf6Var = (yf6) view).L) != null && dg6Var.a == pd8Var.y) {
                        yf6Var.a();
                        pd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(bh9Var);
                return;
        }
    }

    public zb(f75 f75Var, ag9 ag9Var, Activity activity, int i, int i2, jmc jmcVar, rxb rxbVar, byte b) {
        super(ag9Var, activity, i, i2, true, jmcVar, rxbVar);
        this.Q = b;
        this.R = f75Var;
    }
}
