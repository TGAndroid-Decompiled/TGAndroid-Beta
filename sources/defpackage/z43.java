package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z43 extends c4 {
    public static final Parcelable.Creator<z43> CREATOR = new g51((byte) 12);
    public final String a;
    public final Bundle b;

    public z43(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.b(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
