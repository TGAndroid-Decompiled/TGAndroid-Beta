package defpackage;

import android.content.DialogInterface;
public final class zm7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final kq7 b;
    public final int c;

    public zm7(kq7 kq7Var, int i, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                kq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
