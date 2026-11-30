package defpackage;

import android.content.DialogInterface;
public final class zb7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ef7 b;
    public final int c;

    public zb7(ef7 ef7Var, int i, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ef7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
