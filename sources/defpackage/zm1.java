package defpackage;

import android.content.DialogInterface;
public final class zm1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final gw1 b;

    public zm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.qc(false);
                return;
            default:
                gw1Var.qc(false);
                return;
        }
    }
}
