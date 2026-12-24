package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z6d implements Runnable {
    public final byte a;
    public final b7d b;

    public z6d(b7d b7dVar, byte b) {
        this.a = b;
        this.b = b7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b7d b7dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b7dVar.getResourceProvider(), b7dVar.getParentActivity());
                alertDialog$Builder.a.U = wi6.M0(2131742595, null);
                o40.v(null, 2131747424, alertDialog$Builder, null);
                return;
            default:
                b7dVar.d0();
                return;
        }
    }
}
