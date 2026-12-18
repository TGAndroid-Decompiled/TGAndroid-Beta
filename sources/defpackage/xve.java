package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xve extends c4 {
    public static final Parcelable.Creator<xve> CREATOR = new roe((byte) 19);
    public final gif[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public xve(gif[] gifVarArr, String str, boolean z, Account account) {
        this.a = gifVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xve) {
            xve xveVar = (xve) obj;
            if (ghf.a(this.b, xveVar.b) && ghf.a(Boolean.valueOf(this.c), Boolean.valueOf(xveVar.c)) && ghf.a(this.d, xveVar.d) && Arrays.equals(this.a, xveVar.a)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.o(parcel, 1, this.a, i);
        hkf.l(parcel, 2, this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.k(parcel, 4, this.d, i);
        hkf.s(parcel, r);
    }
}
