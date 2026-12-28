package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z7h extends c4 {
    public static final Parcelable.Creator<z7h> CREATOR = new u0h((byte) 19);
    public final guh[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public z7h(guh[] guhVarArr, String str, boolean z, Account account) {
        this.a = guhVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z7h) {
            z7h z7hVar = (z7h) obj;
            if (tth.a(this.b, z7hVar.b) && tth.a(Boolean.valueOf(this.c), Boolean.valueOf(z7hVar.c)) && tth.a(this.d, z7hVar.d) && Arrays.equals(this.a, z7hVar.a)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.o(parcel, 1, this.a, i);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.k(parcel, 4, this.d, i);
        wwh.s(parcel, r);
    }
}
