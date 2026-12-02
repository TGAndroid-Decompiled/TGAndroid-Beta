package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class xj9 implements Parcelable {
    public static final Parcelable.Creator<xj9> CREATOR = new j17((byte) 18);
    public xo5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            xo5 xo5Var = this.a;
            if (xo5Var == null) {
                xo5Var = new wj9(this);
                this.a = xo5Var;
            }
            parcel.writeStrongBinder(xo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
