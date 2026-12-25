package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends jtc {
    public final byte T;
    public final Object U;

    public zb(KeyEvent.Callback callback, un9 un9Var, Context context, int i, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, context, i, 0, false, vwcVar, z6cVar);
        this.T = b;
        this.U = callback;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        nm6 nm6Var;
        sm6 sm6Var;
        switch (this.T) {
            case 2:
                super.t(vo9Var, i);
                yk8 yk8Var = (yk8) this.U;
                if (yk8Var.H) {
                    View view = vo9Var.a;
                    if ((view instanceof nm6) && (sm6Var = (nm6Var = (nm6) view).O) != null && sm6Var.a == yk8Var.y) {
                        nm6Var.a();
                        yk8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(vo9Var, i);
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        z6c z6cVar2;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    tr5 tr5Var = new tr5(fcVar.getParentActivity(), d7c.F6, 21, 0, false, fc.J0(fcVar));
                    tr5Var.setHeight(25);
                    return new vo9(tr5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                pj1 pj1Var = (pj1) obj;
                if (i == 42) {
                    tr5 tr5Var2 = new tr5(pj1Var.getParentActivity(), d7c.F6, 21, 0, false, pj1.K0(pj1Var));
                    tr5Var2.setHeight(25);
                    return new vo9(tr5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                yt9 yt9Var = (yt9) obj;
                if (i == 0) {
                    return new vo9(new tr5(yt9Var.getContext(), d7c.F6, 13, 12, 4, false, false, yt9Var.K0));
                }
                if (i == 42) {
                    return new vo9(new tr5(yt9Var.getContext(), d7c.F6, 13, 12, 4, false, true, yt9Var.K0));
                }
                return super.x(viewGroup, i);
            case 4:
                eib eibVar = (eib) obj;
                if (i == 42) {
                    Activity parentActivity = eibVar.getParentActivity();
                    int i2 = d7c.F6;
                    z6cVar = ((e) eibVar).resourceProvider;
                    tr5 tr5Var3 = new tr5(parentActivity, i2, 21, 0, false, z6cVar);
                    tr5Var3.setHeight(25);
                    return new vo9(tr5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                x0c x0cVar = (x0c) obj;
                if (i == 42) {
                    Activity parentActivity2 = x0cVar.getParentActivity();
                    int i3 = d7c.F6;
                    z6cVar2 = ((e) x0cVar).resourceProvider;
                    tr5 tr5Var4 = new tr5(parentActivity2, i3, 21, 0, false, z6cVar2);
                    tr5Var4.setHeight(25);
                    return new vo9(tr5Var4);
                }
                return super.x(viewGroup, i);
            case 6:
                vtc vtcVar = (vtc) obj;
                if (i == 0) {
                    return new vo9(new tr5(vtcVar.getContext(), d7c.F6, 13, 12, 4, false, false, vtcVar.K0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        nm6 nm6Var;
        sm6 sm6Var;
        switch (this.T) {
            case 2:
                super.y(vo9Var);
                yk8 yk8Var = (yk8) this.U;
                if (yk8Var.H) {
                    View view = vo9Var.a;
                    if ((view instanceof nm6) && (sm6Var = (nm6Var = (nm6) view).O) != null && sm6Var.a == yk8Var.y) {
                        nm6Var.a();
                        yk8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(vo9Var);
                return;
        }
    }

    public zb(ed5 ed5Var, un9 un9Var, Activity activity, int i, int i2, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, activity, i, i2, true, vwcVar, z6cVar);
        this.T = b;
        this.U = ed5Var;
    }
}
