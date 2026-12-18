package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class x43 extends c4 {
    public static final Parcelable.Creator<x43> CREATOR = new g51((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public x43(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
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
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.b(parcel, 2, this.b);
        hkf.b(parcel, 3, this.c);
        hkf.l(parcel, 4, this.d);
        hkf.l(parcel, 5, this.e);
        hkf.k(parcel, 6, this.f, i);
        hkf.s(parcel, r);
    }
}
