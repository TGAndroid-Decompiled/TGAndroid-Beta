package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class zu9 implements Parcelable {
    public static final Parcelable.Creator<zu9> CREATOR = new ha7((byte) 18);
    public jx5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            jx5 jx5Var = this.a;
            if (jx5Var == null) {
                jx5Var = new yu9(this);
                this.a = jx5Var;
            }
            parcel.writeStrongBinder(jx5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
