package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends tjc {
    public final byte Q;
    public final Object R;

    public zb(KeyEvent.Callback callback, eg9 eg9Var, Context context, int i, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, context, i, 0, false, smcVar, aybVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        bg6 bg6Var;
        gg6 gg6Var;
        switch (this.Q) {
            case 2:
                super.t(fh9Var, i);
                td8 td8Var = (td8) this.R;
                if (td8Var.E) {
                    View view = fh9Var.a;
                    if ((view instanceof bg6) && (gg6Var = (bg6Var = (bg6) view).L) != null && gg6Var.a == td8Var.y) {
                        bg6Var.a();
                        td8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(fh9Var, i);
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = eyb.F6;
                    aybVar = ((e) fcVar).resourceProvider;
                    wl5 wl5Var = new wl5(parentActivity, i2, 21, 0, false, aybVar);
                    wl5Var.setHeight(25);
                    return new fh9(wl5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i == 42) {
                    wl5 wl5Var2 = new wl5(zh1Var.getParentActivity(), eyb.F6, 21, 0, false, zh1.D0(zh1Var));
                    wl5Var2.setHeight(25);
                    return new fh9(wl5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                hm9 hm9Var = (hm9) obj;
                if (i == 0) {
                    return new fh9(new wl5(hm9Var.getContext(), eyb.F6, 13, 12, 4, false, false, hm9Var.H0));
                }
                if (i == 42) {
                    return new fh9(new wl5(hm9Var.getContext(), eyb.F6, 13, 12, 4, false, true, hm9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                k9b k9bVar = (k9b) obj;
                if (i == 42) {
                    Activity parentActivity2 = k9bVar.getParentActivity();
                    int i3 = eyb.F6;
                    aybVar2 = ((e) k9bVar).resourceProvider;
                    wl5 wl5Var3 = new wl5(parentActivity2, i3, 21, 0, false, aybVar2);
                    wl5Var3.setHeight(25);
                    return new fh9(wl5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                yrb yrbVar = (yrb) obj;
                if (i == 42) {
                    Activity parentActivity3 = yrbVar.getParentActivity();
                    int i4 = eyb.F6;
                    aybVar3 = ((e) yrbVar).resourceProvider;
                    wl5 wl5Var4 = new wl5(parentActivity3, i4, 21, 0, false, aybVar3);
                    wl5Var4.setHeight(25);
                    return new fh9(wl5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(fh9 fh9Var) {
        bg6 bg6Var;
        gg6 gg6Var;
        switch (this.Q) {
            case 2:
                super.y(fh9Var);
                td8 td8Var = (td8) this.R;
                if (td8Var.E) {
                    View view = fh9Var.a;
                    if ((view instanceof bg6) && (gg6Var = (bg6Var = (bg6) view).L) != null && gg6Var.a == td8Var.y) {
                        bg6Var.a();
                        td8Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(fh9Var);
                return;
        }
    }

    public zb(i75 i75Var, eg9 eg9Var, Activity activity, int i, int i2, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, activity, i, i2, true, smcVar, aybVar);
        this.Q = b;
        this.R = i75Var;
    }
}
