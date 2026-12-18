package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class yzd extends c4 {
    public static final Parcelable.Creator<yzd> CREATOR = new pzd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.b(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
