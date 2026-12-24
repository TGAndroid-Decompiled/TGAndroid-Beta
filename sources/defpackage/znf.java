package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class znf extends c4 implements cp9 {
    public static final Parcelable.Creator<znf> CREATOR = new fjf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.p(parcel, 2, this.b);
        vcf.m(parcel, 3, this.c);
        vcf.s(parcel, r);
    }
}
