package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new eed((byte) 11);
    public final int a;
    public final mgd b;

    public zfd(int i, mgd mgdVar) {
        this.a = i;
        this.b = mgdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 2, this.b, i);
        u6f.s(parcel, r);
    }
}
