package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class xz8 implements kp7 {
    public static final xz8 c;
    public static final List d;
    public boolean a;
    public aj8 b;

    static {
        ?? obj = new Object();
        obj.b = new aj8(obj, (byte) 21);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (rha.W0) {
            ArrayList arrayList = new ArrayList(rha.v1);
            Collections.sort(arrayList, new jo7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qha qhaVar = (qha) obj;
                if (qhaVar != rha.x1 && !qhaVar.c && qhaVar.d) {
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    qhaVar.a.i(edit);
                    edit.apply();
                    rha.x1 = qhaVar;
                    op7.e().k(op7.D4, new Object[0]);
                    op7.e().k(op7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, rha.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        aj8 aj8Var = this.b;
        if (i == op7.E4) {
            boolean z = rha.a;
            if (ye7.f1().getBoolean("proxy_enabled", false) && rha.x1 != null && rha.W0 && rha.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == op7.D4) {
            hm.r(aj8Var);
        } else if (i == op7.T1 && i2 == aec.t0) {
            boolean z2 = rha.a;
            if (((ye7.f1().getBoolean("proxy_enabled", false) && rha.x1 != null) || rha.W0) && rha.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        hm.d3(aj8Var, ((Integer) d.get(rha.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                hm.r(aj8Var);
            }
        }
    }
}
