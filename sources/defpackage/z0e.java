package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class z0e extends w4e {
    public final byte r;
    public final lq9 s;
    public final Object t;

    public z0e(lq9 lq9Var, int[] iArr) {
        super(lq9Var, true);
        this.r = (byte) 0;
        this.s = lq9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        lq9 lq9Var = this.s;
        switch (b) {
            case 0:
                j0e j0eVar = lq9Var.c;
                q0e o = o();
                int[] iArr = (int[]) obj;
                j0eVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = j0eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", j0eVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                j0eVar.n(l, jSONObject.toString());
                j0eVar.s.a(l, o);
                return;
            case 1:
                j0e j0eVar2 = lq9Var.c;
                q0e o2 = o();
                i67 i67Var = (i67) obj;
                j0eVar2.getClass();
                MediaInfo mediaInfo = i67Var.a;
                z67 z67Var = i67Var.b;
                if (mediaInfo == null && z67Var == null) {
                    to6.k("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = i67Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = i67Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (z67Var != null) {
                        jSONObject2.put("queueData", z67Var.b());
                    }
                    jSONObject2.putOpt("autoplay", i67Var.c);
                    long j = i67Var.d;
                    if (j != -1) {
                        Pattern pattern = tg1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", i67Var.e);
                    jSONObject2.putOpt("credentials", i67Var.r);
                    jSONObject2.putOpt("credentialsType", i67Var.s);
                    jSONObject2.putOpt("atvCredentials", i67Var.w);
                    jSONObject2.putOpt("atvCredentialsType", i67Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", i67Var.n);
                    jSONObject2.put("requestId", i67Var.y);
                } catch (JSONException e) {
                    pr6 pr6Var = i67.H;
                    Log.e(pr6Var.a, pr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = j0eVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                j0eVar2.n(l2, jSONObject2.toString());
                j0eVar2.j.a(l2, o2);
                return;
            default:
                j0e j0eVar3 = lq9Var.c;
                q0e o3 = o();
                j0eVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = j0eVar3.l();
                long j2 = ((n97) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", j0eVar3.p());
                    Pattern pattern2 = tg1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                j0eVar3.n(l3, jSONObject3.toString());
                j0eVar3.g = Long.valueOf(j2);
                j0eVar3.m.a(l3, new t7b(j0eVar3, o3, false, (byte) 15));
                return;
        }
    }

    public z0e(lq9 lq9Var, Object obj, byte b) {
        super(lq9Var, false);
        this.r = b;
        this.s = lq9Var;
        this.t = obj;
    }
}
