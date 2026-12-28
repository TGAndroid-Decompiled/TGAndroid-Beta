package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
public final class x59 implements uv7 {
    public static final x59 c;
    public static final List d;
    public boolean a;
    public qy8 b;

    static {
        ?? obj = new Object();
        obj.b = new qy8(obj, (byte) 12);
        c = obj;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (fna.W0) {
            ArrayList arrayList = new ArrayList(fna.v1);
            Collections.sort(arrayList, new yk7((byte) 18));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ena enaVar = (ena) obj;
                if (enaVar != fna.x1 && !enaVar.c && enaVar.d) {
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    enaVar.a.i(edit);
                    edit.apply();
                    fna.x1 = enaVar;
                    yv7.e().k(yv7.J4, new Object[0]);
                    yv7.e().k(yv7.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, fna.x1.a);
                    return;
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qy8 qy8Var = this.b;
        if (i == yv7.K4) {
            boolean z = fna.a;
            if (gj7.g1().getBoolean("proxy_enabled", false) && fna.x1 != null && fna.W0 && fna.v1.size() > 1 && this.a) {
                a();
            }
        } else if (i == yv7.J4) {
            nm.r(qy8Var);
        } else if (i == yv7.V1 && i2 == b6f.w0) {
            boolean z2 = fna.a;
            if (((gj7.g1().getBoolean("proxy_enabled", false) && fna.x1 != null) || fna.W0) && fna.v1.size() > 1) {
                if (ConnectionsManager.getInstance(i2).getConnectionState() == 4) {
                    if (!this.a) {
                        nm.i3(qy8Var, ((Integer) d.get(fna.X0)).intValue() * 1000);
                        return;
                    }
                    return;
                }
                nm.r(qy8Var);
            }
        }
    }
}
