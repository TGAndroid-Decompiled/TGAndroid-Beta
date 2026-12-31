package defpackage;

import android.view.View;
import android.widget.Toast;
public final class zea implements View.OnClickListener {
    public final byte a;
    public final jfa b;

    public zea(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                j4h.u(jfaVar.getParentActivity(), (String) jfaVar.getMessagesController().r4.G2.g);
                jfaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                jfaVar.getClass();
                jfaVar.presentFragment(new x8(3));
                return;
            case 2:
                jfaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                jfaVar.getClass();
                jfaVar.presentFragment(new nef(8, null));
                return;
            case 4:
                jfaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                jfaVar.k0();
                return;
            default:
                int i = jfaVar.U + 1;
                jfaVar.U = i;
                if (i < 2) {
                    boolean z = n21.a;
                    try {
                        Toast.makeText(jfaVar.getParentActivity(), rf6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                jfaVar.presentFragment(new mgf());
                return;
        }
    }
}
