package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zv5 extends c4 {
    public static final Parcelable.Creator<zv5> CREATOR = new hee((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof zv5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        m9f.s(parcel, m9f.r(parcel, 20293));
    }
}
