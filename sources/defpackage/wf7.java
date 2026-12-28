package defpackage;

import android.content.DialogInterface;
public final class wf7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final gj7 b;
    public final int c;

    public wf7(gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                gj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
