package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zih extends c4 {
    public static final Parcelable.Creator<zih> CREATOR = new o4h((byte) 27);
    public final int a;
    public final int b;

    public zih(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
