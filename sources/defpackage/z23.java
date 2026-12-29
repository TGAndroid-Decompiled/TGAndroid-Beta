package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z23 extends c4 {
    public static final Parcelable.Creator<z23> CREATOR = new y41((byte) 12);
    public final String a;
    public final Bundle b;

    public z23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.b(parcel, 2, this.b);
        n0i.s(parcel, r);
    }
}
