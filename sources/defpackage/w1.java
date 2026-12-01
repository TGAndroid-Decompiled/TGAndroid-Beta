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
                qmb.g("superState must be null");
                return null;
            case 1:
                return new sc9(parcel, classLoader);
            case 2:
                return new r1a(parcel, classLoader);
            case 3:
                return new m2c(parcel, classLoader);
            default:
                return new gnc(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new sc9[i];
            case 2:
                return new r1a[i];
            case 3:
                return new m2c[i];
            default:
                return new gnc[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                qmb.g("superState must be null");
                return null;
            case 1:
                return new sc9(parcel, null);
            case 2:
                return new r1a(parcel, null);
            case 3:
                return new m2c(parcel, null);
            default:
                return new gnc(parcel, null);
        }
    }
}
