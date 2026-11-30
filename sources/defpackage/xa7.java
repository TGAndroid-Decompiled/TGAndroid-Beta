package defpackage;

import android.content.DialogInterface;
public final class xa7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ce7 b;
    public final int c;

    public xa7(ce7 ce7Var, int i, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ce7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
