package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class z9g extends c4 {
    public static final Parcelable.Creator<z9g> CREATOR = new j8g((byte) 14);
    public final jaf a;
    public final long b;
    public final int c;
    public final String d;
    public final lye e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public z9g(jaf jafVar, long j, int i, String str, lye lyeVar, boolean z, int i2, int i3, String str2) {
        this.a = jafVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = lyeVar;
        this.f = z;
        this.h = i2;
        this.n = i3;
        this.r = str2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "UsageInfo[documentId=" + this.a + ", timestamp=" + this.b + ", usageType=" + this.c + ", status=" + this.n + "]";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.l(parcel, 4, this.d);
        umf.k(parcel, 5, this.e, i);
        umf.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        umf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        umf.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        umf.l(parcel, 9, this.r);
        umf.s(parcel, r);
    }
}
