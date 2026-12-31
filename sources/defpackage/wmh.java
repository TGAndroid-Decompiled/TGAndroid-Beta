package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wmh extends e4 {
    public static final Parcelable.Creator<wmh> CREATOR = new cch((byte) 14);
    public final int a;
    public final dsg b;

    public wmh(int i, dsg dsgVar) {
        this.a = i;
        this.b = dsgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
