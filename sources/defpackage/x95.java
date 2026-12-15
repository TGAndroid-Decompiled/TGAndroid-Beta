package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class x95 {
    public final int a;
    public final long b;
    public final y95 c;

    public x95(y95 y95Var, int i, long j) {
        this.c = y95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(t9d t9dVar, x9d x9dVar, x9d x9dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (x9dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(x9dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (x9dVar2 != null) {
            obj = Integer.valueOf(x9dVar2.b());
        }
        sb.append(obj);
        bm.f3(new mv6(this.c, t9dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(t9d t9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        bg4.b(sb.toString());
        try {
            bm.f3(new mv6(this, t9dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new pl7(this, t9dVar, i, (byte) 29));
        }
    }
}
