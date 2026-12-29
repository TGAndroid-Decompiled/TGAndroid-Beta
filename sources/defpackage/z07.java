package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class z07 extends c4 {
    public final MediaInfo a;
    public final r17 b;
    public final Boolean c;
    public final long d;
    public final double e;
    public final long[] f;
    public String h;
    public final JSONObject n;
    public final String r;
    public final String s;
    public final String w;
    public final String x;
    public final long y;
    public static final zl6 H = new zl6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<z07> CREATOR = new img((byte) 9);

    public z07(MediaInfo mediaInfo, r17 r17Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = r17Var;
        this.c = bool;
        this.d = j;
        this.e = d;
        this.f = jArr;
        this.n = jSONObject;
        this.r = str;
        this.s = str2;
        this.w = str3;
        this.x = str4;
        this.y = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z07)) {
            return false;
        }
        z07 z07Var = (z07) obj;
        if (x36.a(this.n, z07Var.n) && kxh.a(this.a, z07Var.a) && kxh.a(this.b, z07Var.b) && kxh.a(this.c, z07Var.c) && this.d == z07Var.d && this.e == z07Var.e && Arrays.equals(this.f, z07Var.f) && kxh.a(this.r, z07Var.r) && kxh.a(this.s, z07Var.s) && kxh.a(this.w, z07Var.w) && kxh.a(this.x, z07Var.x) && this.y == z07Var.y) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.n), this.r, this.s, this.w, this.x, Long.valueOf(this.y)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.n;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.h = jSONObject;
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.k(parcel, 3, this.b, i);
        n0i.a(parcel, 4, this.c);
        n0i.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        n0i.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        n0i.j(parcel, 7, this.f);
        n0i.l(parcel, 8, this.h);
        n0i.l(parcel, 9, this.r);
        n0i.l(parcel, 10, this.s);
        n0i.l(parcel, 11, this.w);
        n0i.l(parcel, 12, this.x);
        n0i.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        n0i.s(parcel, r);
    }
}
