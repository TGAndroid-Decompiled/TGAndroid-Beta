package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wf1 implements ph9 {
    public final fg1 a;

    public wf1(fg1 fg1Var) {
        this.a = fg1Var;
    }

    @Override
    public final void e(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof bg1;
        fg1 fg1Var = this.a;
        if (z) {
            bg1 bg1Var = (bg1) view;
            TLRPC.TL_username tL_username = bg1Var.w;
            if (tL_username != null && !bg1Var.r) {
                if (tL_username.editable && fg1Var.y == 0) {
                    fg1Var.b.E0(0);
                    fg1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fg1Var.getResourceProvider(), fg1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743141;
                } else {
                    i2 = 2131743148;
                }
                String M0 = wi6.M0(i2, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743139;
                } else {
                    i3 = 2131743146;
                }
                deVar.U = wi6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131748997;
                } else {
                    i4 = 2131744937;
                }
                alertDialog$Builder.j(wi6.M0(i4, null), new ao(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(wi6.M0(2131752564, null), new yn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof zf1) {
            fg1Var.d0(true);
        }
    }
}
