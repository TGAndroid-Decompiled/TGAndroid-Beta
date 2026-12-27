package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class x73 extends c4 {
    public static final Parcelable.Creator<x73> CREATOR = new a61((byte) 14);
    public final Bundle a;

    public x73(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.b(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
