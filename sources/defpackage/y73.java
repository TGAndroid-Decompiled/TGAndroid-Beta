package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y73 extends c4 {
    public static final Parcelable.Creator<y73> CREATOR = new klf((byte) 0);
    public final String a;
    public final String b;

    public y73(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y73)) {
            return false;
        }
        y73 y73Var = (y73) obj;
        if (a3h.a(this.a, y73Var.a) && a3h.a(this.b, y73Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
