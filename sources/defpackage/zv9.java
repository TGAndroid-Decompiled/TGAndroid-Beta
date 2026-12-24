package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class zv9 implements Parcelable {
    public static final Parcelable.Creator<zv9> CREATOR = new wa7((byte) 18);
    public nx5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            nx5 nx5Var = this.a;
            if (nx5Var == null) {
                nx5Var = new yv9(this);
                this.a = nx5Var;
            }
            parcel.writeStrongBinder(nx5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
