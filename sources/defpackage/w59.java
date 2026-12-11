package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class w59 extends c4 {
    public static final Parcelable.Creator<w59> CREATOR = new jid((byte) 23);
    public final z59 a;
    public final c69 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final m60 h;
    public final Integer n;
    public final j2c r;
    public final mz s;
    public final f60 w;
    public final String x;
    public final ResultReceiver y;

    public w59(z59 z59Var, c69 c69Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, m60 m60Var, Integer num, j2c j2cVar, String str, f60 f60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                w59 b = b(new JSONObject(str2));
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
        f5f.h(z59Var);
        this.a = z59Var;
        f5f.h(c69Var);
        this.b = c69Var;
        f5f.h(bArr);
        this.c = bArr;
        f5f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = m60Var;
        this.n = num;
        this.r = j2cVar;
        if (str != null) {
            try {
                this.s = mz.a(str);
            } catch (lz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = f60Var;
        this.x = null;
    }

    public static defpackage.w59 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.b(org.json.JSONObject):w59");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w59) {
            w59 w59Var = (w59) obj;
            ArrayList arrayList = w59Var.f;
            ArrayList arrayList2 = w59Var.d;
            if (d4f.a(this.a, w59Var.a) && d4f.a(this.b, w59Var.b) && Arrays.equals(this.c, w59Var.c) && d4f.a(this.e, w59Var.e)) {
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
                    if (d4f.a(this.h, w59Var.h) && d4f.a(this.n, w59Var.n) && d4f.a(this.r, w59Var.r) && d4f.a(this.s, w59Var.s) && d4f.a(this.w, w59Var.w) && d4f.a(this.x, w59Var.x)) {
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
        String b = q1e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = gwb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        xz6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.k(parcel, 3, this.b, i);
        i7f.c(parcel, 4, this.c);
        i7f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            i7f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        i7f.p(parcel, 7, this.f);
        i7f.k(parcel, 8, this.h, i);
        i7f.i(parcel, 9, this.n);
        i7f.k(parcel, 10, this.r, i);
        mz mzVar = this.s;
        if (mzVar == null) {
            str = null;
        } else {
            str = mzVar.a;
        }
        i7f.l(parcel, 11, str);
        i7f.k(parcel, 12, this.w, i);
        i7f.l(parcel, 13, this.x);
        i7f.k(parcel, 14, this.y, i);
        i7f.s(parcel, r);
    }

    public w59(String str) {
        try {
            w59 b = b(new JSONObject(str));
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
