package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class wwb extends c4 {
    public static final Parcelable.Creator<wwb> CREATOR = new fkd((byte) 0);
    public final int a;
    public List b;

    public wwb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.p(parcel, 2, this.b);
        vcf.s(parcel, r);
    }
}
