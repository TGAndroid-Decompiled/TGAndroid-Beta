package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x89 extends c4 {
    public static final Parcelable.Creator<x89> CREATOR = new ynd((byte) 23);
    public final a99 a;
    public final d99 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final n60 h;
    public final Integer n;
    public final c7c r;
    public final nz s;
    public final g60 w;
    public final String x;
    public final ResultReceiver y;

    public x89(a99 a99Var, d99 d99Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, n60 n60Var, Integer num, c7c c7cVar, String str, g60 g60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                x89 b = b(new JSONObject(str2));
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
        raf.h(a99Var);
        this.a = a99Var;
        raf.h(d99Var);
        this.b = d99Var;
        raf.h(bArr);
        this.c = bArr;
        raf.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = n60Var;
        this.n = num;
        this.r = c7cVar;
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

    public static defpackage.x89 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x89.b(org.json.JSONObject):x89");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x89) {
            x89 x89Var = (x89) obj;
            ArrayList arrayList = x89Var.f;
            ArrayList arrayList2 = x89Var.d;
            if (o9f.a(this.a, x89Var.a) && o9f.a(this.b, x89Var.b) && Arrays.equals(this.c, x89Var.c) && o9f.a(this.e, x89Var.e)) {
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
                    if (o9f.a(this.h, x89Var.h) && o9f.a(this.n, x89Var.n) && o9f.a(this.r, x89Var.r) && o9f.a(this.s, x89Var.s) && o9f.a(this.w, x89Var.w) && o9f.a(this.x, x89Var.x)) {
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
        String b = e7e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = m0c.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        j47.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        ucf.k(parcel, 3, this.b, i);
        ucf.c(parcel, 4, this.c);
        ucf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            ucf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        ucf.p(parcel, 7, this.f);
        ucf.k(parcel, 8, this.h, i);
        ucf.i(parcel, 9, this.n);
        ucf.k(parcel, 10, this.r, i);
        nz nzVar = this.s;
        if (nzVar == null) {
            str = null;
        } else {
            str = nzVar.a;
        }
        ucf.l(parcel, 11, str);
        ucf.k(parcel, 12, this.w, i);
        ucf.l(parcel, 13, this.x);
        ucf.k(parcel, 14, this.y, i);
        ucf.s(parcel, r);
    }

    public x89(String str) {
        try {
            x89 b = b(new JSONObject(str));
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
