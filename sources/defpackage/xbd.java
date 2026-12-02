package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class xbd extends c4 {
    public static final Parcelable.Creator<xbd> CREATOR = new j17((byte) 26);
    public final List a;

    public xbd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.h(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
