package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zoe extends c4 {
    public static final Parcelable.Creator<zoe> CREATOR = new uhe((byte) 19);
    public final ibf[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public zoe(ibf[] ibfVarArr, String str, boolean z, Account account) {
        this.a = ibfVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zoe) {
            zoe zoeVar = (zoe) obj;
            if (p9f.a(this.b, zoeVar.b) && p9f.a(Boolean.valueOf(this.c), Boolean.valueOf(zoeVar.c)) && p9f.a(this.d, zoeVar.d) && Arrays.equals(this.a, zoeVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.o(parcel, 1, this.a, i);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.k(parcel, 4, this.d, i);
        vcf.s(parcel, r);
    }
}
