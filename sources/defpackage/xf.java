package defpackage;

import android.content.DialogInterface;
public final class xf implements DialogInterface.OnShowListener {
    public final byte a;
    public final bk b;

    public xf(bk bkVar, byte b) {
        this.a = b;
        this.b = bkVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        bk bkVar = this.b;
        switch (b) {
            case 0:
                bkVar.requestFocus();
                am.H3(bkVar);
                return;
            case 1:
                bkVar.requestFocus();
                am.H3(bkVar);
                return;
            default:
                am.f3(new c1(bkVar, (byte) 12));
                return;
        }
    }
}
