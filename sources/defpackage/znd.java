package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class znd implements ve {
    public final byte a;
    public final bod b;

    public znd(bod bodVar, byte b) {
        this.a = b;
        this.b = bodVar;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        bod bodVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bodVar.getContext());
                String M0 = qo6.M0(2131743425, null);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.X = M0;
                dfVar2.V = qo6.M0(2131689472, null);
                alertDialog$Builder.j(qo6.M0(2131751575, null), new znd(bodVar, (byte) 2));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                bodVar.a();
                return;
            default:
                df dfVar3 = new df(3, null, bodVar.getContext());
                dfVar3.m0 = false;
                ?? tLMethod = new TLMethod();
                tLMethod.reason = "Decline ToS update";
                ConnectionsManager.getInstance(bodVar.e).sendRequest(tLMethod, new x3b(bodVar, dfVar3, (byte) 16));
                dfVar3.show();
                return;
        }
    }
}
