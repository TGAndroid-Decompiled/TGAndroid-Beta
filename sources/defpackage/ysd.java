package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ysd extends c4 {
    public static final Parcelable.Creator<ysd> CREATOR = new psd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.b(parcel, 3, this.b);
        vcf.s(parcel, r);
    }
}
