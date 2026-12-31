package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class z05 implements Runnable {
    public final byte a;
    public final i15 b;

    public z05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                String str = i15Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str;
                    tLMethod.limit = 50;
                    i15Var.k2 = ConnectionsManager.getInstance(i15Var.a).sendRequest(tLMethod, new sy3(i15Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                e eVar = i15Var.q1;
                if (eVar != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 2:
                i15Var.dismiss();
                return;
            default:
                i15Var.h2.O(false);
                return;
        }
    }
}
