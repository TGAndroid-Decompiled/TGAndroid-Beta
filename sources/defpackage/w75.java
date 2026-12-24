package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class w75 implements Runnable {
    public final byte a;
    public final g85 b;

    public w75(g85 g85Var, byte b) {
        this.a = b;
        this.b = g85Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g85 g85Var = this.b;
        switch (b) {
            case 0:
                String str = g85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    g85Var.k2 = ConnectionsManager.getInstance(g85Var.a).sendRequest(tLMethod_contacts_search, new q34(g85Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                g85Var.dismiss();
                return;
            case 2:
                g85Var.h2.O(false);
                return;
            default:
                e eVar = g85Var.q1;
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
