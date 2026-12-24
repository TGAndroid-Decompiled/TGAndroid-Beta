package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends suc {
    public final byte T;
    public final Object U;

    public zb(KeyEvent.Callback callback, uo9 uo9Var, Context context, int i, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, context, i, 0, false, dycVar, h8cVar);
        this.T = b;
        this.U = callback;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        qm6 qm6Var;
        vm6 vm6Var;
        switch (this.T) {
            case 2:
                super.t(vp9Var, i);
                yl8 yl8Var = (yl8) this.U;
                if (yl8Var.H) {
                    View view = vp9Var.a;
                    if ((view instanceof qm6) && (vm6Var = (qm6Var = (qm6) view).O) != null && vm6Var.a == yl8Var.y) {
                        qm6Var.a();
                        yl8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(vp9Var, i);
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        h8c h8cVar2;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    xr5 xr5Var = new xr5(fcVar.getParentActivity(), l8c.F6, 21, 0, false, fc.J0(fcVar));
                    xr5Var.setHeight(25);
                    return new vp9(xr5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                rj1 rj1Var = (rj1) obj;
                if (i == 42) {
                    xr5 xr5Var2 = new xr5(rj1Var.getParentActivity(), l8c.F6, 21, 0, false, rj1.K0(rj1Var));
                    xr5Var2.setHeight(25);
                    return new vp9(xr5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                yu9 yu9Var = (yu9) obj;
                if (i == 0) {
                    return new vp9(new xr5(yu9Var.getContext(), l8c.F6, 13, 12, 4, false, false, yu9Var.K0));
                }
                if (i == 42) {
                    return new vp9(new xr5(yu9Var.getContext(), l8c.F6, 13, 12, 4, false, true, yu9Var.K0));
                }
                return super.x(viewGroup, i);
            case 4:
                djb djbVar = (djb) obj;
                if (i == 42) {
                    Activity parentActivity = djbVar.getParentActivity();
                    int i2 = l8c.F6;
                    h8cVar = ((e) djbVar).resourceProvider;
                    xr5 xr5Var3 = new xr5(parentActivity, i2, 21, 0, false, h8cVar);
                    xr5Var3.setHeight(25);
                    return new vp9(xr5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                d2c d2cVar = (d2c) obj;
                if (i == 42) {
                    Activity parentActivity2 = d2cVar.getParentActivity();
                    int i3 = l8c.F6;
                    h8cVar2 = ((e) d2cVar).resourceProvider;
                    xr5 xr5Var4 = new xr5(parentActivity2, i3, 21, 0, false, h8cVar2);
                    xr5Var4.setHeight(25);
                    return new vp9(xr5Var4);
                }
                return super.x(viewGroup, i);
            case 6:
                evc evcVar = (evc) obj;
                if (i == 0) {
                    return new vp9(new xr5(evcVar.getContext(), l8c.F6, 13, 12, 4, false, false, evcVar.K0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        qm6 qm6Var;
        vm6 vm6Var;
        switch (this.T) {
            case 2:
                super.y(vp9Var);
                yl8 yl8Var = (yl8) this.U;
                if (yl8Var.H) {
                    View view = vp9Var.a;
                    if ((view instanceof qm6) && (vm6Var = (qm6Var = (qm6) view).O) != null && vm6Var.a == yl8Var.y) {
                        qm6Var.a();
                        yl8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(vp9Var);
                return;
        }
    }

    public zb(hd5 hd5Var, uo9 uo9Var, Activity activity, int i, int i2, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, activity, i, i2, true, dycVar, h8cVar);
        this.T = b;
        this.U = hd5Var;
    }
}
