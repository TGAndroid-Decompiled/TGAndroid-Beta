package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class wb extends lfc {
    public final byte Q;
    public final Object R;

    public wb(KeyEvent.Callback callback, mc9 mc9Var, Context context, int i, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, context, i, 0, false, jicVar, stbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        id6 id6Var;
        nd6 nd6Var;
        switch (this.Q) {
            case 2:
                super.t(pd9Var, i);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof id6) && (nd6Var = (id6Var = (id6) view).L) != null && nd6Var.a == ba8Var.y) {
                        id6Var.a();
                        ba8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(pd9Var, i);
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i == 42) {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = xtb.L6;
                    stbVar = ((e) ccVar).resourceProvider;
                    gj5 gj5Var = new gj5(parentActivity, i2, 21, 0, false, stbVar);
                    gj5Var.setHeight(25);
                    return new pd9(gj5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                oh1 oh1Var = (oh1) obj;
                if (i == 42) {
                    gj5 gj5Var2 = new gj5(oh1Var.getParentActivity(), xtb.L6, 21, 0, false, oh1.C0(oh1Var));
                    gj5Var2.setHeight(25);
                    return new pd9(gj5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                xi9 xi9Var = (xi9) obj;
                if (i == 0) {
                    return new pd9(new gj5(xi9Var.getContext(), xtb.L6, 13, 12, 4, false, false, xi9Var.H0));
                }
                if (i == 42) {
                    return new pd9(new gj5(xi9Var.getContext(), xtb.L6, 13, 12, 4, false, true, xi9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                f5b f5bVar = (f5b) obj;
                if (i == 42) {
                    Activity parentActivity2 = f5bVar.getParentActivity();
                    int i3 = xtb.L6;
                    stbVar2 = ((e) f5bVar).resourceProvider;
                    gj5 gj5Var3 = new gj5(parentActivity2, i3, 21, 0, false, stbVar2);
                    gj5Var3.setHeight(25);
                    return new pd9(gj5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                pnb pnbVar = (pnb) obj;
                if (i == 42) {
                    Activity parentActivity3 = pnbVar.getParentActivity();
                    int i4 = xtb.L6;
                    stbVar3 = ((e) pnbVar).resourceProvider;
                    gj5 gj5Var4 = new gj5(parentActivity3, i4, 21, 0, false, stbVar3);
                    gj5Var4.setHeight(25);
                    return new pd9(gj5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        id6 id6Var;
        nd6 nd6Var;
        switch (this.Q) {
            case 2:
                super.y(pd9Var);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof id6) && (nd6Var = (id6Var = (id6) view).L) != null && nd6Var.a == ba8Var.y) {
                        id6Var.a();
                        ba8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(pd9Var);
                return;
        }
    }

    public wb(w45 w45Var, mc9 mc9Var, Activity activity, int i, int i2, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, activity, i, i2, true, jicVar, stbVar);
        this.Q = b;
        this.R = w45Var;
    }
}
