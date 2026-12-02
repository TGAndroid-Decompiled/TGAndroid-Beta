package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class za2 implements View.OnClickListener {
    public final byte a;
    public final jb2 b;

    public za2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb2Var.getParentActivity());
                String M0 = pf6.M0(2131689472, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                if (jb2Var.b0) {
                    pdVar.U = ol.T2(pf6.a0("RevokeLinkAlertChannel", null, 2131745735, jb2Var.getMessagesController().N2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
                } else {
                    pdVar.U = ol.T2(pf6.a0("RevokeLinkAlert", null, 2131745736, jb2Var.getMessagesController().N2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.j(pf6.M0(2131745738, null), new e92(jb2Var, currentChannel, (byte) 2));
                jb2Var.showDialog(pdVar);
                return;
            case 1:
                if (!jb2Var.W) {
                    jb2Var.W = true;
                    jb2Var.h0();
                    return;
                }
                return;
            case 2:
                if (jb2Var.W) {
                    if (!jb2Var.d0) {
                        jb2Var.f0();
                        return;
                    }
                    jb2Var.W = false;
                    jb2Var.h0();
                    return;
                }
                return;
            case 3:
                co6 co6Var = new co6(jb2Var.a0, 0, 0L);
                co6Var.m0(jb2Var.Z, jb2Var.m0);
                jb2Var.presentFragment(co6Var);
                return;
            default:
                boolean z = !jb2Var.c0;
                jb2Var.c0 = z;
                ((uqb) view).setChecked(z);
                return;
        }
    }
}
