package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yte extends c4 {
    public static final Parcelable.Creator<yte> CREATOR = new uhe((byte) 17);
    public final int a;
    public final n8e b;

    public yte(int i, n8e n8eVar) {
        this.a = i;
        this.b = n8eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.s(parcel, r);
    }
}
