package defpackage;

import android.content.DialogInterface;
public final class yy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final yjf b;
    public final boolean[] c;

    public yy0(yjf yjfVar, boolean[] zArr) {
        this.b = yjfVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yjfVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    yjfVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public yy0(boolean[] zArr, yjf yjfVar) {
        this.c = zArr;
        this.b = yjfVar;
    }
}
