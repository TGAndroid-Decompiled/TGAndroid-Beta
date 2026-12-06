package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class y23 extends c4 {
    public static final Parcelable.Creator<y23> CREATOR = new k41((byte) 10);
    public final PendingIntent a;
    public final e33 b;

    public y23(PendingIntent pendingIntent, e33 e33Var) {
        this.a = pendingIntent;
        this.b = e33Var;
        if (pendingIntent == null && e33Var == null) {
            eg6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.k(parcel, 2, this.b, i);
        u6f.s(parcel, r);
    }
}
