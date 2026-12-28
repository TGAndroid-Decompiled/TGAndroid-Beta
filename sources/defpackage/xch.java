package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xch extends c4 {
    public static final Parcelable.Creator<xch> CREATOR = new u0h((byte) 17);
    public final int a;
    public final nrg b;

    public xch(int i, nrg nrgVar) {
        this.a = i;
        this.b = nrgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
