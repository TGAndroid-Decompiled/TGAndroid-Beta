package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ykd extends c4 {
    public static final Parcelable.Creator<ykd> CREATOR = new vkd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ykd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykd)) {
            return false;
        }
        ykd ykdVar = (ykd) obj;
        if (this.a == ykdVar.a && this.b == ykdVar.b && this.c == ykdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        w4f.s(parcel, r);
    }
}
