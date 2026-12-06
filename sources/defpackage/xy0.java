package defpackage;

import android.content.DialogInterface;
public final class xy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final mkc b;
    public final boolean[] c;

    public xy0(mkc mkcVar, boolean[] zArr) {
        this.b = mkcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    mkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    mkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public xy0(boolean[] zArr, mkc mkcVar) {
        this.c = zArr;
        this.b = mkcVar;
    }
}
