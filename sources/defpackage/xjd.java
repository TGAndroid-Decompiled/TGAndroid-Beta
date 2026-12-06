package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xjd extends c4 {
    public static final Parcelable.Creator<xjd> CREATOR = new yhd((byte) 18);
    public final String a;

    public xjd(String str) {
        r4f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xjd)) {
            return false;
        }
        return this.a.equals(((xjd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
