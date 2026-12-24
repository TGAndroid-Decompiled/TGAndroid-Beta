package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
public final class x75 implements kyc {
    public final byte a;
    public final g85 b;

    public x75(g85 g85Var, byte b) {
        this.a = b;
        this.b = g85Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        g85 g85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                g85Var.dismiss();
                return;
            case 1:
                ArrayList arrayList = g85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                TLRPC.UserFull b2 = pq7.v1(g85Var.a).b2(hwc.h(g85Var.a).e());
                if (b2 != null) {
                    tL_birthday = b2.birthday;
                    b2.flags2 |= 32;
                    b2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(g85Var.a).sendRequest(tLMethod_account_updateBirthday, new eq0(g85Var, b2, tL_birthday, (byte) 27), 1024);
                pq7.v1(g85Var.a).m2();
                pq7.v1(g85Var.a).A4(0L, "BIRTHDAY_SETUP");
                j38.f(g85Var.a).k(110, new Object[0]);
                g85Var.h2.O(true);
                return;
        }
    }
}
