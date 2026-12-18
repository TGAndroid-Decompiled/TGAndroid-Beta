package defpackage;

import android.content.DialogInterface;
public final class ydb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rvc b;
    public final boolean[] c;

    public ydb(byte b, rvc rvcVar, boolean[] zArr) {
        this.a = b;
        this.b = rvcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rvcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    rvcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    rvcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
