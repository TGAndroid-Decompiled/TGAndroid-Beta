package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w1c extends c4 {
    public static final Parcelable.Creator<w1c> CREATOR = new hxe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        long j = this.a;
        m9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        m9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        m9f.s(parcel, r);
    }
}
