package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class yje extends c4 {
    public static final Parcelable.Creator<yje> CREATOR = new fpe((byte) 4);
    public final boolean a;
    public final die b;

    public yje(boolean z, die dieVar) {
        this.a = z;
        this.b = dieVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            die dieVar = this.b;
            if (dieVar == null) {
                p = null;
            } else {
                p = dieVar.p();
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
            wtb.j("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yje) {
            yje yjeVar = (yje) obj;
            if (this.a == yjeVar.a && txe.a(this.b, yjeVar.b)) {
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
        return me4.y("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        die dieVar = this.b;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        a1f.c(parcel, 2, p);
        a1f.s(parcel, r);
    }
}
