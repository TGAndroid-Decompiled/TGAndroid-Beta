package defpackage;

import android.content.DialogInterface;
public final class z7b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vpc b;
    public final boolean[] c;

    public z7b(byte b, vpc vpcVar, boolean[] zArr) {
        this.a = b;
        this.b = vpcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vpcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    vpcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    vpcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
