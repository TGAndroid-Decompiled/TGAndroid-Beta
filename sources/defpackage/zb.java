package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends vjc {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, gg9 gg9Var, Context context, int i, vmc vmcVar, cyb cybVar, byte b) {
        super(gg9Var, context, i, 0, false, vmcVar, cybVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        dg6 dg6Var;
        ig6 ig6Var;
        switch (this.Q) {
            case 2:
                super.t(hh9Var, i);
                vd8 vd8Var = (vd8) this.R;
                if (vd8Var.E) {
                    View view = hh9Var.a;
                    if ((view instanceof dg6) && (ig6Var = (dg6Var = (dg6) view).L) != null && ig6Var.a == vd8Var.y) {
                        dg6Var.a();
                        vd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(hh9Var, i);
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = gyb.F6;
                    cybVar = ((e) fcVar).resourceProvider;
                    yl5 yl5Var = new yl5(parentActivity, i2, 21, 0, false, cybVar);
                    yl5Var.setHeight(25);
                    return new hh9(yl5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i == 42) {
                    yl5 yl5Var2 = new yl5(zh1Var.getParentActivity(), gyb.F6, 21, 0, false, zh1.D0(zh1Var));
                    yl5Var2.setHeight(25);
                    return new hh9(yl5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                jm9 jm9Var = (jm9) obj;
                if (i == 0) {
                    return new hh9(new yl5(jm9Var.getContext(), gyb.F6, 13, 12, 4, false, false, jm9Var.H0));
                }
                if (i == 42) {
                    return new hh9(new yl5(jm9Var.getContext(), gyb.F6, 13, 12, 4, false, true, jm9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                m9b m9bVar = (m9b) obj;
                if (i == 42) {
                    Activity parentActivity2 = m9bVar.getParentActivity();
                    int i3 = gyb.F6;
                    cybVar2 = ((e) m9bVar).resourceProvider;
                    yl5 yl5Var3 = new yl5(parentActivity2, i3, 21, 0, false, cybVar2);
                    yl5Var3.setHeight(25);
                    return new hh9(yl5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                bsb bsbVar = (bsb) obj;
                if (i == 42) {
                    Activity parentActivity3 = bsbVar.getParentActivity();
                    int i4 = gyb.F6;
                    cybVar3 = ((e) bsbVar).resourceProvider;
                    yl5 yl5Var4 = new yl5(parentActivity3, i4, 21, 0, false, cybVar3);
                    yl5Var4.setHeight(25);
                    return new hh9(yl5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        dg6 dg6Var;
        ig6 ig6Var;
        switch (this.Q) {
            case 2:
                super.y(hh9Var);
                vd8 vd8Var = (vd8) this.R;
                if (vd8Var.E) {
                    View view = hh9Var.a;
                    if ((view instanceof dg6) && (ig6Var = (dg6Var = (dg6) view).L) != null && ig6Var.a == vd8Var.y) {
                        dg6Var.a();
                        vd8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(hh9Var);
                return;
        }
    }

    public zb(k75 k75Var, gg9 gg9Var, Activity activity, int i, int i2, vmc vmcVar, cyb cybVar, byte b) {
        super(gg9Var, activity, i, i2, true, vmcVar, cybVar);
        this.Q = b;
        this.R = k75Var;
    }
}
