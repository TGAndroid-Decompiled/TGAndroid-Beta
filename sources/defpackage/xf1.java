package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xf1 implements ve9 {
    public final gg1 a;

    public xf1(gg1 gg1Var) {
        this.a = gg1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof cg1;
        gg1 gg1Var = this.a;
        if (z) {
            cg1 cg1Var = (cg1) view;
            TLRPC.TL_username tL_username = cg1Var.w;
            if (tL_username != null && !cg1Var.r) {
                if (tL_username.editable && gg1Var.y == 0) {
                    gg1Var.b.C0(0);
                    gg1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gg1Var.getResourceProvider(), gg1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743252;
                } else {
                    i2 = 2131743259;
                }
                String M0 = kh6.M0(i2, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743250;
                } else {
                    i3 = 2131743257;
                }
                deVar.U = kh6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749063;
                } else {
                    i4 = 2131745017;
                }
                alertDialog$Builder.j(kh6.M0(i4, null), new zn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(kh6.M0(2131752563, null), new zn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof ag1) {
            gg1Var.d0(true);
        }
    }
}
