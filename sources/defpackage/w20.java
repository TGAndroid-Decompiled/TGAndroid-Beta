package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class w20 implements yof {
    public long a;
    public Object b;
    public Object c;

    public w20(File file, long j, byte[] bArr) {
        byte[] bArr2;
        this.b = file;
        this.a = j;
        if (bArr == null) {
            bArr2 = null;
        } else {
            bArr2 = (byte[]) bArr.clone();
        }
        this.c = bArr2;
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static w20 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new w20(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new w20(0L, str, (Object) null);
    }

    public final x20 a() {
        Object obj;
        boolean z;
        if (!((exb) this.b).p() && (obj = this.c) != null) {
            if (((exb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            y1f.f(z);
        }
        return new x20(this);
    }

    @Override
    public final px zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = eff.TYPE_THIN;
        nxd nxdVar = new nxd((byte) 11);
        nxdVar.d = ((fxe) this.b).e.a();
        nxdVar.b = (vff) this.c;
        nxdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new ulf(nxdVar);
        return new px((df4) obj, 0);
    }

    public w20() {
        this.a = 0L;
        this.b = exb.a;
        this.c = null;
    }

    public w20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
