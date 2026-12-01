package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class x19 implements gr7 {
    public static final x19 c;
    public static final List d;
    public boolean a;
    public xi8 b;

    static {
        ?? obj = new Object();
        obj.b = new xi8(obj, (byte) 24);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (sja.W0) {
            ArrayList arrayList = new ArrayList(sja.v1);
            Collections.sort(arrayList, new wp7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rja rjaVar = (rja) obj;
                if (rjaVar != sja.x1 && !rjaVar.c && rjaVar.d) {
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    rjaVar.a.i(edit);
                    edit.apply();
                    sja.x1 = rjaVar;
                    kr7.e().k(kr7.D4, new Object[0]);
                    kr7.e().k(kr7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, sja.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xi8 xi8Var = this.b;
        if (i == kr7.E4) {
            boolean z = sja.a;
            if (fg7.e1().getBoolean("proxy_enabled", false) && sja.x1 != null && sja.W0 && sja.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == kr7.D4) {
            gl.r(xi8Var);
        } else if (i == kr7.T1 && i2 == yfc.t0) {
            boolean z2 = sja.a;
            if (((fg7.e1().getBoolean("proxy_enabled", false) && sja.x1 != null) || sja.W0) && sja.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        gl.e3(xi8Var, ((Integer) d.get(sja.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                gl.r(xi8Var);
            }
        }
    }
}
