package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zoe extends c4 {
    public static final Parcelable.Creator<zoe> CREATOR = new uhe((byte) 19);
    public final hbf[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public zoe(hbf[] hbfVarArr, String str, boolean z, Account account) {
        this.a = hbfVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zoe) {
            zoe zoeVar = (zoe) obj;
            if (o9f.a(this.b, zoeVar.b) && o9f.a(Boolean.valueOf(this.c), Boolean.valueOf(zoeVar.c)) && o9f.a(this.d, zoeVar.d) && Arrays.equals(this.a, zoeVar.a)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.o(parcel, 1, this.a, i);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.k(parcel, 4, this.d, i);
        ucf.s(parcel, r);
    }
}
