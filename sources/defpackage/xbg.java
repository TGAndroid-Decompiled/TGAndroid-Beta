package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class xbg extends sfg {
    public final byte r;
    public final ai9 s;
    public final Object t;

    public xbg(ai9 ai9Var, int[] iArr) {
        super(ai9Var, true);
        this.r = (byte) 0;
        this.s = ai9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ai9 ai9Var = this.s;
        switch (b) {
            case 0:
                hbg hbgVar = ai9Var.c;
                obg o = o();
                int[] iArr = (int[]) obj;
                hbgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = hbgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", hbgVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                hbgVar.n(l, jSONObject.toString());
                hbgVar.s.a(l, o);
                return;
            case 1:
                hbg hbgVar2 = ai9Var.c;
                obg o2 = o();
                sz6 sz6Var = (sz6) obj;
                hbgVar2.getClass();
                MediaInfo mediaInfo = sz6Var.a;
                k07 k07Var = sz6Var.b;
                if (mediaInfo == null && k07Var == null) {
                    ji6.l("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = sz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = sz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (k07Var != null) {
                        jSONObject2.put("queueData", k07Var.b());
                    }
                    jSONObject2.putOpt("autoplay", sz6Var.c);
                    long j = sz6Var.d;
                    if (j != -1) {
                        Pattern pattern = gf1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", sz6Var.e);
                    jSONObject2.putOpt("credentials", sz6Var.r);
                    jSONObject2.putOpt("credentialsType", sz6Var.s);
                    jSONObject2.putOpt("atvCredentials", sz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", sz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", sz6Var.n);
                    jSONObject2.put("requestId", sz6Var.y);
                } catch (JSONException e) {
                    el6 el6Var = sz6.H;
                    Log.e(el6Var.a, el6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = hbgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                hbgVar2.n(l2, jSONObject2.toString());
                hbgVar2.j.a(l2, o2);
                return;
            default:
                hbg hbgVar3 = ai9Var.c;
                obg o3 = o();
                hbgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = hbgVar3.l();
                long j2 = ((x27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", hbgVar3.p());
                    Pattern pattern2 = gf1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                hbgVar3.n(l3, jSONObject3.toString());
                hbgVar3.g = Long.valueOf(j2);
                hbgVar3.m.a(l3, new cj9(hbgVar3, o3, (byte) 22));
                return;
        }
    }

    public xbg(ai9 ai9Var, Object obj, byte b) {
        super(ai9Var, false);
        this.r = b;
        this.s = ai9Var;
        this.t = obj;
    }
}
