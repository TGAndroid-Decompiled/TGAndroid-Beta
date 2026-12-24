package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class z4f extends c4 {
    public static final Parcelable.Creator<z4f> CREATOR = new faf((byte) 4);
    public final boolean a;
    public final e3f b;

    public z4f(boolean z, e3f e3fVar) {
        this.a = z;
        this.b = e3fVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            e3f e3fVar = this.b;
            if (e3fVar == null) {
                p = null;
            } else {
                p = e3fVar.p();
            }
            if (p != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(p, 32), 11));
                if (p.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(p, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            w5c.i("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z4f) {
            z4f z4fVar = (z4f) obj;
            if (this.a == z4fVar.a && tjf.a(this.b, z4fVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    public final String toString() {
        return yz6.m("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        e3f e3fVar = this.b;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        umf.c(parcel, 2, p);
        umf.s(parcel, r);
    }
}
