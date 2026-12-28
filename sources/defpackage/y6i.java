package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class y6i extends c4 implements km9 {
    public static final Parcelable.Creator<y6i> CREATOR = new d2i((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.p(parcel, 2, this.b);
        wwh.m(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
