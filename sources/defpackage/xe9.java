package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class xe9 implements a38 {
    public static final xe9 c;
    public static final List d;
    public boolean a;
    public d99 b;

    static {
        ?? obj = new Object();
        obj.b = new d99(obj, (byte) 9);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (pxa.W0) {
            ArrayList arrayList = new ArrayList(pxa.v1);
            Collections.sort(arrayList, new sv7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oxa oxaVar = (oxa) obj;
                if (oxaVar != pxa.x1 && !oxaVar.c && oxaVar.d) {
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    oxaVar.a.i(edit);
                    edit.apply();
                    pxa.x1 = oxaVar;
                    e38.e().k(e38.J4, new Object[0]);
                    e38.e().k(e38.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, pxa.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d99 d99Var = this.b;
        if (i == e38.K4) {
            boolean z = pxa.a;
            if (kq7.g1().getBoolean("proxy_enabled", false) && pxa.x1 != null && pxa.W0 && pxa.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == e38.J4) {
            an.r(d99Var);
        } else if (i == e38.V1 && i2 == mfe.w0) {
            boolean z2 = pxa.a;
            if (((kq7.g1().getBoolean("proxy_enabled", false) && pxa.x1 != null) || pxa.W0) && pxa.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        an.i3(d99Var, ((Integer) d.get(pxa.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                an.r(d99Var);
            }
        }
    }
}
