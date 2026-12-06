package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ymc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final zi6 d = new zi6("VideoInfo", null);
    public static final Parcelable.Creator<ymc> CREATOR = new u2e((byte) 9);

    public ymc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ymc)) {
            return false;
        }
        ymc ymcVar = (ymc) obj;
        if (this.b == ymcVar.b && this.a == ymcVar.a && this.c == ymcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
