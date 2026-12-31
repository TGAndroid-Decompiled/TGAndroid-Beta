package defpackage;

import android.content.DialogInterface;
public final class yva implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zxa b;

    public yva(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.e2.setLoading(false);
                return;
            default:
                zxaVar.e2.setLoading(false);
                return;
        }
    }
}
