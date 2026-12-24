package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class x67 extends c4 {
    public final MediaInfo a;
    public final o77 b;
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
    public static final sr6 H = new sr6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<x67> CREATOR = new z8e((byte) 9);

    public x67(MediaInfo mediaInfo, o77 o77Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = o77Var;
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
        if (!(obj instanceof x67)) {
            return false;
        }
        x67 x67Var = (x67) obj;
        if (ba6.a(this.n, x67Var.n) && tjf.a(this.a, x67Var.a) && tjf.a(this.b, x67Var.b) && tjf.a(this.c, x67Var.c) && this.d == x67Var.d && this.e == x67Var.e && Arrays.equals(this.f, x67Var.f) && tjf.a(this.r, x67Var.r) && tjf.a(this.s, x67Var.s) && tjf.a(this.w, x67Var.w) && tjf.a(this.x, x67Var.x) && this.y == x67Var.y) {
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
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.k(parcel, 3, this.b, i);
        umf.a(parcel, 4, this.c);
        umf.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        umf.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        umf.j(parcel, 7, this.f);
        umf.l(parcel, 8, this.h);
        umf.l(parcel, 9, this.r);
        umf.l(parcel, 10, this.s);
        umf.l(parcel, 11, this.w);
        umf.l(parcel, 12, this.x);
        umf.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        umf.s(parcel, r);
    }
}
