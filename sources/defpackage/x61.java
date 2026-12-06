package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x61 implements Parcelable {
    public static final Parcelable.Creator<x61> CREATOR = new fdf((byte) 15);
    public final yj a;

    public x61(yj yjVar) {
        this.a = yjVar;
    }

    public static x61 a(int i) {
        ev3[] values;
        h99 h99Var;
        if (i == -262) {
            h99Var = h99.RS1;
        } else {
            h99[] values2 = h99.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    h99 h99Var2 = values2[i2];
                    if (h99Var2.a == i) {
                        h99Var = h99Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (ev3 ev3Var : ev3.values()) {
                        if (ev3Var.a == i) {
                            h99Var = ev3Var;
                        }
                    }
                    throw new Exception(xg4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new x61(h99Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof x61) && this.a.a() == ((x61) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return xg4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
