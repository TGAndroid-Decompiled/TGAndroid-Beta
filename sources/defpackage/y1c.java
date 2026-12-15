package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y1c extends c4 {
    public static final Parcelable.Creator<y1c> CREATOR = new jxe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        long j = this.a;
        o9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        o9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        o9f.s(parcel, r);
    }
}
