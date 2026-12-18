package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xvd extends c4 {
    public static final Parcelable.Creator<xvd> CREATOR = new evd((byte) 11);
    public final long a;

    public xvd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xvd) || this.a != ((xvd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        hkf.s(parcel, r);
    }
}
