package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z7e extends c4 {
    public static final Parcelable.Creator<z7e> CREATOR = new a1e((byte) 27);
    public final int a;
    public final ike b;

    public z7e(int i, ike ikeVar) {
        this.a = i;
        this.b = ikeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
