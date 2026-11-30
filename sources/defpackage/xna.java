package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class xna extends c4 {
    public static final Parcelable.Creator<xna> CREATOR = new bed((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.n(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
