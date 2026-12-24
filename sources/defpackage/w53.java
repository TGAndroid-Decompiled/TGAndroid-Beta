package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class w53 extends c4 {
    public static final Parcelable.Creator<w53> CREATOR = new g61((byte) 10);
    public final PendingIntent a;
    public final c63 b;

    public w53(PendingIntent pendingIntent, c63 c63Var) {
        this.a = pendingIntent;
        this.b = c63Var;
        if (pendingIntent == null && c63Var == null) {
            wo6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.k(parcel, 2, this.b, i);
        umf.s(parcel, r);
    }
}
