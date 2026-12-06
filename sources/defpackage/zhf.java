package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class zhf extends c4 implements kl9 {
    public static final Parcelable.Creator<zhf> CREATOR = new fdf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.p(parcel, 2, this.b);
        u6f.m(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
