package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zt5 extends c4 {
    public static final Parcelable.Creator<zt5> CREATOR = new tbe((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof zt5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        u6f.s(parcel, u6f.r(parcel, 20293));
    }
}
