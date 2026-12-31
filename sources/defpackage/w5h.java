package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w5h extends e4 {
    public static final Parcelable.Creator<w5h> CREATOR = new d3h((byte) 10);
    public final int a;
    public final boolean b;

    public w5h(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.s(parcel, r);
    }
}
