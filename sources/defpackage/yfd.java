package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yfd extends c4 {
    public static final Parcelable.Creator<yfd> CREATOR = new efd((byte) 11);
    public final long a;

    public yfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yfd) || this.a != ((yfd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        x3f.s(parcel, r);
    }
}
