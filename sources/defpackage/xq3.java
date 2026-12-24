package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_getPopularAppBots;
public final class xq3 {
    public final int a;
    public final uq3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public xq3(int i, uq3 uq3Var) {
        this.a = i;
        this.b = uq3Var;
    }

    public final void a() {
        if (!this.c && !this.e) {
            this.c = true;
            boolean z = this.d;
            int i = this.a;
            if (!z) {
                wq3 wq3Var = new wq3(this, (byte) 0);
                et7 a0 = et7.a0(i);
                a0.a.b(new x33(this, a0, wq3Var, (byte) 5));
                return;
            }
            TLMethod_bots_getPopularAppBots tLMethod_bots_getPopularAppBots = new TLMethod_bots_getPopularAppBots();
            tLMethod_bots_getPopularAppBots.limit = 20;
            String str = this.g;
            if (str == null) {
                str = "";
            }
            tLMethod_bots_getPopularAppBots.offset = str;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_bots_getPopularAppBots, new ug(this, (byte) 18));
        }
    }
}
