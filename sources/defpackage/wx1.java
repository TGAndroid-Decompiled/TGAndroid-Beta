package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final zu7 c;

    public wx1(zu7 zu7Var, boolean z, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zu7Var;
                int i = ChatActivityEnterView.W7;
                if (qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    bm.g3(new gx1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                gkb gkbVar = (gkb) zu7Var;
                gkbVar.B2 = false;
                gkbVar.Y0.x(7, true);
                if (z2) {
                    gkbVar.p(true);
                    return;
                }
                return;
        }
    }
}
