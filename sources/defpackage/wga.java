package defpackage;

import android.view.View;
import android.widget.Toast;
public final class wga implements View.OnClickListener {
    public final byte a;
    public final gha b;

    public wga(gha ghaVar, byte b) {
        this.a = b;
        this.b = ghaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gha ghaVar = this.b;
        switch (b) {
            case 0:
                k11.u(ghaVar.getParentActivity(), ghaVar.getMessagesController().l4.x2.f);
                ghaVar.getMessagesController().u4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                ghaVar.getClass();
                ghaVar.presentFragment(new u8(3));
                return;
            case 2:
                ghaVar.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                ghaVar.getClass();
                ghaVar.presentFragment(new pdc(8, null));
                return;
            case 4:
                ghaVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                ghaVar.d0();
                return;
            default:
                int i = ghaVar.R + 1;
                ghaVar.R = i;
                if (i < 2) {
                    boolean z = d21.a;
                    try {
                        Toast.makeText(ghaVar.getParentActivity(), pf6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                ghaVar.presentFragment(new nfc());
                return;
        }
    }
}
