package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class znd extends c4 {
    public static final Parcelable.Creator<znd> CREATOR = new bnd((byte) 7);
    public final String a;

    public znd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof znd)) {
            return false;
        }
        return d4f.a(this.a, ((znd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
