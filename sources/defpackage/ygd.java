package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ygd extends c4 {
    public static final Parcelable.Creator<ygd> CREATOR = new egd((byte) 11);
    public final long a;

    public ygd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ygd) || this.a != ((ygd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        w4f.s(parcel, r);
    }
}
