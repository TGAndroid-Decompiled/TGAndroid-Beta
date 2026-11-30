package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vvc implements Runnable {
    public final byte a;
    public final wvc b;

    public vvc(wvc wvcVar, byte b) {
        this.a = b;
        this.b = wvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wvc wvcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wvcVar.getResourceProvider(), wvcVar.getParentActivity());
                alertDialog$Builder.a.U = sc6.M0(2131742767, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                wvcVar.b0();
                return;
        }
    }
}
