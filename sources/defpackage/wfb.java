package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class wfb implements Runnable {
    public final byte a;
    public final agb b;

    public wfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = agbVar.P1.d.getText().toString();
                agbVar.Z1 = ConnectionsManager.getInstance(agbVar.a).sendRequest(getwebpagepreview, new lt9(agbVar, (byte) 15));
                return;
            case 1:
                agbVar.X0();
                return;
            default:
                dw3 dw3Var = agbVar.P1;
                if (agbVar.isShowing()) {
                    dw3Var.d.requestFocus();
                    pl.G3(dw3Var.d);
                    return;
                }
                return;
        }
    }
}
