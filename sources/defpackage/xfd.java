package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class xfd extends c4 implements kl9 {
    public static final Parcelable.Creator<xfd> CREATOR = new eed((byte) 10);
    public final ArrayList a;
    public final String b;

    public xfd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.n(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
