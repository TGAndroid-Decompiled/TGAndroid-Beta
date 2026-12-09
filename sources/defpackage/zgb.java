package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class zgb implements Runnable {
    public final byte a;
    public final ehb b;

    public zgb(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = ehbVar.P1.d.getText().toString();
                ehbVar.Z1 = ConnectionsManager.getInstance(ehbVar.a).sendRequest(getwebpagepreview, new uu9(ehbVar, (byte) 14));
                return;
            case 1:
                ehbVar.X0();
                return;
            default:
                lw3 lw3Var = ehbVar.P1;
                if (ehbVar.isShowing()) {
                    lw3Var.d.requestFocus();
                    bm.H3(lw3Var.d);
                    return;
                }
                return;
        }
    }
}
