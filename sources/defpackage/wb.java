package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class wb extends kfc {
    public final byte Q;
    public final Object R;

    public wb(KeyEvent.Callback callback, lc9 lc9Var, Context context, int i, iic iicVar, rtb rtbVar, byte b) {
        super(lc9Var, context, i, 0, false, iicVar, rtbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        hd6 hd6Var;
        md6 md6Var;
        switch (this.Q) {
            case 2:
                super.t(od9Var, i);
                aa8 aa8Var = (aa8) this.R;
                if (aa8Var.E) {
                    View view = od9Var.a;
                    if ((view instanceof hd6) && (md6Var = (hd6Var = (hd6) view).L) != null && md6Var.a == aa8Var.y) {
                        hd6Var.a();
                        aa8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(od9Var, i);
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        rtb rtbVar2;
        rtb rtbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i == 42) {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = wtb.L6;
                    rtbVar = ((e) ccVar).resourceProvider;
                    fj5 fj5Var = new fj5(parentActivity, i2, 21, 0, false, rtbVar);
                    fj5Var.setHeight(25);
                    return new od9(fj5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                oh1 oh1Var = (oh1) obj;
                if (i == 42) {
                    fj5 fj5Var2 = new fj5(oh1Var.getParentActivity(), wtb.L6, 21, 0, false, oh1.C0(oh1Var));
                    fj5Var2.setHeight(25);
                    return new od9(fj5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                wi9 wi9Var = (wi9) obj;
                if (i == 0) {
                    return new od9(new fj5(wi9Var.getContext(), wtb.L6, 13, 12, 4, false, false, wi9Var.H0));
                }
                if (i == 42) {
                    return new od9(new fj5(wi9Var.getContext(), wtb.L6, 13, 12, 4, false, true, wi9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                e5b e5bVar = (e5b) obj;
                if (i == 42) {
                    Activity parentActivity2 = e5bVar.getParentActivity();
                    int i3 = wtb.L6;
                    rtbVar2 = ((e) e5bVar).resourceProvider;
                    fj5 fj5Var3 = new fj5(parentActivity2, i3, 21, 0, false, rtbVar2);
                    fj5Var3.setHeight(25);
                    return new od9(fj5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                onb onbVar = (onb) obj;
                if (i == 42) {
                    Activity parentActivity3 = onbVar.getParentActivity();
                    int i4 = wtb.L6;
                    rtbVar3 = ((e) onbVar).resourceProvider;
                    fj5 fj5Var4 = new fj5(parentActivity3, i4, 21, 0, false, rtbVar3);
                    fj5Var4.setHeight(25);
                    return new od9(fj5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(od9 od9Var) {
        hd6 hd6Var;
        md6 md6Var;
        switch (this.Q) {
            case 2:
                super.y(od9Var);
                aa8 aa8Var = (aa8) this.R;
                if (aa8Var.E) {
                    View view = od9Var.a;
                    if ((view instanceof hd6) && (md6Var = (hd6Var = (hd6) view).L) != null && md6Var.a == aa8Var.y) {
                        hd6Var.a();
                        aa8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(od9Var);
                return;
        }
    }

    public wb(v45 v45Var, lc9 lc9Var, Activity activity, int i, int i2, iic iicVar, rtb rtbVar, byte b) {
        super(lc9Var, activity, i, i2, true, iicVar, rtbVar);
        this.Q = b;
        this.R = v45Var;
    }
}
