package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wod extends c4 {
    public static final Parcelable.Creator<wod> CREATOR = new tod((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public wod(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wod)) {
            return false;
        }
        wod wodVar = (wod) obj;
        if (this.a == wodVar.a && this.b == wodVar.b && this.c == wodVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        c9f.s(parcel, r);
    }
}
