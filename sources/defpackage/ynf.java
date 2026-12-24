package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class ynf extends c4 implements cp9 {
    public static final Parcelable.Creator<ynf> CREATOR = new ejf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.p(parcel, 2, this.b);
        ucf.m(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
