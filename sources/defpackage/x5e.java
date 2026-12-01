package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x5e extends c4 {
    public static final Parcelable.Creator<x5e> CREATOR = new zzd((byte) 24);
    public final int a;
    public final szd b;

    public x5e(int i, szd szdVar) {
        this.a = i;
        this.b = szdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
