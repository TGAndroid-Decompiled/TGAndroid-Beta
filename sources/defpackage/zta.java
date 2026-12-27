package defpackage;

import android.view.View;
import android.widget.Toast;
public final class zta implements View.OnClickListener {
    public final byte a;
    public final jua b;

    public zta(jua juaVar, byte b) {
        this.a = b;
        this.b = juaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jua juaVar = this.b;
        switch (b) {
            case 0:
                g31.u(juaVar.getParentActivity(), juaVar.getMessagesController().r4.F2.f);
                juaVar.getMessagesController().C4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                juaVar.getClass();
                juaVar.presentFragment(new x8(3));
                return;
            case 2:
                juaVar.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                juaVar.getClass();
                juaVar.presentFragment(new ybe(8, null));
                return;
            case 4:
                juaVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                juaVar.l0();
                return;
            default:
                int i = juaVar.U + 1;
                juaVar.U = i;
                if (i < 2) {
                    boolean z = a41.a;
                    try {
                        Toast.makeText(juaVar.getParentActivity(), qo6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                juaVar.presentFragment(new yde());
                return;
        }
    }
}
