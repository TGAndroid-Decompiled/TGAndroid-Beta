package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yog extends c4 {
    public static final Parcelable.Creator<yog> CREATOR = new mag((byte) 27);
    public final int a;
    public final int b;

    public yog(int i, int i2) {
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
