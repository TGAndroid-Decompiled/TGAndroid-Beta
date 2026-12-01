package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xhc extends c4 {
    public static final Parcelable.Creator<xhc> CREATOR = new rjd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public xhc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xhc)) {
            return false;
        }
        xhc xhcVar = (xhc) obj;
        if (this.a != xhcVar.a || this.b != xhcVar.b || this.c != xhcVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
