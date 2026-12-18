package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w71 implements Parcelable {
    public static final Parcelable.Creator<w71> CREATOR = new cqf((byte) 15);
    public final fk a;

    public w71(fk fkVar) {
        this.a = fkVar;
    }

    public static w71 a(int i) {
        ky3[] values;
        fi9 fi9Var;
        if (i == -262) {
            fi9Var = fi9.RS1;
        } else {
            fi9[] values2 = fi9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    fi9 fi9Var2 = values2[i2];
                    if (fi9Var2.a == i) {
                        fi9Var = fi9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (ky3 ky3Var : ky3.values()) {
                        if (ky3Var.a == i) {
                            fi9Var = ky3Var;
                        }
                    }
                    throw new Exception(nk4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new w71(fi9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof w71) && this.a.a() == ((w71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ny6.m("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
