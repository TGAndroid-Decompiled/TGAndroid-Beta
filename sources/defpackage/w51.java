package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class w51 extends v22 {
    public final byte Q4;
    public final Object R4;

    public w51(Context context, e eVar, wie wieVar, ep1 ep1Var) {
        super(context, eVar, false, false, true, wieVar);
        this.Q4 = (byte) 2;
        this.R4 = ep1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                x51 x51Var = (x51) obj;
                w51 w51Var = x51Var.P;
                if (w51Var != null && w51Var.isShowing()) {
                    nm.a3(x51Var.getParentActivity(), x51.l0(x51Var));
                }
                super.d();
                return;
            case 1:
                yv1 yv1Var = (yv1) obj;
                w51 w51Var2 = yv1Var.c2;
                if (w51Var2 != null && (w51Var2.isShowing() || this.G1)) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    i = ((e) yv1Var).classGuid;
                    nm.a3(parentActivity, i);
                }
                super.d();
                yv1Var.ta(false, true);
                pu1 pu1Var = yv1Var.q1;
                if (pu1Var != null) {
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(pu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                ep1 ep1Var = (ep1) obj;
                if (ep1Var != null) {
                    ep1Var.run();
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
        rs1 rs1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                x51 x51Var = (x51) obj;
                w51 w51Var = x51Var.P;
                if (w51Var != null) {
                    w51Var.u(false, false);
                }
                w51 w51Var2 = x51Var.P;
                if (w51Var2 != null && w51Var2.isShowing()) {
                    nm.a3(x51Var.getParentActivity(), x51.m0(x51Var));
                    return;
                }
                return;
            case 1:
                yv1 yv1Var = (yv1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    yv1Var.W3 = false;
                    rs1 rs1Var2 = yv1Var.e0;
                    if (rs1Var2 != null) {
                        if (!z) {
                            rs1Var2.W();
                        }
                        if (yv1Var.e0.getEditField() != null) {
                            yv1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    w51 w51Var3 = yv1Var.c2;
                    if (w51Var3 != null) {
                        w51Var3.u(false, false);
                    }
                    if (Y && (rs1Var = yv1Var.e0) != null && rs1Var.getEditField() != null) {
                        yv1Var.e0.getEditField().requestFocus();
                    }
                    w51 w51Var4 = yv1Var.c2;
                    if (w51Var4 != null && w51Var4.isShowing()) {
                        Activity parentActivity = yv1Var.getParentActivity();
                        i = ((e) yv1Var).classGuid;
                        nm.a3(parentActivity, i);
                    }
                    yv1Var.ta(false, false);
                    pu1 pu1Var = yv1Var.q1;
                    if (pu1Var != null) {
                        WeakHashMap weakHashMap = fef.a;
                        vdf.c(pu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                bf8 bf8Var = (bf8) obj;
                w51 w51Var5 = bf8Var.m2;
                if (w51Var5 != null) {
                    w51Var5.u(false, false);
                }
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null && vd8Var.getEditField() != null) {
                    bf8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public w51(e eVar, Activity activity, e eVar2, wie wieVar, byte b) {
        super(activity, eVar2, false, false, true, wieVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public w51(bf8 bf8Var, Context context, x73 x73Var) {
        super(context, null, false, false, true, x73Var);
        this.Q4 = (byte) 3;
        this.R4 = bf8Var;
    }
}
