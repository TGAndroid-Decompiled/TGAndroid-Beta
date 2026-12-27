package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends wde {
    public final byte T;
    public final Object U;

    public zb(KeyEvent.Callback callback, oo9 oo9Var, Context context, int i, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, context, i, 0, false, jheVar, krdVar);
        this.T = b;
        this.U = callback;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        jm6 jm6Var;
        om6 om6Var;
        switch (this.T) {
            case 2:
                super.t(pp9Var, i);
                tl8 tl8Var = (tl8) this.U;
                if (tl8Var.H) {
                    View view = pp9Var.a;
                    if ((view instanceof jm6) && (om6Var = (jm6Var = (jm6) view).O) != null && om6Var.a == tl8Var.y) {
                        jm6Var.a();
                        tl8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(pp9Var, i);
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        krd krdVar2;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    or5 or5Var = new or5(fcVar.getParentActivity(), ord.F6, 21, 0, false, fc.J0(fcVar));
                    or5Var.setHeight(25);
                    return new pp9(or5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                lj1 lj1Var = (lj1) obj;
                if (i == 42) {
                    or5 or5Var2 = new or5(lj1Var.getParentActivity(), ord.F6, 21, 0, false, lj1.K0(lj1Var));
                    or5Var2.setHeight(25);
                    return new pp9(or5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                tu9 tu9Var = (tu9) obj;
                if (i == 0) {
                    return new pp9(new or5(tu9Var.getContext(), ord.F6, 13, 12, 4, false, false, tu9Var.K0));
                }
                if (i == 42) {
                    return new pp9(new or5(tu9Var.getContext(), ord.F6, 13, 12, 4, false, true, tu9Var.K0));
                }
                return super.x(viewGroup, i);
            case 4:
                wib wibVar = (wib) obj;
                if (i == 42) {
                    Activity parentActivity = wibVar.getParentActivity();
                    int i2 = ord.F6;
                    krdVar = ((e) wibVar).resourceProvider;
                    or5 or5Var3 = new or5(parentActivity, i2, 21, 0, false, krdVar);
                    or5Var3.setHeight(25);
                    return new pp9(or5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                ild ildVar = (ild) obj;
                if (i == 42) {
                    Activity parentActivity2 = ildVar.getParentActivity();
                    int i3 = ord.F6;
                    krdVar2 = ((e) ildVar).resourceProvider;
                    or5 or5Var4 = new or5(parentActivity2, i3, 21, 0, false, krdVar2);
                    or5Var4.setHeight(25);
                    return new pp9(or5Var4);
                }
                return super.x(viewGroup, i);
            case 6:
                iee ieeVar = (iee) obj;
                if (i == 0) {
                    return new pp9(new or5(ieeVar.getContext(), ord.F6, 13, 12, 4, false, false, ieeVar.K0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        jm6 jm6Var;
        om6 om6Var;
        switch (this.T) {
            case 2:
                super.y(pp9Var);
                tl8 tl8Var = (tl8) this.U;
                if (tl8Var.H) {
                    View view = pp9Var.a;
                    if ((view instanceof jm6) && (om6Var = (jm6Var = (jm6) view).O) != null && om6Var.a == tl8Var.y) {
                        jm6Var.a();
                        tl8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(pp9Var);
                return;
        }
    }

    public zb(bd5 bd5Var, oo9 oo9Var, Activity activity, int i, int i2, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, activity, i, i2, true, jheVar, krdVar);
        this.T = b;
        this.U = bd5Var;
    }
}
