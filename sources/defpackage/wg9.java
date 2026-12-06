package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class wg9 extends c4 {
    public static final Parcelable.Creator<wg9> CREATOR = new a27((byte) 17);
    public final Bundle a;
    public ht b;

    public wg9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
