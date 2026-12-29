package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class x23 extends c4 {
    public static final Parcelable.Creator<x23> CREATOR = new y41((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public x23(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = resultReceiver;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.b(parcel, 2, this.b);
        n0i.b(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.l(parcel, 5, this.e);
        n0i.k(parcel, 6, this.f, i);
        n0i.s(parcel, r);
    }
}
