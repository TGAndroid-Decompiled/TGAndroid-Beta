package defpackage;

import android.content.DialogInterface;
public final class yg implements DialogInterface.OnShowListener {
    public final byte a;
    public final cl b;

    public yg(cl clVar, byte b) {
        this.a = b;
        this.b = clVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        cl clVar = this.b;
        switch (b) {
            case 0:
                clVar.requestFocus();
                an.J3(clVar);
                return;
            case 1:
                clVar.requestFocus();
                an.J3(clVar);
                return;
            default:
                an.h3(new b1(clVar, (byte) 14));
                return;
        }
    }
}
