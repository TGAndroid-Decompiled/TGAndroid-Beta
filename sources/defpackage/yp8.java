package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class yp8 implements rfc {
    public final byte a;
    public final zp8 b;

    public yp8(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = zp8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                hm.U3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.O0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = zp8Var.d;
                TLRPC.UserFull Z1 = privacyControlActivity2.getMessagesController().Z1(privacyControlActivity2.getUserConfig().e());
                if (Z1 != null) {
                    tL_birthday = Z1.birthday;
                    Z1.flags2 |= 32;
                    Z1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().l2(Z1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().k2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new e85(zp8Var, Z1, tL_birthday, (byte) 29), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                ye7.t1(i).w4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                op7.f(i2).k(313, new Object[0]);
                privacyControlActivity2.Q0(true);
                return;
        }
    }
}
