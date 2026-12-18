package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ze8 implements View.OnClickListener {
    public final byte a;
    public final lg8 b;

    public ze8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                lg8Var.W0 = (byte) 2;
                lg8Var.O1();
                return;
            case 1:
                lg8Var.e1();
                return;
            case 2:
                lg8Var.W0 = (byte) 3;
                lg8Var.O1();
                return;
            case 3:
                lg8Var.W0 = (byte) 1;
                lg8Var.O1();
                return;
            case 4:
                lg8Var.W0 = (byte) 4;
                lg8Var.O1();
                return;
            case 5:
                if (lg8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    lg8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                qc1 qc1Var = new qc1(0);
                qc1Var.R = new kf8(lg8Var, (byte) 0);
                lg8Var.presentFragment(qc1Var);
                return;
            case 6:
                lg8Var.f = true;
                lg8Var.P.callOnClick();
                lg8Var.f = false;
                return;
            case 7:
                lg8Var.W0 = (byte) 0;
                lg8Var.O1();
                return;
            case 8:
                lg8Var.W0 = (byte) 4;
                lg8Var.O1();
                return;
            case 9:
                lg8Var.e1();
                return;
            case 10:
                lg8Var.B1();
                return;
            case 11:
                lg8Var.A1();
                return;
            case 12:
                lg8Var.N1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                String M0 = on6.M0(2131743752, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131743753, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new bf8(lg8Var, (byte) 5));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                lg8Var.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            case 14:
                lg8Var.N1();
                return;
            case 15:
                lg8Var.D1();
                return;
            default:
                lg8Var.f = true;
                lg8Var.P.callOnClick();
                lg8Var.f = false;
                return;
        }
    }
}
