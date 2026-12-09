package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yid extends c4 {
    public static final Parcelable.Creator<yid> CREATOR = new ind((byte) 16);
    public final String a;

    public yid(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yid)) {
            return false;
        }
        return bf1.d(this.a, ((yid) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
