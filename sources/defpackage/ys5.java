package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ys5 extends e4 {
    public static final Parcelable.Creator<ys5> CREATOR = new cch((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof ys5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        o8i.s(parcel, o8i.r(parcel, 20293));
    }
}
