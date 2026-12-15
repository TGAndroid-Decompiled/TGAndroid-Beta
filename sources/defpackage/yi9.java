package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class yi9 extends c4 {
    public static final Parcelable.Creator<yi9> CREATOR = new t37((byte) 17);
    public final Bundle a;
    public pt b;

    public yi9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.b(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
