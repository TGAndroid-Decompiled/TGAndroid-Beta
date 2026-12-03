package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class zkd extends yod {
    public final byte r;
    public final ff9 s;
    public final Object t;

    public zkd(ff9 ff9Var, int[] iArr) {
        super(ff9Var, true);
        this.r = (byte) 0;
        this.s = ff9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ff9 ff9Var = this.s;
        switch (b) {
            case 0:
                jkd jkdVar = ff9Var.c;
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
                jkd jkdVar2 = ff9Var.c;
                qkd o2 = o();
                ix6 ix6Var = (ix6) obj;
                jkdVar2.getClass();
                MediaInfo mediaInfo = ix6Var.a;
                by6 by6Var = ix6Var.b;
                if (mediaInfo == null && by6Var == null) {
                    pf6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = ix6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = ix6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (by6Var != null) {
                        jSONObject2.put("queueData", by6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", ix6Var.c);
                    long j = ix6Var.d;
                    if (j != -1) {
                        Pattern pattern = re1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", ix6Var.e);
                    jSONObject2.putOpt("credentials", ix6Var.r);
                    jSONObject2.putOpt("credentialsType", ix6Var.s);
                    jSONObject2.putOpt("atvCredentials", ix6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", ix6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", ix6Var.n);
                    jSONObject2.put("requestId", ix6Var.y);
                } catch (JSONException e) {
                    ki6 ki6Var = ix6.E;
                    Log.e(ki6Var.a, ki6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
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
                jkd jkdVar3 = ff9Var.c;
                qkd o3 = o();
                jkdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = jkdVar3.l();
                long j2 = ((p07) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", jkdVar3.p());
                    Pattern pattern2 = re1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                jkdVar3.n(l3, jSONObject3.toString());
                jkdVar3.g = Long.valueOf(j2);
                jkdVar3.m.a(l3, new qib(jkdVar3, o3, (byte) 13));
                return;
        }
    }

    public zkd(ff9 ff9Var, Object obj, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.s = ff9Var;
        this.t = obj;
    }
}
