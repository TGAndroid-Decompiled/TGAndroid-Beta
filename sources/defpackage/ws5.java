package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ws5 extends c4 {
    public static final Parcelable.Creator<ws5> CREATOR = new e41((byte) 22);
    public final Bundle a;

    public ws5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.b(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
