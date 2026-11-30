package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class wg9 implements Parcelable {
    public static final Parcelable.Creator<wg9> CREATOR = new qy6((byte) 18);
    public bm5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            bm5 bm5Var = this.a;
            if (bm5Var == null) {
                bm5Var = new vg9(this);
                this.a = bm5Var;
            }
            parcel.writeStrongBinder(bm5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
