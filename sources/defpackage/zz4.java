package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class zz4 implements Runnable {
    public final byte a;
    public final k05 b;

    public zz4(k05 k05Var, byte b) {
        this.a = b;
        this.b = k05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k05 k05Var = this.b;
        switch (b) {
            case 0:
                String str = k05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    k05Var.h2 = ConnectionsManager.getInstance(k05Var.a).sendRequest(tL_contacts_search, new py3(k05Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                k05Var.dismiss();
                return;
            case 2:
                k05Var.e2.O(false);
                return;
            default:
                e eVar = k05Var.n1;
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
