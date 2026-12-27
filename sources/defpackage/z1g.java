package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z1g extends c4 {
    public static final Parcelable.Creator<z1g> CREATOR = new n1g((byte) 1);
    public final int a;
    public final int b;

    public z1g(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
