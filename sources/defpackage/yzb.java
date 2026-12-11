package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yzb extends c4 {
    public static final Parcelable.Creator<yzb> CREATOR = new eve((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        long j = this.a;
        i7f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        i7f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        i7f.s(parcel, r);
    }
}
