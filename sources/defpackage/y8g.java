package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class y8g extends c4 implements do9 {
    public static final Parcelable.Creator<y8g> CREATOR = new f7g((byte) 10);
    public final ArrayList a;
    public final String b;

    public y8g(String str, ArrayList arrayList) {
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
        int r = n0i.r(parcel, 20293);
        n0i.n(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.s(parcel, r);
    }
}
