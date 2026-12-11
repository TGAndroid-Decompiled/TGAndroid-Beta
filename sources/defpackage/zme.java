package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zme extends c4 {
    public static final Parcelable.Creator<zme> CREATOR = new fce((byte) 14);
    public final int a;
    public final fsd b;

    public zme(int i, fsd fsdVar) {
        this.a = i;
        this.b = fsdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
