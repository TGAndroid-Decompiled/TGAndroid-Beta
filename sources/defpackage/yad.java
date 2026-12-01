package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class yad extends c4 {
    public static final Parcelable.Creator<yad> CREATOR = new p07((byte) 26);
    public final List a;

    public yad(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.h(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
