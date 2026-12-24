package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xhe extends c4 {
    public static final Parcelable.Creator<xhe> CREATOR = new uhe((byte) 11);
    public final int a;

    public xhe(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.s(parcel, r);
    }
}
