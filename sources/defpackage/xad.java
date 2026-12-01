package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class xad extends dad {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            iad.b(parcel);
            b((Bundle) iad.a(parcel));
            return true;
        }
        return false;
    }

    public abstract void b(Bundle bundle);
}
