package defpackage;

import android.content.DialogInterface;
public final class wg implements DialogInterface.OnShowListener {
    public final byte a;
    public final rk b;

    public wg(rk rkVar, byte b) {
        this.a = b;
        this.b = rkVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        rk rkVar = this.b;
        switch (b) {
            case 0:
                rkVar.requestFocus();
                pm.J3(rkVar);
                return;
            case 1:
                rkVar.requestFocus();
                pm.J3(rkVar);
                return;
            default:
                pm.h3(new b1(rkVar, (byte) 14));
                return;
        }
    }
}
