package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class yb extends hhc {
    public final byte Q;
    public final Object R;

    public yb(KeyEvent.Callback callback, ce9 ce9Var, Context context, int i, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, context, i, 0, false, fkcVar, nvbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        yd6 yd6Var;
        de6 de6Var;
        switch (this.Q) {
            case 2:
                super.t(ef9Var, i);
                rb8 rb8Var = (rb8) this.R;
                if (rb8Var.E) {
                    View view = ef9Var.a;
                    if ((view instanceof yd6) && (de6Var = (yd6Var = (yd6) view).L) != null && de6Var.a == rb8Var.y) {
                        yd6Var.a();
                        rb8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(ef9Var, i);
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                ec ecVar = (ec) obj;
                if (i == 42) {
                    Activity parentActivity = ecVar.getParentActivity();
                    int i2 = svb.L6;
                    nvbVar = ((e) ecVar).resourceProvider;
                    vj5 vj5Var = new vj5(parentActivity, i2, 21, 0, false, nvbVar);
                    vj5Var.setHeight(25);
                    return new ef9(vj5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                uh1 uh1Var = (uh1) obj;
                if (i == 42) {
                    vj5 vj5Var2 = new vj5(uh1Var.getParentActivity(), svb.L6, 21, 0, false, uh1.C0(uh1Var));
                    vj5Var2.setHeight(25);
                    return new ef9(vj5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                ok9 ok9Var = (ok9) obj;
                if (i == 0) {
                    return new ef9(new vj5(ok9Var.getContext(), svb.L6, 13, 12, 4, false, false, ok9Var.H0));
                }
                if (i == 42) {
                    return new ef9(new vj5(ok9Var.getContext(), svb.L6, 13, 12, 4, false, true, ok9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                c7b c7bVar = (c7b) obj;
                if (i == 42) {
                    Activity parentActivity2 = c7bVar.getParentActivity();
                    int i3 = svb.L6;
                    nvbVar2 = ((e) c7bVar).resourceProvider;
                    vj5 vj5Var3 = new vj5(parentActivity2, i3, 21, 0, false, nvbVar2);
                    vj5Var3.setHeight(25);
                    return new ef9(vj5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                kpb kpbVar = (kpb) obj;
                if (i == 42) {
                    Activity parentActivity3 = kpbVar.getParentActivity();
                    int i4 = svb.L6;
                    nvbVar3 = ((e) kpbVar).resourceProvider;
                    vj5 vj5Var4 = new vj5(parentActivity3, i4, 21, 0, false, nvbVar3);
                    vj5Var4.setHeight(25);
                    return new ef9(vj5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        yd6 yd6Var;
        de6 de6Var;
        switch (this.Q) {
            case 2:
                super.y(ef9Var);
                rb8 rb8Var = (rb8) this.R;
                if (rb8Var.E) {
                    View view = ef9Var.a;
                    if ((view instanceof yd6) && (de6Var = (yd6Var = (yd6) view).L) != null && de6Var.a == rb8Var.y) {
                        yd6Var.a();
                        rb8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(ef9Var);
                return;
        }
    }

    public yb(l55 l55Var, ce9 ce9Var, Activity activity, int i, int i2, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, activity, i, i2, true, fkcVar, nvbVar);
        this.Q = b;
        this.R = l55Var;
    }
}
