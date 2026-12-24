package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zof extends c4 {
    public static final Parcelable.Creator<zof> CREATOR = new psf((byte) 0);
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

    public zof(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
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
        if (obj == null || zof.class != obj.getClass()) {
            return false;
        }
        zof zofVar = (zof) obj;
        if (this.a != zofVar.a || this.n != zofVar.n || this.r != zofVar.r || this.s != zofVar.s || this.w != zofVar.w || !this.b.equals(zofVar.b)) {
            return false;
        }
        String str = zofVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(zofVar.d) || !this.e.equals(zofVar.e) || !this.f.equals(zofVar.f)) {
            return false;
        }
        String str3 = zofVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = zofVar.x;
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
        int k = ax2.k((this.a + 31) * 31, 31, this.b);
        int i3 = 0;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int k2 = ax2.k(ax2.k(ax2.k((k + i) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i4 = (((((((((k2 + i2) * 31) + this.n) * 31) + this.r) * 31) + this.s) * 31) + this.w) * 31;
        String str3 = this.x;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i4 + i3;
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
        ax2.w(sb, this.r, ", categoryId=", this.s, ", categoryCount=");
        sb.append((int) this.w);
        sb.append(", packageName='");
        sb.append(this.x);
        sb.append("'}");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        umf.l(parcel, 3, str);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        umf.l(parcel, 8, str);
        umf.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        umf.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        umf.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        umf.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        umf.l(parcel, 13, this.x);
        umf.s(parcel, r);
    }
}
