package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ymc extends c4 {
    public static final Parcelable.Creator<ymc> CREATOR = new tod((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public ymc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ymc)) {
            return false;
        }
        ymc ymcVar = (ymc) obj;
        if (this.a != ymcVar.a || this.b != ymcVar.b || this.c != ymcVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
