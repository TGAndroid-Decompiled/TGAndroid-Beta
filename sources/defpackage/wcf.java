package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class wcf extends c4 implements ch9 {
    public static final Parcelable.Creator<wcf> CREATOR = new c8f((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.p(parcel, 2, this.b);
        m1f.m(parcel, 3, this.c);
        m1f.s(parcel, r);
    }
}
