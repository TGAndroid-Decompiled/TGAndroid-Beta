package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zwd extends c4 {
    public static final Parcelable.Creator<zwd> CREATOR = new evd((byte) 18);
    public final String a;

    public zwd(String str) {
        mif.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zwd)) {
            return false;
        }
        return this.a.equals(((zwd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
