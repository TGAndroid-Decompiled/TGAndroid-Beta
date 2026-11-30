package defpackage;

import android.view.View;
import android.widget.Toast;
public final class wda implements View.OnClickListener {
    public final byte a;
    public final gea b;

    public wda(gea geaVar, byte b) {
        this.a = b;
        this.b = geaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gea geaVar = this.b;
        switch (b) {
            case 0:
                n01.u(geaVar.getParentActivity(), geaVar.getMessagesController().l4.w2.f);
                geaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                geaVar.getClass();
                geaVar.presentFragment(new u8(3));
                return;
            case 2:
                geaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                geaVar.getClass();
                geaVar.presentFragment(new gac(8, null));
                return;
            case 4:
                geaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                geaVar.b0();
                return;
            default:
                int i = geaVar.R + 1;
                geaVar.R = i;
                if (i < 2) {
                    boolean z = g11.a;
                    try {
                        Toast.makeText(geaVar.getParentActivity(), sc6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                geaVar.presentFragment(new ecc());
                return;
        }
    }
}
