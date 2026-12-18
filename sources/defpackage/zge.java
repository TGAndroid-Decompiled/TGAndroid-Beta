package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zge extends c4 {
    public static final Parcelable.Creator<zge> CREATOR = new rfe((byte) 3);
    public final int a;
    public final wyd b;

    public zge(int i, wyd wydVar) {
        this.a = i;
        this.b = wydVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
