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
                wtb.i("superState must be null");
                return null;
            case 1:
                return new ha9(parcel, classLoader);
            case 2:
                return new hz9(parcel, classLoader);
            case 3:
                return new yzb(parcel, classLoader);
            default:
                return new vkc(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ha9[i];
            case 2:
                return new hz9[i];
            case 3:
                return new yzb[i];
            default:
                return new vkc[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                wtb.i("superState must be null");
                return null;
            case 1:
                return new ha9(parcel, null);
            case 2:
                return new hz9(parcel, null);
            case 3:
                return new yzb(parcel, null);
            default:
                return new vkc(parcel, null);
        }
    }
}
