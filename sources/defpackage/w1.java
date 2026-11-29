package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w1 implements Parcelable.ClassLoaderCreator {
    public final byte a;

    public w1(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return x1.b;
                }
                okb.g("superState must be null");
                return null;
            case 1:
                return new ra9(parcel, classLoader);
            case 2:
                return new qz9(parcel, classLoader);
            case 3:
                return new i0c(parcel, classLoader);
            default:
                return new glc(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ra9[i];
            case 2:
                return new qz9[i];
            case 3:
                return new i0c[i];
            default:
                return new glc[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                okb.g("superState must be null");
                return null;
            case 1:
                return new ra9(parcel, null);
            case 2:
                return new qz9(parcel, null);
            case 3:
                return new i0c(parcel, null);
            default:
                return new glc(parcel, null);
        }
    }
}
