package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class wid extends umd {
    public final byte r;
    public final kd9 s;
    public final Object t;

    public wid(kd9 kd9Var, int[] iArr) {
        super(kd9Var, true);
        this.r = (byte) 0;
        this.s = kd9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        kd9 kd9Var = this.s;
        switch (b) {
            case 0:
                gid gidVar = kd9Var.c;
                nid o = o();
                int[] iArr = (int[]) obj;
                gidVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = gidVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", gidVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                gidVar.n(l, jSONObject.toString());
                gidVar.s.a(l, o);
                return;
            case 1:
                gid gidVar2 = kd9Var.c;
                nid o2 = o();
                qv6 qv6Var = (qv6) obj;
                gidVar2.getClass();
                MediaInfo mediaInfo = qv6Var.a;
                kw6 kw6Var = qv6Var.b;
                if (mediaInfo == null && kw6Var == null) {
                    wd6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = qv6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = qv6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (kw6Var != null) {
                        jSONObject2.put("queueData", kw6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", qv6Var.c);
                    long j = qv6Var.d;
                    if (j != -1) {
                        Pattern pattern = sd1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", qv6Var.e);
                    jSONObject2.putOpt("credentials", qv6Var.r);
                    jSONObject2.putOpt("credentialsType", qv6Var.s);
                    jSONObject2.putOpt("atvCredentials", qv6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", qv6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", qv6Var.n);
                    jSONObject2.put("requestId", qv6Var.y);
                } catch (JSONException e) {
                    rg6 rg6Var = qv6.E;
                    Log.e(rg6Var.a, rg6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = gidVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                gidVar2.n(l2, jSONObject2.toString());
                gidVar2.j.a(l2, o2);
                return;
            default:
                gid gidVar3 = kd9Var.c;
                nid o3 = o();
                gidVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = gidVar3.l();
                long j2 = ((xy6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", gidVar3.p());
                    Pattern pattern2 = sd1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                gidVar3.n(l3, jSONObject3.toString());
                gidVar3.g = Long.valueOf(j2);
                gidVar3.m.a(l3, new ylc(gidVar3, o3, (byte) 8));
                return;
        }
    }

    public wid(kd9 kd9Var, Object obj, byte b) {
        super(kd9Var, false);
        this.r = b;
        this.s = kd9Var;
        this.t = obj;
    }
}
