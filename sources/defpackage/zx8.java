package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class zx8 implements cqc {
    public final byte a;
    public final ay8 b;

    public zx8(ay8 ay8Var, byte b) {
        this.a = b;
        this.b = ay8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        ay8 ay8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = ay8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                bm.Y3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.P0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = ay8Var.d;
                TLRPC.UserFull a2 = privacyControlActivity2.getMessagesController().a2(privacyControlActivity2.getUserConfig().e());
                if (a2 != null) {
                    tL_birthday = a2.birthday;
                    a2.flags2 |= 32;
                    a2.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().p2(a2, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().l2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new lc8(ay8Var, a2, tL_birthday, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                pk7.u1(i).y4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                xw7.f(i2).k(318, new Object[0]);
                privacyControlActivity2.R0(true);
                return;
        }
    }
}
