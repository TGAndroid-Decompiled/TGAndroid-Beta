package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wv5 extends c4 {
    public static final Parcelable.Creator<wv5> CREATOR = new xde((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof wv5)) {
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
