package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w81 implements Parcelable {
    public static final Parcelable.Creator<w81> CREATOR = new psf((byte) 15);
    public final fl a;

    public w81(fl flVar) {
        this.a = flVar;
    }

    public static w81 a(int i) {
        sz3[] values;
        zj9 zj9Var;
        if (i == -262) {
            zj9Var = zj9.RS1;
        } else {
            zj9[] values2 = zj9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    zj9 zj9Var2 = values2[i2];
                    if (zj9Var2.a == i) {
                        zj9Var = zj9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (sz3 sz3Var : sz3.values()) {
                        if (sz3Var.a == i) {
                            zj9Var = sz3Var;
                        }
                    }
                    throw new Exception(rl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new w81(zj9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof w81) && this.a.a() == ((w81) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return yz6.m("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
