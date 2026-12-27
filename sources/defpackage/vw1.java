package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vw1 extends bxa {
    public final vh7 T2;
    public final bx1 U2;

    public vw1(bx1 bx1Var, Activity activity, rx1 rx1Var, ArrayList arrayList, boolean z, boolean z2, krd krdVar, boolean z3, vh7 vh7Var) {
        super(activity, rx1Var, arrayList, null, null, z, null, null, false, false, z2, null, krdVar);
        this.U2 = bx1Var;
        this.T2 = vh7Var;
        this.U1 = z3;
    }

    @Override
    public final void C() {
        int i;
        rx1 rx1Var = this.U2.a;
        Activity parentActivity = rx1Var.getParentActivity();
        i = ((e) rx1Var).classGuid;
        an.a3(parentActivity, i);
        super.C();
        if (rx1Var.e0.getVisibility() == 0) {
            rx1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        rx1 rx1Var = this.U2.a;
        int i3 = rx1.Yd;
        rx1Var.o6();
        if (rx1Var.R3 != null && z) {
            if (fv6Var.m() == 1) {
                if (((TLRPC.Dialog) fv6Var.n(0)).id == rx1Var.getUserConfig().e()) {
                    i2 = i;
                    if (x51.b0(rx1Var).h0(i2, ((TLRPC.Dialog) fv6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                rx1Var.R3.k(((TLRPC.Dialog) fv6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            rx1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
        }
    }

    @Override
    public final void I0(View view) {
        fvb fvbVar;
        rx1 rx1Var = this.U2.a;
        qh7 qh7Var = null;
        if (view instanceof exa) {
            fvbVar = hvb.b((exa) view);
        } else {
            fvbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        vh7 vh7Var = this.T2;
        if (vh7Var.g1() != 0) {
            qh7Var = (qh7) rx1Var.U6.f(vh7Var.g1());
        }
        if (qh7Var != null) {
            arrayList.addAll(qh7Var.d);
        } else {
            arrayList.add(vh7Var);
        }
        lvb D = lvb.D(rx1Var.getParentActivity(), this.a);
        D.V = new qw1(this, D, view, (byte) 0);
        D.U(fvbVar, urb.x(arrayList));
    }
}
