package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class y40 extends c4 {
    public static final Parcelable.Creator<y40> CREATOR = new opd((byte) 7);
    public final ugc a;
    public final d8e b;
    public final z40 c;
    public final rle d;
    public final String e;

    public y40(ugc ugcVar, d8e d8eVar, z40 z40Var, rle rleVar, String str) {
        this.a = ugcVar;
        this.b = d8eVar;
        this.c = z40Var;
        this.d = rleVar;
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
            ugc ugcVar = this.a;
            if (ugcVar != null) {
                jSONObject.put("uvm", ugcVar.b());
            }
            rle rleVar = this.d;
            if (rleVar != null) {
                jSONObject.put("prf", rleVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            fhc.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y40)) {
            return false;
        }
        y40 y40Var = (y40) obj;
        if (!nze.a(this.a, y40Var.a) || !nze.a(this.b, y40Var.b) || !nze.a(this.c, y40Var.c) || !nze.a(this.d, y40Var.d) || !nze.a(this.e, y40Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return uv6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.k(parcel, 2, this.b, i);
        u2f.k(parcel, 3, this.c, i);
        u2f.k(parcel, 4, this.d, i);
        u2f.l(parcel, 5, this.e);
        u2f.s(parcel, r);
    }
}
