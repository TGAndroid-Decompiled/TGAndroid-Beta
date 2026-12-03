package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class xbd extends bbd {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            gbd.b(parcel);
            b((Bundle) gbd.a(parcel));
            return true;
        }
        return false;
    }

    public abstract void b(Bundle bundle);
}
