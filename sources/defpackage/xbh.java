package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xbh extends c4 {
    public static final Parcelable.Creator<xbh> CREATOR = new u0h((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public xbh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        wwh.s(parcel, r);
    }
}
