package defpackage;

import android.content.DialogInterface;
public final class yf implements DialogInterface.OnShowListener {
    public final byte a;
    public final ck b;

    public yf(ck ckVar, byte b) {
        this.a = b;
        this.b = ckVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ck ckVar = this.b;
        switch (b) {
            case 0:
                ckVar.requestFocus();
                bm.H3(ckVar);
                return;
            case 1:
                ckVar.requestFocus();
                bm.H3(ckVar);
                return;
            default:
                bm.f3(new c1(ckVar, (byte) 12));
                return;
        }
    }
}
