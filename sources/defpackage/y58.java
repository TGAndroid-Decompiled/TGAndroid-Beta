package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class y58 implements fkc {
    public final byte a;
    public final PasskeysActivity b;

    public y58(PasskeysActivity passkeysActivity, byte b) {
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
                hhc hhcVar = (hhc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fg6.M0(2131747304, null);
                yfc yfcVar = new yfc(2);
                yfcVar.m = M0;
                yfcVar.k = 2131624117;
                arrayList.add(yfcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    os7 os7Var = new os7(passkeysActivity, (byte) 7);
                    int i2 = a68.b;
                    yfc L = yfc.L(a68.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = os7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    yfc c = yfc.c(-1, 2131231852, fg6.M0(2131747325, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(yfc.D(ul.F2(ul.P2(fg6.M0(2131747310, null), -1, 0, new k58(passkeysActivity, (byte) 1), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
