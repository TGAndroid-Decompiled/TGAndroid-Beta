package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yhe extends c4 {
    public static final Parcelable.Creator<yhe> CREATOR = new klf((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public yhe(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yhe)) {
            return false;
        }
        yhe yheVar = (yhe) obj;
        if (this.a != yheVar.a || this.b != yheVar.b || this.c != yheVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
