package defpackage;

import android.content.DialogInterface;
public final class y1b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final iic b;
    public final boolean[] c;

    public y1b(byte b, iic iicVar, boolean[] zArr) {
        this.a = b;
        this.b = iicVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    iicVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    iicVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    iicVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
