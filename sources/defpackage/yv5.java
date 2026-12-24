package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class yv5 extends c4 {
    public static final Parcelable.Creator<yv5> CREATOR = new m41((byte) 22);
    public final Bundle a;

    public yv5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.b(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
