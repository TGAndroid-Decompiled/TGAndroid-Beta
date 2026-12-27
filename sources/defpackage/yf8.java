package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PasskeysActivity;
public final class yf8 implements jhe {
    public final byte a;
    public final PasskeysActivity b;

    public yf8(PasskeysActivity passkeysActivity, byte b) {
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
                wde wdeVar = (wde) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = qo6.M0(2131747194, null);
                lce lceVar = new lce(2);
                lceVar.m = M0;
                lceVar.k = 2131624134;
                arrayList.add(lceVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    pw6 pw6Var = new pw6(passkeysActivity, (byte) 13);
                    int i2 = zf8.b;
                    lce M = lce.M(zf8.class);
                    M.H = (m6c) arrayList2.get(i);
                    M.E = pw6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    lce c = lce.c(-1, 2131231858, qo6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(lce.E(an.I2(an.S2(qo6.M0(2131747200, null), -1, 0, new s28(passkeysActivity, (byte) 13), null), true)));
                return;
            default:
                passkeysActivity.j0((m6c) obj, (String) obj2);
                return;
        }
    }
}
