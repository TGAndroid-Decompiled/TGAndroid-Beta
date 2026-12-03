package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xkd extends c4 {
    public static final Parcelable.Creator<xkd> CREATOR = new ukd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public xkd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xkd)) {
            return false;
        }
        xkd xkdVar = (xkd) obj;
        if (this.a == xkdVar.a && this.b == xkdVar.b && this.c == xkdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        v4f.s(parcel, r);
    }
}
