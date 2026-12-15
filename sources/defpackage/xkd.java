package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xkd extends c4 {
    public static final Parcelable.Creator<xkd> CREATOR = new dkd((byte) 11);
    public final long a;

    public xkd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xkd) || this.a != ((xkd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9f.s(parcel, r);
    }
}
