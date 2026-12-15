package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wse extends c4 {
    public static final Parcelable.Creator<wse> CREATOR = new jee((byte) 27);
    public final int a;
    public final int b;

    public wse(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.s(parcel, r);
    }
}
