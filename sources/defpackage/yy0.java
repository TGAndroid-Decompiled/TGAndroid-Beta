package defpackage;

import android.content.DialogInterface;
public final class yy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final cqc b;
    public final boolean[] c;

    public yy0(cqc cqcVar, boolean[] zArr) {
        this.b = cqcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cqcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    cqcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public yy0(boolean[] zArr, cqc cqcVar) {
        this.c = zArr;
        this.b = cqcVar;
    }
}
