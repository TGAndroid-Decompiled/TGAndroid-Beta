package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z16 extends c4 {
    public static final Parcelable.Creator<z16> CREATOR = new xpe((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof z16)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        nlf.s(parcel, nlf.r(parcel, 20293));
    }
}
