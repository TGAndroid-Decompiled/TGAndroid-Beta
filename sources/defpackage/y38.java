package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class y38 implements View.OnClickListener {
    public final byte a;
    public final h58 b;

    public y38(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.T0 = (byte) 2;
                h58Var.F1();
                return;
            case 1:
                h58Var.V0();
                return;
            case 2:
                h58Var.T0 = (byte) 3;
                h58Var.F1();
                return;
            case 3:
                h58Var.T0 = (byte) 1;
                h58Var.F1();
                return;
            case 4:
                h58Var.T0 = (byte) 4;
                h58Var.F1();
                return;
            case 5:
                if (h58Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    h58Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                za1 za1Var = new za1(0);
                za1Var.O = new th4(h58Var, (byte) 25);
                h58Var.presentFragment(za1Var);
                return;
            case 6:
                h58Var.f = true;
                h58Var.M.callOnClick();
                h58Var.f = false;
                return;
            case 7:
                h58Var.T0 = (byte) 0;
                h58Var.F1();
                return;
            case 8:
                h58Var.T0 = (byte) 4;
                h58Var.F1();
                return;
            case 9:
                h58Var.V0();
                return;
            case 10:
                h58Var.s1();
                return;
            case 11:
                h58Var.r1();
                return;
            case 12:
                h58Var.E1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h58Var.getParentActivity());
                String M0 = ue6.M0(2131743877, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131743878, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new a48(h58Var, (byte) 5));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                h58Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    xtb.X(textView, zsb.q7, null);
                    return;
                }
                return;
            case 14:
                h58Var.E1();
                return;
            case 15:
                h58Var.u1();
                return;
            default:
                h58Var.f = true;
                h58Var.M.callOnClick();
                h58Var.f = false;
                return;
        }
    }
}
