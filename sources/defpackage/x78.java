package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class x78 implements smc {
    public final byte a;
    public final PasskeysActivity b;

    public x78(PasskeysActivity passkeysActivity, byte b) {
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
                tjc tjcVar = (tjc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ii6.M0(2131747271, null);
                iic iicVar = new iic(2);
                iicVar.m = M0;
                iicVar.k = 2131624117;
                arrayList.add(iicVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ec7 ec7Var = new ec7(passkeysActivity, (byte) 10);
                    int i2 = z78.b;
                    iic M = iic.M(z78.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = ec7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    iic c = iic.c(-1, 2131231853, ii6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(iic.E(bm.G2(bm.Q2(ii6.M0(2131747277, null), -1, 0, new j38(passkeysActivity, (byte) 5), null), true)));
                return;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
