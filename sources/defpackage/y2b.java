package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class y2b extends c4 {
    public static final Parcelable.Creator<y2b> CREATOR = new sxd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.n(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
