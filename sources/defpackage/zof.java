package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class zof extends c4 {
    public static final Parcelable.Creator<zof> CREATOR = new wff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.m(parcel, 1, this.a);
        q9f.g(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.c(parcel, 4, this.d);
        q9f.s(parcel, r);
    }
}
