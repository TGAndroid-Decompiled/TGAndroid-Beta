package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wue extends c4 {
    public static final Parcelable.Creator<wue> CREATOR = new uhe((byte) 18);
    public final int a;

    public wue(int i) {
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
