package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class w9e extends c4 {
    public static final Parcelable.Creator<w9e> CREATOR = new z8e((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final e4e e;
    public final String f;
    public final Bundle h;

    public w9e(String str, String str2, String str3, String str4, e4e e4eVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = e4eVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = w9e.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new RuntimeException(sb.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionImpl { { actionType: '");
        sb.append(this.a);
        sb.append("' } { objectName: '");
        sb.append(this.b);
        sb.append("' } { objectUrl: '");
        sb.append(this.c);
        sb.append("' } ");
        String str = this.d;
        if (str != null) {
            j19.A("{ objectSameAs: '", str, "' } ", sb);
        }
        e4e e4eVar = this.e;
        if (e4eVar != null) {
            sb.append("{ metadata: '");
            sb.append(e4eVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            j19.A("{ actionStatus: '", str2, "' } ", sb);
        }
        Bundle bundle = this.h;
        if (!bundle.isEmpty()) {
            sb.append("{ ");
            sb.append(bundle);
            sb.append(" } ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.l(parcel, 4, this.d);
        umf.k(parcel, 5, this.e, i);
        umf.l(parcel, 6, this.f);
        umf.b(parcel, 7, this.h);
        umf.s(parcel, r);
    }
}
