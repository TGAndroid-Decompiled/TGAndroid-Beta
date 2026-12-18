package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class zl8 extends c4 {
    public static final Parcelable.Creator<zl8> CREATOR = new k97((byte) 8);
    public final PendingIntent a;

    public zl8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.s(parcel, r);
    }
}
