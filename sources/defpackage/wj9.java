package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class wj9 implements Parcelable {
    public static final Parcelable.Creator<wj9> CREATOR = new i17((byte) 18);
    public wo5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            wo5 wo5Var = this.a;
            if (wo5Var == null) {
                wo5Var = new vj9(this);
                this.a = wo5Var;
            }
            parcel.writeStrongBinder(wo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
