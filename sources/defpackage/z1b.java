package defpackage;

import android.content.DialogInterface;
public final class z1b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jic b;
    public final boolean[] c;

    public z1b(byte b, jic jicVar, boolean[] zArr) {
        this.a = b;
        this.b = jicVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jicVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    jicVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    jicVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
