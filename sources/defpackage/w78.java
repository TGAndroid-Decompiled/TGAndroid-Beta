package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class w78 implements qmc {
    public final byte a;
    public final PasskeysActivity b;

    public w78(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rjc rjcVar = (rjc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = hi6.M0(2131747271, null);
                gic gicVar = new gic(2);
                gicVar.m = M0;
                gicVar.k = 2131624117;
                arrayList.add(gicVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    dc7 dc7Var = new dc7(passkeysActivity, (byte) 10);
                    int i2 = y78.b;
                    gic M = gic.M(y78.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = dc7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    gic c = gic.c(-1, 2131231853, hi6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(gic.E(bm.G2(bm.Q2(hi6.M0(2131747277, null), -1, 0, new i38(passkeysActivity, (byte) 5), null), true)));
                return;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
