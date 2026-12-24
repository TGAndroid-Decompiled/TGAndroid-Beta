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
                cub.b("superState must be null");
                return null;
            case 1:
                return new wi9(parcel, classLoader);
            case 2:
                return new s7a(parcel, classLoader);
            case 3:
                return new jac(parcel, classLoader);
            default:
                return new xvc(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new wi9[i];
            case 2:
                return new s7a[i];
            case 3:
                return new jac[i];
            default:
                return new xvc[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                cub.b("superState must be null");
                return null;
            case 1:
                return new wi9(parcel, null);
            case 2:
                return new s7a(parcel, null);
            case 3:
                return new jac(parcel, null);
            default:
                return new xvc(parcel, null);
        }
    }
}
