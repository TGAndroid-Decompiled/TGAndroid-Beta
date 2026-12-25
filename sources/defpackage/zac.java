package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zac extends c4 {
    public static final Parcelable.Creator<zac> CREATOR = new w8f((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        long j = this.a;
        nlf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        nlf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        nlf.s(parcel, r);
    }
}
