package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class z61 extends t42 {
    public final byte Q4;
    public final Object R4;

    public z61(Context context, e eVar, krd krdVar, tq1 tq1Var) {
        super(context, eVar, false, false, true, krdVar);
        this.Q4 = (byte) 2;
        this.R4 = tq1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                a71 a71Var = (a71) obj;
                z61 z61Var = a71Var.P;
                if (z61Var != null && z61Var.isShowing()) {
                    an.a3(a71Var.getParentActivity(), a71.l0(a71Var));
                }
                super.d();
                return;
            case 1:
                rx1 rx1Var = (rx1) obj;
                z61 z61Var2 = rx1Var.c2;
                if (z61Var2 != null && (z61Var2.isShowing() || this.G1)) {
                    Activity parentActivity = rx1Var.getParentActivity();
                    i = ((e) rx1Var).classGuid;
                    an.a3(parentActivity, i);
                }
                super.d();
                rx1Var.ta(false, true);
                ew1 ew1Var = rx1Var.q1;
                if (ew1Var != null) {
                    WeakHashMap weakHashMap = sne.a;
                    ine.c(ew1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                tq1 tq1Var = (tq1) obj;
                if (tq1Var != null) {
                    tq1Var.run();
                    return;
                }
                return;
            default:
                super.d();
                return;
        }
    }

    @Override
    public final void p() {
        int i;
        eu1 eu1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                a71 a71Var = (a71) obj;
                z61 z61Var = a71Var.P;
                if (z61Var != null) {
                    z61Var.u(false, false);
                }
                z61 z61Var2 = a71Var.P;
                if (z61Var2 != null && z61Var2.isShowing()) {
                    an.a3(a71Var.getParentActivity(), a71.m0(a71Var));
                    return;
                }
                return;
            case 1:
                rx1 rx1Var = (rx1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    rx1Var.W3 = false;
                    eu1 eu1Var2 = rx1Var.e0;
                    if (eu1Var2 != null) {
                        if (!z) {
                            eu1Var2.W();
                        }
                        if (rx1Var.e0.getEditField() != null) {
                            rx1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    z61 z61Var3 = rx1Var.c2;
                    if (z61Var3 != null) {
                        z61Var3.u(false, false);
                    }
                    if (Y && (eu1Var = rx1Var.e0) != null && eu1Var.getEditField() != null) {
                        rx1Var.e0.getEditField().requestFocus();
                    }
                    z61 z61Var4 = rx1Var.c2;
                    if (z61Var4 != null && z61Var4.isShowing()) {
                        Activity parentActivity = rx1Var.getParentActivity();
                        i = ((e) rx1Var).classGuid;
                        an.a3(parentActivity, i);
                    }
                    rx1Var.ta(false, false);
                    ew1 ew1Var = rx1Var.q1;
                    if (ew1Var != null) {
                        WeakHashMap weakHashMap = sne.a;
                        ine.c(ew1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                fn8 fn8Var = (fn8) obj;
                z61 z61Var5 = fn8Var.m2;
                if (z61Var5 != null) {
                    z61Var5.u(false, false);
                }
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null && yl8Var.getEditField() != null) {
                    fn8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public z61(e eVar, Activity activity, e eVar2, krd krdVar, byte b) {
        super(activity, eVar2, false, false, true, krdVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public z61(fn8 fn8Var, Context context, ua3 ua3Var) {
        super(context, null, false, false, true, ua3Var);
        this.Q4 = (byte) 3;
        this.R4 = fn8Var;
    }
}
