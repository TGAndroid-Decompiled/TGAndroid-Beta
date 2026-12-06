package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ymd extends c4 {
    public static final Parcelable.Creator<ymd> CREATOR = new pmd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.b(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
