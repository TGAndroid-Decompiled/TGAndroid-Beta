package defpackage;

import android.content.DialogInterface;
public final class zf implements DialogInterface.OnShowListener {
    public final byte a;
    public final dk b;

    public zf(dk dkVar, byte b) {
        this.a = b;
        this.b = dkVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        dk dkVar = this.b;
        switch (b) {
            case 0:
                dkVar.requestFocus();
                cm.H3(dkVar);
                return;
            case 1:
                dkVar.requestFocus();
                cm.H3(dkVar);
                return;
            default:
                cm.f3(new b1(dkVar, (byte) 12));
                return;
        }
    }
}
