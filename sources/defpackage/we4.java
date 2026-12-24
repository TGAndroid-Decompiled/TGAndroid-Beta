package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class we4 extends c4 {
    public static final Parcelable.Creator<we4> CREATOR = new g61((byte) 17);
    public final Bundle a;

    public we4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.b(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
