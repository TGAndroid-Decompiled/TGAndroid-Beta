package defpackage;

import android.content.DialogInterface;
public final class wl7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ep7 b;
    public final int c;

    public wl7(ep7 ep7Var, int i, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ep7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
