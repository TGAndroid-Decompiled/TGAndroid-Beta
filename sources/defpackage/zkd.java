package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class zkd extends yod {
    public final byte r;
    public final ef9 s;
    public final Object t;

    public zkd(ef9 ef9Var, int[] iArr) {
        super(ef9Var, true);
        this.r = (byte) 0;
        this.s = ef9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ef9 ef9Var = this.s;
        switch (b) {
            case 0:
                jkd jkdVar = ef9Var.c;
                qkd o = o();
                int[] iArr = (int[]) obj;
                jkdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = jkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", jkdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                jkdVar.n(l, jSONObject.toString());
                jkdVar.s.a(l, o);
                return;
            case 1:
                jkd jkdVar2 = ef9Var.c;
                qkd o2 = o();
                gx6 gx6Var = (gx6) obj;
                jkdVar2.getClass();
                MediaInfo mediaInfo = gx6Var.a;
                zx6 zx6Var = gx6Var.b;
                if (mediaInfo == null && zx6Var == null) {
                    nf6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = gx6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = gx6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (zx6Var != null) {
                        jSONObject2.put("queueData", zx6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", gx6Var.c);
                    long j = gx6Var.d;
                    if (j != -1) {
                        Pattern pattern = qe1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", gx6Var.e);
                    jSONObject2.putOpt("credentials", gx6Var.r);
                    jSONObject2.putOpt("credentialsType", gx6Var.s);
                    jSONObject2.putOpt("atvCredentials", gx6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", gx6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", gx6Var.n);
                    jSONObject2.put("requestId", gx6Var.y);
                } catch (JSONException e) {
                    ii6 ii6Var = gx6.E;
                    Log.e(ii6Var.a, ii6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = jkdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                jkdVar2.n(l2, jSONObject2.toString());
                jkdVar2.j.a(l2, o2);
                return;
            default:
                jkd jkdVar3 = ef9Var.c;
                qkd o3 = o();
                jkdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = jkdVar3.l();
                long j2 = ((o07) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", jkdVar3.p());
                    Pattern pattern2 = qe1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                jkdVar3.n(l3, jSONObject3.toString());
                jkdVar3.g = Long.valueOf(j2);
                jkdVar3.m.a(l3, new pib(jkdVar3, o3, (byte) 13));
                return;
        }
    }

    public zkd(ef9 ef9Var, Object obj, byte b) {
        super(ef9Var, false);
        this.r = b;
        this.s = ef9Var;
        this.t = obj;
    }
}
