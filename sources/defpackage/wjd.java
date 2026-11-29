package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class wjd extends old {
    public final byte r;
    public final double s;
    public final nc9 t;

    public wjd(nc9 nc9Var, double d, byte b) {
        super(nc9Var, false);
        this.r = b;
        this.t = nc9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        nc9 nc9Var = this.t;
        switch (b) {
            case 0:
                ahd ahdVar = nc9Var.c;
                hhd o = o();
                ahdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = ahdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", ahdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    ahdVar.n(l, jSONObject.toString());
                    ahdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                ahd ahdVar2 = nc9Var.c;
                hhd o2 = o();
                if (ahdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = ahdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        hze.i(ahdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", ahdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    ahdVar2.n(l2, jSONObject3.toString());
                    ahdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
