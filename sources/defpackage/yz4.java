package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class yz4 implements Runnable {
    public final byte a;
    public final j05 b;

    public yz4(j05 j05Var, byte b) {
        this.a = b;
        this.b = j05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j05 j05Var = this.b;
        switch (b) {
            case 0:
                String str = j05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    j05Var.h2 = ConnectionsManager.getInstance(j05Var.a).sendRequest(tL_contacts_search, new py3(j05Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                j05Var.dismiss();
                return;
            case 2:
                j05Var.e2.O(false);
                return;
            default:
                e eVar = j05Var.n1;
                if (eVar != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
        }
    }
}
