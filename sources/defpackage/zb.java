package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends bic {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, hf9 hf9Var, Context context, int i, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, context, i, 0, false, zkcVar, iwbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        df6 df6Var;
        if6 if6Var;
        switch (this.Q) {
            case 2:
                super.t(ig9Var, i);
                wc8 wc8Var = (wc8) this.R;
                if (wc8Var.E) {
                    View view = ig9Var.a;
                    if ((view instanceof df6) && (if6Var = (df6Var = (df6) view).L) != null && if6Var.a == wc8Var.y) {
                        df6Var.a();
                        wc8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(ig9Var, i);
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = nwb.L6;
                    iwbVar = ((e) fcVar).resourceProvider;
                    zk5 zk5Var = new zk5(parentActivity, i2, 21, 0, false, iwbVar);
                    zk5Var.setHeight(25);
                    return new ig9(zk5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                yh1 yh1Var = (yh1) obj;
                if (i == 42) {
                    zk5 zk5Var2 = new zk5(yh1Var.getParentActivity(), nwb.L6, 21, 0, false, yh1.C0(yh1Var));
                    zk5Var2.setHeight(25);
                    return new ig9(zk5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                il9 il9Var = (il9) obj;
                if (i == 0) {
                    return new ig9(new zk5(il9Var.getContext(), nwb.L6, 13, 12, 4, false, false, il9Var.H0));
                }
                if (i == 42) {
                    return new ig9(new zk5(il9Var.getContext(), nwb.L6, 13, 12, 4, false, true, il9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                y7b y7bVar = (y7b) obj;
                if (i == 42) {
                    Activity parentActivity2 = y7bVar.getParentActivity();
                    int i3 = nwb.L6;
                    iwbVar2 = ((e) y7bVar).resourceProvider;
                    zk5 zk5Var3 = new zk5(parentActivity2, i3, 21, 0, false, iwbVar2);
                    zk5Var3.setHeight(25);
                    return new ig9(zk5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                gqb gqbVar = (gqb) obj;
                if (i == 42) {
                    Activity parentActivity3 = gqbVar.getParentActivity();
                    int i4 = nwb.L6;
                    iwbVar3 = ((e) gqbVar).resourceProvider;
                    zk5 zk5Var4 = new zk5(parentActivity3, i4, 21, 0, false, iwbVar3);
                    zk5Var4.setHeight(25);
                    return new ig9(zk5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        df6 df6Var;
        if6 if6Var;
        switch (this.Q) {
            case 2:
                super.y(ig9Var);
                wc8 wc8Var = (wc8) this.R;
                if (wc8Var.E) {
                    View view = ig9Var.a;
                    if ((view instanceof df6) && (if6Var = (df6Var = (df6) view).L) != null && if6Var.a == wc8Var.y) {
                        df6Var.a();
                        wc8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(ig9Var);
                return;
        }
    }

    public zb(p65 p65Var, hf9 hf9Var, Activity activity, int i, int i2, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, activity, i, i2, true, zkcVar, iwbVar);
        this.Q = b;
        this.R = p65Var;
    }
}
