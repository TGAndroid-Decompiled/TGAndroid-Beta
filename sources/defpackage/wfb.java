package defpackage;

import android.content.DialogInterface;
public final class wfb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final dyc b;
    public final boolean[] c;

    public wfb(byte b, dyc dycVar, boolean[] zArr) {
        this.a = b;
        this.b = dycVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    dycVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    dycVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    dycVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
