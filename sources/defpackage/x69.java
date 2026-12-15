package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x69 extends c4 {
    public static final Parcelable.Creator<x69> CREATOR = new dkd((byte) 23);
    public final a79 a;
    public final d79 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final n60 h;
    public final Integer n;
    public final b4c r;
    public final nz s;
    public final g60 w;
    public final String x;
    public final ResultReceiver y;

    public x69(a79 a79Var, d79 d79Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, n60 n60Var, Integer num, b4c b4cVar, String str, g60 g60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                x69 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        z6f.h(a79Var);
        this.a = a79Var;
        z6f.h(d79Var);
        this.b = d79Var;
        z6f.h(bArr);
        this.c = bArr;
        z6f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = n60Var;
        this.n = num;
        this.r = b4cVar;
        if (str != null) {
            try {
                this.s = nz.a(str);
            } catch (mz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = g60Var;
        this.x = null;
    }

    public static defpackage.x69 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.b(org.json.JSONObject):x69");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x69) {
            x69 x69Var = (x69) obj;
            ArrayList arrayList = x69Var.f;
            ArrayList arrayList2 = x69Var.d;
            if (x5f.a(this.a, x69Var.a) && x5f.a(this.b, x69Var.b) && Arrays.equals(this.c, x69Var.c) && x5f.a(this.e, x69Var.e)) {
                ArrayList arrayList3 = this.d;
                if (arrayList3.containsAll(arrayList2) && arrayList2.containsAll(arrayList3)) {
                    ArrayList arrayList4 = this.f;
                    if (arrayList4 == null) {
                        if (arrayList != null) {
                            return false;
                        }
                    } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
                        return false;
                    }
                    if (x5f.a(this.h, x69Var.h) && x5f.a(this.n, x69Var.n) && x5f.a(this.r, x69Var.r) && x5f.a(this.s, x69Var.s) && x5f.a(this.w, x69Var.w) && x5f.a(this.x, x69Var.x)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = i3e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = c4c.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        a37.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.k(parcel, 3, this.b, i);
        c9f.c(parcel, 4, this.c);
        c9f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            c9f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        c9f.p(parcel, 7, this.f);
        c9f.k(parcel, 8, this.h, i);
        c9f.i(parcel, 9, this.n);
        c9f.k(parcel, 10, this.r, i);
        nz nzVar = this.s;
        if (nzVar == null) {
            str = null;
        } else {
            str = nzVar.a;
        }
        c9f.l(parcel, 11, str);
        c9f.k(parcel, 12, this.w, i);
        c9f.l(parcel, 13, this.x);
        c9f.k(parcel, 14, this.y, i);
        c9f.s(parcel, r);
    }

    public x69(String str) {
        try {
            x69 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
