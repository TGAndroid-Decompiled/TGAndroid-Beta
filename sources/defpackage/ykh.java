package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class ykh extends c4 {
    public static final Parcelable.Creator<ykh> CREATOR = new vbh((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.m(parcel, 1, this.a);
        g6h.g(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.c(parcel, 4, this.d);
        g6h.s(parcel, r);
    }
}
