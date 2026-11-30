package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class y74 extends c4 {
    public static final Parcelable.Creator<y74> CREATOR = new h31((byte) 17);
    public final Bundle a;

    public y74(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.b(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
