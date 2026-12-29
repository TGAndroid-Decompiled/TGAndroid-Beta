package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class whg extends mjg {
    public final byte r;
    public final double s;
    public final sj9 t;

    public whg(sj9 sj9Var, double d, byte b) {
        super(sj9Var, false);
        this.r = b;
        this.t = sj9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        sj9 sj9Var = this.t;
        switch (b) {
            case 0:
                bfg bfgVar = sj9Var.c;
                ifg o = o();
                bfgVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = bfgVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", bfgVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    bfgVar.n(l, jSONObject.toString());
                    bfgVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                bfg bfgVar2 = sj9Var.c;
                ifg o2 = o();
                if (bfgVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = bfgVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        ryh.i(bfgVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", bfgVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    bfgVar2.n(l2, jSONObject3.toString());
                    bfgVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
