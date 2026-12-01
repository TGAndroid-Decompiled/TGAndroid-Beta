package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new ffd((byte) 11);
    public final long a;

    public zfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zfd) || this.a != ((zfd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        y3f.s(parcel, r);
    }
}
