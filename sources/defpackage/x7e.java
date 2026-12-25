package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class x7e {
    public static final int a = 0;

    static {
        x7e.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
