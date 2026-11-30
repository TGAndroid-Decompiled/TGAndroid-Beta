package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z92 implements fa9 {
    public final ba2 a;

    public z92(ba2 ba2Var) {
        this.a = ba2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        ba2 ba2Var = this.a;
        ca2 ca2Var = ba2Var.i3;
        if ((view instanceof te1) && (tL_username = ((te1) view).w) != null) {
            if (tL_username.editable) {
                if (ca2Var.fragmentView instanceof ScrollView) {
                    ca2Var.a.smoothScrollTo(0, ca2Var.E.getTop() - hl.M(128.0f));
                }
                ca2Var.b.requestFocus();
                hl.F3(ca2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca2Var.getResourceProvider(), ba2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743311;
            } else {
                i2 = 2131743318;
            }
            String M0 = xd6.M0(i2, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743310;
            } else {
                i3 = 2131743317;
            }
            idVar.U = xd6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745073;
            }
            alertDialog$Builder.j(xd6.M0(i4, null), new ie(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(xd6.M0(2131752562, null), new h22((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
