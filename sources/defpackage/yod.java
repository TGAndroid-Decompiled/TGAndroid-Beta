package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class yod extends wsd {
    public final byte r;
    public final ri9 s;
    public final Object t;

    public yod(ri9 ri9Var, int[] iArr) {
        super(ri9Var, true);
        this.r = (byte) 0;
        this.s = ri9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ri9 ri9Var = this.s;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                int[] iArr = (int[]) obj;
                iodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = iodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", iodVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                iodVar.n(l, jSONObject.toString());
                iodVar.s.a(l, o);
                return;
            case 1:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                mz6 mz6Var = (mz6) obj;
                iodVar2.getClass();
                MediaInfo mediaInfo = mz6Var.a;
                f07 f07Var = mz6Var.b;
                if (mediaInfo == null && f07Var == null) {
                    ei6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = mz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = mz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (f07Var != null) {
                        jSONObject2.put("queueData", f07Var.b());
                    }
                    jSONObject2.putOpt("autoplay", mz6Var.c);
                    long j = mz6Var.d;
                    if (j != -1) {
                        Pattern pattern = ef1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", mz6Var.e);
                    jSONObject2.putOpt("credentials", mz6Var.r);
                    jSONObject2.putOpt("credentialsType", mz6Var.s);
                    jSONObject2.putOpt("atvCredentials", mz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", mz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", mz6Var.n);
                    jSONObject2.put("requestId", mz6Var.y);
                } catch (JSONException e) {
                    zk6 zk6Var = mz6.E;
                    Log.e(zk6Var.a, zk6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = iodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                iodVar2.n(l2, jSONObject2.toString());
                iodVar2.j.a(l2, o2);
                return;
            default:
                iod iodVar3 = ri9Var.c;
                pod o3 = o();
                iodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = iodVar3.l();
                long j2 = ((s27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", iodVar3.p());
                    Pattern pattern2 = ef1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                iodVar3.n(l3, jSONObject3.toString());
                iodVar3.g = Long.valueOf(j2);
                iodVar3.m.a(l3, new bza(iodVar3, o3, false, (byte) 14));
                return;
        }
    }

    public yod(ri9 ri9Var, Object obj, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.s = ri9Var;
        this.t = obj;
    }
}
