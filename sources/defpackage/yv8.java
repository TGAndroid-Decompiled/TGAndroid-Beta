package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class yv8 implements d8f {
    public final byte a;
    public final aw8 b;

    public yv8(aw8 aw8Var, byte b) {
        this.a = b;
        this.b = aw8Var;
    }

    @Override
    public final void a(Object obj) {
        gqb gqbVar;
        int i;
        int i2;
        byte b = this.a;
        aw8 aw8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = aw8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                nm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                return;
            default:
                gqb gqbVar2 = (gqb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = gqbVar2;
                PrivacyControlActivity privacyControlActivity2 = aw8Var.d;
                rzc c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                    privacyControlActivity2.getMessagesStorage().q2(c2, false);
                } else {
                    gqbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod, new zv8(aw8Var, c2, gqbVar, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                gj7.w1(i).C4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                yv7.f(i2).k(319, new Object[0]);
                privacyControlActivity2.Y0(true);
                return;
        }
    }
}
