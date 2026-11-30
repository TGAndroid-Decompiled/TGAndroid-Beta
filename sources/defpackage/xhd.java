package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xhd extends c4 {
    public static final Parcelable.Creator<xhd> CREATOR = new zgd((byte) 7);
    public final String a;

    public xhd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xhd)) {
            return false;
        }
        return txe.a(this.a, ((xhd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
