package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class yf5 {
    public final int a;
    public final long b;
    public final zf5 c;

    public yf5(zf5 zf5Var, int i, long j) {
        this.c = zf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(tmd tmdVar, xmd xmdVar, xmd xmdVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (xmdVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(xmdVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (xmdVar2 != null) {
            obj = Integer.valueOf(xmdVar2.b());
        }
        sb.append(obj);
        cn.g3(new u27(this.c, tmdVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(tmd tmdVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        tk4.b(sb.toString());
        try {
            cn.g3(new u27(this, tmdVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cn.g3(new xf5(this, tmdVar, i, (byte) 0));
        }
    }
}
