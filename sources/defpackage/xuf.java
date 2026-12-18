package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class xuf extends c4 implements eu9 {
    public static final Parcelable.Creator<xuf> CREATOR = new cqf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.p(parcel, 2, this.b);
        hkf.m(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
