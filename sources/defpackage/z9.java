package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
public final class z9 extends c4 {
    public static final Parcelable.Creator<z9> CREATOR = new had((byte) 27);
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final String n;
    public final String r;
    public final long s;
    public final String w;
    public final bhc x;
    public final JSONObject y;

    public z9(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, long j2, String str9, bhc bhcVar) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = str8;
        this.s = j2;
        this.w = str9;
        this.x = bhcVar;
        if (!TextUtils.isEmpty(str6)) {
            try {
                this.y = new JSONObject(str6);
                return;
            } catch (JSONException e) {
                Locale locale = Locale.ROOT;
                String message = e.getMessage();
                Log.w("AdBreakClipInfo", "Error creating AdBreakClipInfo: " + message);
                this.h = null;
                this.y = new JSONObject();
                return;
            }
        }
        this.y = new JSONObject();
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            long j = this.c;
            Pattern pattern = sd1.a;
            jSONObject.put("duration", j / 1000.0d);
            long j2 = this.s;
            if (j2 != -1) {
                jSONObject.put("whenSkippable", j2 / 1000.0d);
            }
            String str = this.n;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.e;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.b;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.d;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.r;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.w;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            bhc bhcVar = this.x;
            if (bhcVar != null) {
                jSONObject.put("vastAdsRequest", bhcVar.b());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        if (sd1.d(this.a, z9Var.a) && sd1.d(this.b, z9Var.b) && this.c == z9Var.c && sd1.d(this.d, z9Var.d) && sd1.d(this.e, z9Var.e) && sd1.d(this.f, z9Var.f) && sd1.d(this.h, z9Var.h) && sd1.d(this.n, z9Var.n) && sd1.d(this.r, z9Var.r) && this.s == z9Var.s && sd1.d(this.w, z9Var.w) && sd1.d(this.x, z9Var.x)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Long.valueOf(this.c), this.d, this.e, this.f, this.h, this.n, this.r, Long.valueOf(this.s), this.w, this.x});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.n);
        u2f.l(parcel, 10, this.r);
        u2f.q(parcel, 11, 8);
        parcel.writeLong(this.s);
        u2f.l(parcel, 12, this.w);
        u2f.k(parcel, 13, this.x, i);
        u2f.s(parcel, r);
    }
}
