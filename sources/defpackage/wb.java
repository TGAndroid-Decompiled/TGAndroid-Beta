package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class wb extends ahc {
    public final byte Q;
    public final Object R;

    public wb(KeyEvent.Callback callback, td9 td9Var, Context context, int i, yjc yjcVar, hvb hvbVar, byte b) {
        super(td9Var, context, i, 0, false, yjcVar, hvbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        td6 td6Var;
        yd6 yd6Var;
        switch (this.Q) {
            case 2:
                super.t(ue9Var, i);
                kb8 kb8Var = (kb8) this.R;
                if (kb8Var.E) {
                    View view = ue9Var.a;
                    if ((view instanceof td6) && (yd6Var = (td6Var = (td6) view).L) != null && yd6Var.a == kb8Var.y) {
                        td6Var.a();
                        kb8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(ue9Var, i);
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i == 42) {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = lvb.L6;
                    hvbVar = ((e) ccVar).resourceProvider;
                    pj5 pj5Var = new pj5(parentActivity, i2, 21, 0, false, hvbVar);
                    pj5Var.setHeight(25);
                    return new ue9(pj5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                oh1 oh1Var = (oh1) obj;
                if (i == 42) {
                    pj5 pj5Var2 = new pj5(oh1Var.getParentActivity(), lvb.L6, 21, 0, false, oh1.C0(oh1Var));
                    pj5Var2.setHeight(25);
                    return new ue9(pj5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                dk9 dk9Var = (dk9) obj;
                if (i == 0) {
                    return new ue9(new pj5(dk9Var.getContext(), lvb.L6, 13, 12, 4, false, false, dk9Var.H0));
                }
                if (i == 42) {
                    return new ue9(new pj5(dk9Var.getContext(), lvb.L6, 13, 12, 4, false, true, dk9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                t6b t6bVar = (t6b) obj;
                if (i == 42) {
                    Activity parentActivity2 = t6bVar.getParentActivity();
                    int i3 = lvb.L6;
                    hvbVar2 = ((e) t6bVar).resourceProvider;
                    pj5 pj5Var3 = new pj5(parentActivity2, i3, 21, 0, false, hvbVar2);
                    pj5Var3.setHeight(25);
                    return new ue9(pj5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                cpb cpbVar = (cpb) obj;
                if (i == 42) {
                    Activity parentActivity3 = cpbVar.getParentActivity();
                    int i4 = lvb.L6;
                    hvbVar3 = ((e) cpbVar).resourceProvider;
                    pj5 pj5Var4 = new pj5(parentActivity3, i4, 21, 0, false, hvbVar3);
                    pj5Var4.setHeight(25);
                    return new ue9(pj5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        td6 td6Var;
        yd6 yd6Var;
        switch (this.Q) {
            case 2:
                super.y(ue9Var);
                kb8 kb8Var = (kb8) this.R;
                if (kb8Var.E) {
                    View view = ue9Var.a;
                    if ((view instanceof td6) && (yd6Var = (td6Var = (td6) view).L) != null && yd6Var.a == kb8Var.y) {
                        td6Var.a();
                        kb8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(ue9Var);
                return;
        }
    }

    public wb(f55 f55Var, td9 td9Var, Activity activity, int i, int i2, yjc yjcVar, hvb hvbVar, byte b) {
        super(td9Var, activity, i, i2, true, yjcVar, hvbVar);
        this.Q = b;
        this.R = f55Var;
    }
}
