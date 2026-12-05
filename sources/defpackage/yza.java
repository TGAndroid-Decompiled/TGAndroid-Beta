package defpackage;

import android.content.DialogInterface;
public final class yza implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d2b b;

    public yza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.b2.setLoading(false);
                return;
            default:
                d2bVar.b2.setLoading(false);
                return;
        }
    }
}
