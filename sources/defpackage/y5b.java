package defpackage;

import android.content.DialogInterface;
public final class y5b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jmc b;
    public final boolean[] c;

    public y5b(byte b, jmc jmcVar, boolean[] zArr) {
        this.a = b;
        this.b = jmcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jmcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    jmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    jmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
