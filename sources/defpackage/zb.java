package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends jmc {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, bi9 bi9Var, Context context, int i, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, context, i, 0, false, vpcVar, k0cVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        pg6 pg6Var;
        ug6 ug6Var;
        switch (this.Q) {
            case 2:
                super.t(cj9Var, i);
                kf8 kf8Var = (kf8) this.R;
                if (kf8Var.E) {
                    View view = cj9Var.a;
                    if ((view instanceof pg6) && (ug6Var = (pg6Var = (pg6) view).L) != null && ug6Var.a == kf8Var.y) {
                        pg6Var.a();
                        kf8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(cj9Var, i);
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        k0c k0cVar2;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    jm5 jm5Var = new jm5(fcVar.getParentActivity(), p0c.F6, 21, 0, false, fc.C0(fcVar));
                    jm5Var.setHeight(25);
                    return new cj9(jm5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                wh1 wh1Var = (wh1) obj;
                if (i == 42) {
                    jm5 jm5Var2 = new jm5(wh1Var.getParentActivity(), p0c.F6, 21, 0, false, wh1.D0(wh1Var));
                    jm5Var2.setHeight(25);
                    return new cj9(jm5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                go9 go9Var = (go9) obj;
                if (i == 0) {
                    return new cj9(new jm5(go9Var.getContext(), p0c.F6, 13, 12, 4, false, false, go9Var.H0));
                }
                if (i == 42) {
                    return new cj9(new jm5(go9Var.getContext(), p0c.F6, 13, 12, 4, false, true, go9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                fbb fbbVar = (fbb) obj;
                if (i == 42) {
                    Activity parentActivity = fbbVar.getParentActivity();
                    int i2 = p0c.F6;
                    k0cVar = ((e) fbbVar).resourceProvider;
                    jm5 jm5Var3 = new jm5(parentActivity, i2, 21, 0, false, k0cVar);
                    jm5Var3.setHeight(25);
                    return new cj9(jm5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                hub hubVar = (hub) obj;
                if (i == 42) {
                    Activity parentActivity2 = hubVar.getParentActivity();
                    int i3 = p0c.F6;
                    k0cVar2 = ((e) hubVar).resourceProvider;
                    jm5 jm5Var4 = new jm5(parentActivity2, i3, 21, 0, false, k0cVar2);
                    jm5Var4.setHeight(25);
                    return new cj9(jm5Var4);
                }
                return super.x(viewGroup, i);
            case 6:
                wmc wmcVar = (wmc) obj;
                if (i == 0) {
                    return new cj9(new jm5(wmcVar.getContext(), p0c.F6, 13, 12, 4, false, false, wmcVar.H0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        pg6 pg6Var;
        ug6 ug6Var;
        switch (this.Q) {
            case 2:
                super.y(cj9Var);
                kf8 kf8Var = (kf8) this.R;
                if (kf8Var.E) {
                    View view = cj9Var.a;
                    if ((view instanceof pg6) && (ug6Var = (pg6Var = (pg6) view).L) != null && ug6Var.a == kf8Var.y) {
                        pg6Var.a();
                        kf8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(cj9Var);
                return;
        }
    }

    public zb(s75 s75Var, bi9 bi9Var, Activity activity, int i, int i2, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, activity, i, i2, true, vpcVar, k0cVar);
        this.Q = b;
        this.R = s75Var;
    }
}
