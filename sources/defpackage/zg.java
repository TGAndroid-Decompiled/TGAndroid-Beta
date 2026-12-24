package defpackage;

import android.content.DialogInterface;
public final class zg implements DialogInterface.OnShowListener {
    public final byte a;
    public final dl b;

    public zg(dl dlVar, byte b) {
        this.a = b;
        this.b = dlVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        dl dlVar = this.b;
        switch (b) {
            case 0:
                dlVar.requestFocus();
                cn.I3(dlVar);
                return;
            case 1:
                dlVar.requestFocus();
                cn.I3(dlVar);
                return;
            default:
                cn.g3(new b1(dlVar, (byte) 14));
                return;
        }
    }
}
