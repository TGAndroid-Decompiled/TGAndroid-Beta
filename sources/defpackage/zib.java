package defpackage;

import android.content.DialogInterface;
public final class zib implements DialogInterface.OnDismissListener {
    public final byte a;
    public final gkb b;

    public zib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.Y0.x(3, false);
                gkbVar.r0 = null;
                return;
            default:
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
