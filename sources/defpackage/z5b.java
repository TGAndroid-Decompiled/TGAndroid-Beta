package defpackage;

import android.content.DialogInterface;
public final class z5b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nbf b;
    public final boolean[] c;

    public z5b(byte b, nbf nbfVar, boolean[] zArr) {
        this.a = b;
        this.b = nbfVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    nbfVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    nbfVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    nbfVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
