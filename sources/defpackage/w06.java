package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w06 extends c4 {
    public static final Parcelable.Creator<w06> CREATOR = new roe((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof w06)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        hkf.s(parcel, hkf.r(parcel, 20293));
    }
}
