package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x49 extends c4 {
    public static final Parcelable.Creator<x49> CREATOR = new yhd((byte) 23);
    public final a59 a;
    public final d59 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final h60 h;
    public final Integer n;
    public final v1c r;
    public final iz s;
    public final a60 w;
    public final String x;
    public final ResultReceiver y;

    public x49(a59 a59Var, d59 d59Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, h60 h60Var, Integer num, v1c v1cVar, String str, a60 a60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                x49 b = b(new JSONObject(str2));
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
        r4f.h(a59Var);
        this.a = a59Var;
        r4f.h(d59Var);
        this.b = d59Var;
        r4f.h(bArr);
        this.c = bArr;
        r4f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = h60Var;
        this.n = num;
        this.r = v1cVar;
        if (str != null) {
            try {
                this.s = iz.a(str);
            } catch (hz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = a60Var;
        this.x = null;
    }

    public static defpackage.x49 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x49.b(org.json.JSONObject):x49");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x49) {
            x49 x49Var = (x49) obj;
            ArrayList arrayList = x49Var.f;
            ArrayList arrayList2 = x49Var.d;
            if (o3f.a(this.a, x49Var.a) && o3f.a(this.b, x49Var.b) && Arrays.equals(this.c, x49Var.c) && o3f.a(this.e, x49Var.e)) {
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
                    if (o3f.a(this.h, x49Var.h) && o3f.a(this.n, x49Var.n) && o3f.a(this.r, x49Var.r) && o3f.a(this.s, x49Var.s) && o3f.a(this.w, x49Var.w) && o3f.a(this.x, x49Var.x)) {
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
        String b = e1e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = pvb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ez6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.k(parcel, 3, this.b, i);
        u6f.c(parcel, 4, this.c);
        u6f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            u6f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        u6f.p(parcel, 7, this.f);
        u6f.k(parcel, 8, this.h, i);
        u6f.i(parcel, 9, this.n);
        u6f.k(parcel, 10, this.r, i);
        iz izVar = this.s;
        if (izVar == null) {
            str = null;
        } else {
            str = izVar.a;
        }
        u6f.l(parcel, 11, str);
        u6f.k(parcel, 12, this.w, i);
        u6f.l(parcel, 13, this.x);
        u6f.k(parcel, 14, this.y, i);
        u6f.s(parcel, r);
    }

    public x49(String str) {
        try {
            x49 b = b(new JSONObject(str));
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
