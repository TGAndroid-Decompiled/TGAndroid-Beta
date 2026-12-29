package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class zei extends c4 {
    public static final Parcelable.Creator<zei> CREATOR = new w5i((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.m(parcel, 1, this.a);
        n0i.g(parcel, 2, this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.c(parcel, 4, this.d);
        n0i.s(parcel, r);
    }
}
