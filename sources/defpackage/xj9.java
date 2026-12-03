package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class xj9 implements Parcelable {
    public static final Parcelable.Creator<xj9> CREATOR = new k17((byte) 18);
    public yo5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            yo5 yo5Var = this.a;
            if (yo5Var == null) {
                yo5Var = new wj9(this);
                this.a = yo5Var;
            }
            parcel.writeStrongBinder(yo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
