package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class w74 extends c4 {
    public static final Parcelable.Creator<w74> CREATOR = new h31((byte) 17);
    public final Bundle a;

    public w74(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.b(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
