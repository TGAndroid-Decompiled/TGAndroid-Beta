package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class wbd extends c4 {
    public static final Parcelable.Creator<wbd> CREATOR = new k17((byte) 26);
    public final List a;

    public wbd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.h(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
