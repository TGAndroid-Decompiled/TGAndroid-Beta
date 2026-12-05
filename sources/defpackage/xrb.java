package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xrb implements nd {
    public final byte a;
    public final zrb b;

    public xrb(zrb zrbVar, byte b) {
        this.a = b;
        this.b = zrbVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        zrb zrbVar = this.b;
        switch (b) {
            case 0:
                zrbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zrbVar.getContext());
                String M0 = ag6.M0(2131743572, null);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.U = M0;
                qdVar2.S = ag6.M0(2131689472, null);
                alertDialog$Builder.j(ag6.M0(2131751609, null), new xrb(zrbVar, (byte) 2));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                qd qdVar3 = new qd(3, null, zrbVar.getContext());
                qdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(zrbVar.d).sendRequest(deleteaccount, new oza(zrbVar, qdVar3, (byte) 12));
                qdVar3.show();
                return;
        }
    }
}
