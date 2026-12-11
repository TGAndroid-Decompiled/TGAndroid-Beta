package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class zha extends c4 {
    public static final Parcelable.Creator<zha> CREATOR = new g3e((byte) 4);
    public final ry6 a;
    public String b;
    public final JSONObject c;

    public zha(ry6 ry6Var, JSONObject jSONObject) {
        this.a = ry6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zha)) {
            return false;
        }
        zha zhaVar = (zha) obj;
        if (!o26.a(this.c, zhaVar.c)) {
            return false;
        }
        return d4f.a(this.a, zhaVar.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.b = jSONObject;
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
