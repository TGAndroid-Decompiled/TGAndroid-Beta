package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xv5 extends c4 {
    public static final Parcelable.Creator<xv5> CREATOR = new xde((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof xv5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        c9f.s(parcel, c9f.r(parcel, 20293));
    }
}
