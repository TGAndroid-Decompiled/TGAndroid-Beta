package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class vyd extends f6e {
    public final byte r;
    public final lr9 s;

    public vyd(lr9 lr9Var) {
        super(lr9Var, true);
        this.r = (byte) 4;
        this.s = lr9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        lr9 lr9Var = this.s;
        switch (b) {
            case 0:
                s1e s1eVar = lr9Var.c;
                z1e o = o();
                s1eVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = s1eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    td7 td7Var = s1eVar.f;
                    if (td7Var != null) {
                        jSONObject.put("mediaSessionId", td7Var.b);
                    }
                } catch (JSONException unused) {
                }
                s1eVar.n(l, jSONObject.toString());
                s1eVar.p.a(l, o);
                return;
            case 1:
                lr9Var.c.a(o(), -1, null);
                return;
            case 2:
                lr9Var.c.a(o(), 1, null);
                return;
            case 3:
                lr9Var.c.a(o(), 0, 2);
                return;
            case 4:
                s1e s1eVar2 = lr9Var.c;
                z1e o2 = o();
                s1eVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = s1eVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", s1eVar2.p());
                } catch (JSONException unused2) {
                }
                s1eVar2.n(l2, jSONObject2.toString());
                s1eVar2.r.a(l2, o2);
                return;
            case 5:
                s1e s1eVar3 = lr9Var.c;
                z1e o3 = o();
                s1eVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = s1eVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", s1eVar3.p());
                } catch (JSONException unused3) {
                }
                s1eVar3.n(l3, jSONObject3.toString());
                s1eVar3.k.a(l3, o3);
                return;
            default:
                s1e s1eVar4 = lr9Var.c;
                z1e o4 = o();
                s1eVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = s1eVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", s1eVar4.p());
                } catch (JSONException unused4) {
                }
                s1eVar4.n(l4, jSONObject4.toString());
                s1eVar4.l.a(l4, o4);
                return;
        }
    }

    public vyd(lr9 lr9Var, byte b) {
        super(lr9Var, false);
        this.r = b;
        this.s = lr9Var;
    }
}
