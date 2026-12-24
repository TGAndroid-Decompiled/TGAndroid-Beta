package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class yld extends c4 implements cp9 {
    public static final Parcelable.Creator<yld> CREATOR = new fkd((byte) 10);
    public final ArrayList a;
    public final String b;

    public yld(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.n(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.s(parcel, r);
    }
}
