package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class y92 implements z89 {
    public final aa2 a;

    public y92(aa2 aa2Var) {
        this.a = aa2Var;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        aa2 aa2Var = this.a;
        ba2 ba2Var = aa2Var.i3;
        if ((view instanceof te1) && (tL_username = ((te1) view).w) != null) {
            if (tL_username.editable) {
                if (ba2Var.fragmentView instanceof ScrollView) {
                    ba2Var.a.smoothScrollTo(0, ba2Var.E.getTop() - gl.M(128.0f));
                }
                ba2Var.b.requestFocus();
                gl.F3(ba2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.getResourceProvider(), aa2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743311;
            } else {
                i2 = 2131743318;
            }
            String M0 = sc6.M0(i2, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743310;
            } else {
                i3 = 2131743317;
            }
            hdVar.U = sc6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745073;
            }
            alertDialog$Builder.j(sc6.M0(i4, null), new he(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(sc6.M0(2131752562, null), new h22((byte) 7));
            alertDialog$Builder.o();
        }
    }
}
