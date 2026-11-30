package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class y40 extends c4 {
    public static final Parcelable.Creator<y40> CREATOR = new wnd((byte) 7);
    public final nfc a;
    public final j6e b;
    public final z40 c;
    public final yje d;
    public final String e;

    public y40(nfc nfcVar, j6e j6eVar, z40 z40Var, yje yjeVar, String str) {
        this.a = nfcVar;
        this.b = j6eVar;
        this.c = z40Var;
        this.d = yjeVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            z40 z40Var = this.c;
            if (z40Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", z40Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            nfc nfcVar = this.a;
            if (nfcVar != null) {
                jSONObject.put("uvm", nfcVar.b());
            }
            yje yjeVar = this.d;
            if (yjeVar != null) {
                jSONObject.put("prf", yjeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            wtb.j("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y40)) {
            return false;
        }
        y40 y40Var = (y40) obj;
        if (!txe.a(this.a, y40Var.a) || !txe.a(this.b, y40Var.b) || !txe.a(this.c, y40Var.c) || !txe.a(this.d, y40Var.d) || !txe.a(this.e, y40Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return me4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.k(parcel, 2, this.b, i);
        a1f.k(parcel, 3, this.c, i);
        a1f.k(parcel, 4, this.d, i);
        a1f.l(parcel, 5, this.e);
        a1f.s(parcel, r);
    }
}
