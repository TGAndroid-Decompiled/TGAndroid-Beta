package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class y28 implements View.OnClickListener {
    public final byte a;
    public final g48 b;

    public y28(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                g48Var.T0 = (byte) 2;
                g48Var.F1();
                return;
            case 1:
                g48Var.V0();
                return;
            case 2:
                g48Var.T0 = (byte) 3;
                g48Var.F1();
                return;
            case 3:
                g48Var.T0 = (byte) 1;
                g48Var.F1();
                return;
            case 4:
                g48Var.T0 = (byte) 4;
                g48Var.F1();
                return;
            case 5:
                if (g48Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    g48Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                na1 na1Var = new na1(0);
                na1Var.O = new bj4(g48Var, (byte) 23);
                g48Var.presentFragment(na1Var);
                return;
            case 6:
                g48Var.f = true;
                g48Var.M.callOnClick();
                g48Var.f = false;
                return;
            case 7:
                g48Var.T0 = (byte) 0;
                g48Var.F1();
                return;
            case 8:
                g48Var.T0 = (byte) 4;
                g48Var.F1();
                return;
            case 9:
                g48Var.V0();
                return;
            case 10:
                g48Var.s1();
                return;
            case 11:
                g48Var.r1();
                return;
            case 12:
                g48Var.E1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
                String M0 = xd6.M0(2131743877, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131743878, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new a38(g48Var, (byte) 5));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                g48Var.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                    return;
                }
                return;
            case 14:
                g48Var.E1();
                return;
            case 15:
                g48Var.u1();
                return;
            default:
                g48Var.f = true;
                g48Var.M.callOnClick();
                g48Var.f = false;
                return;
        }
    }
}
