package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xpd extends c4 {
    public static final Parcelable.Creator<xpd> CREATOR = new ynd((byte) 18);
    public final String a;

    public xpd(String str) {
        saf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xpd)) {
            return false;
        }
        return this.a.equals(((xpd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
