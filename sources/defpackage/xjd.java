package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xjd extends c4 {
    public static final Parcelable.Creator<xjd> CREATOR = new ujd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public xjd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xjd)) {
            return false;
        }
        xjd xjdVar = (xjd) obj;
        if (this.a == xjdVar.a && this.b == xjdVar.b && this.c == xjdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        x3f.s(parcel, r);
    }
}
