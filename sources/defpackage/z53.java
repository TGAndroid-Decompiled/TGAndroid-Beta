package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z53 extends c4 {
    public static final Parcelable.Creator<z53> CREATOR = new p41((byte) 14);
    public final Bundle a;

    public z53(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.b(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
