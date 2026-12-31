package defpackage;

import android.content.DialogInterface;
public final class wya implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rjf b;
    public final boolean[] c;

    public wya(byte b, rjf rjfVar, boolean[] zArr) {
        this.a = b;
        this.b = rjfVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rjfVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    rjfVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    rjfVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
