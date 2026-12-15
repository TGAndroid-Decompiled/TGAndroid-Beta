package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zf1 implements sf9 {
    public final ig1 a;

    public zf1(ig1 ig1Var) {
        this.a = ig1Var;
    }

    @Override
    public final void c(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof eg1;
        ig1 ig1Var = this.a;
        if (z) {
            eg1 eg1Var = (eg1) view;
            TLRPC.TL_username tL_username = eg1Var.w;
            if (tL_username != null && !eg1Var.r) {
                if (tL_username.editable && ig1Var.y == 0) {
                    ig1Var.b.D0(0);
                    ig1Var.e0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ig1Var.getResourceProvider(), ig1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743222;
                } else {
                    i2 = 2131743229;
                }
                String M0 = ii6.M0(i2, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743220;
                } else {
                    i3 = 2131743227;
                }
                deVar.U = ii6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749046;
                } else {
                    i4 = 2131744987;
                }
                alertDialog$Builder.j(ii6.M0(i4, null), new ao(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(ii6.M0(2131752564, null), new ao0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof cg1) {
            ig1Var.e0(true);
        }
    }
}
