package defpackage;

import android.content.DialogInterface;
public final class xeb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vwc b;
    public final boolean[] c;

    public xeb(byte b, vwc vwcVar, boolean[] zArr) {
        this.a = b;
        this.b = vwcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vwcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    vwcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    vwcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
