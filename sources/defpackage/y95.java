package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class y95 {
    public final int a;
    public final long b;
    public final z95 c;

    public y95(z95 z95Var, int i, long j) {
        this.c = z95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(v9d v9dVar, z9d z9dVar, z9d z9dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (z9dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(z9dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (z9dVar2 != null) {
            obj = Integer.valueOf(z9dVar2.b());
        }
        sb.append(obj);
        bm.f3(new nv6(this.c, v9dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(v9d v9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        cg4.b(sb.toString());
        try {
            bm.f3(new nv6(this, v9dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new ql7(this, v9dVar, i, (byte) 29));
        }
    }
}
