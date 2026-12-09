package defpackage;

import android.content.DialogInterface;
public final class z91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ta1 b;
    public final int c;

    public z91(ta1 ta1Var, int i, byte b) {
        this.a = b;
        this.b = ta1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ta1 ta1Var = this.b;
        switch (b) {
            case 0:
                ta1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ta1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
