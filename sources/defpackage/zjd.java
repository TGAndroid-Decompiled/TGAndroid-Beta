package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class zjd extends ynd {
    public final byte r;
    public final oe9 s;
    public final Object t;

    public zjd(oe9 oe9Var, int[] iArr) {
        super(oe9Var, true);
        this.r = (byte) 0;
        this.s = oe9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        oe9 oe9Var = this.s;
        switch (b) {
            case 0:
                jjd jjdVar = oe9Var.c;
                qjd o = o();
                int[] iArr = (int[]) obj;
                jjdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = jjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", jjdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                jjdVar.n(l, jSONObject.toString());
                jjdVar.s.a(l, o);
                return;
            case 1:
                jjd jjdVar2 = oe9Var.c;
                qjd o2 = o();
                ow6 ow6Var = (ow6) obj;
                jjdVar2.getClass();
                MediaInfo mediaInfo = ow6Var.a;
                ix6 ix6Var = ow6Var.b;
                if (mediaInfo == null && ix6Var == null) {
                    ue6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = ow6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = ow6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (ix6Var != null) {
                        jSONObject2.put("queueData", ix6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", ow6Var.c);
                    long j = ow6Var.d;
                    if (j != -1) {
                        Pattern pattern = ee1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", ow6Var.e);
                    jSONObject2.putOpt("credentials", ow6Var.r);
                    jSONObject2.putOpt("credentialsType", ow6Var.s);
                    jSONObject2.putOpt("atvCredentials", ow6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", ow6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", ow6Var.n);
                    jSONObject2.put("requestId", ow6Var.y);
                } catch (JSONException e) {
                    ph6 ph6Var = ow6.E;
                    Log.e(ph6Var.a, ph6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = jjdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                jjdVar2.n(l2, jSONObject2.toString());
                jjdVar2.j.a(l2, o2);
                return;
            default:
                jjd jjdVar3 = oe9Var.c;
                qjd o3 = o();
                jjdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = jjdVar3.l();
                long j2 = ((wz6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", jjdVar3.p());
                    Pattern pattern2 = ee1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                jjdVar3.n(l3, jSONObject3.toString());
                jjdVar3.g = Long.valueOf(j2);
                jjdVar3.m.a(l3, new pob(jjdVar3, o3, (byte) 10));
                return;
        }
    }

    public zjd(oe9 oe9Var, Object obj, byte b) {
        super(oe9Var, false);
        this.r = b;
        this.s = oe9Var;
        this.t = obj;
    }
}
