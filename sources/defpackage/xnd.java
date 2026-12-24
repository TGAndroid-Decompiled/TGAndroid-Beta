package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xnd extends c4 {
    public static final Parcelable.Creator<xnd> CREATOR = new psd((byte) 13);
    public final String a;

    public xnd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.s(parcel, r);
    }
}
