package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z9f extends c4 {
    public static final Parcelable.Creator<z9f> CREATOR = new qdf((byte) 0);
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final byte n;
    public final byte r;
    public final byte s;
    public final byte w;
    public final String x;

    public z9f(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.n = b;
        this.r = b2;
        this.s = b3;
        this.w = b4;
        this.x = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z9f.class != obj.getClass()) {
            return false;
        }
        z9f z9fVar = (z9f) obj;
        if (this.a != z9fVar.a || this.n != z9fVar.n || this.r != z9fVar.r || this.s != z9fVar.s || this.w != z9fVar.w || !this.b.equals(z9fVar.b)) {
            return false;
        }
        String str = z9fVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(z9fVar.d) || !this.e.equals(z9fVar.e) || !this.f.equals(z9fVar.f)) {
            return false;
        }
        String str3 = z9fVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = z9fVar.x;
        String str6 = this.x;
        if (str6 != null) {
            return str6.equals(str5);
        }
        if (str5 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = ku2.i((this.a + 31) * 31, 31, this.b);
        int i4 = 0;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = ku2.i(ku2.i(ku2.i((i3 + i) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (((((((((i5 + i2) * 31) + this.n) * 31) + this.r) * 31) + this.s) * 31) + this.w) * 31;
        String str3 = this.x;
        if (str3 != null) {
            i4 = str3.hashCode();
        }
        return i6 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AncsNotificationParcelable{, id=");
        sb.append(this.a);
        sb.append(", appId='");
        sb.append(this.b);
        sb.append("', dateTime='");
        sb.append(this.c);
        sb.append("', eventId=");
        sb.append((int) this.n);
        sb.append(", eventFlags=");
        ku2.v(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        i7f.l(parcel, 3, str);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.l(parcel, 6, this.e);
        i7f.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        i7f.l(parcel, 8, str);
        i7f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        i7f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        i7f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        i7f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        i7f.l(parcel, 13, this.x);
        i7f.s(parcel, r);
    }
}
