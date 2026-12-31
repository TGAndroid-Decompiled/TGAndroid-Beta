package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x60 extends a70 {
    public static final Parcelable.Creator<x60> CREATOR = new avh((byte) 12);
    public final znh a;
    public final znh b;
    public final znh c;
    public final znh d;
    public final znh e;

    public x60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        znh o;
        z6i.h(bArr);
        znh o2 = znh.o(bArr.length, bArr);
        z6i.h(bArr2);
        znh o3 = znh.o(bArr2.length, bArr2);
        z6i.h(bArr3);
        znh o4 = znh.o(bArr3.length, bArr3);
        z6i.h(bArr4);
        znh o5 = znh.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = znh.o(bArr5.length, bArr5);
        }
        this.a = o2;
        this.b = o3;
        this.c = o4;
        this.d = o5;
        this.e = o;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", u2h.b(this.b.p()));
            jSONObject.put("authenticatorData", u2h.b(this.c.p()));
            jSONObject.put("signature", u2h.b(this.d.p()));
            znh znhVar = this.e;
            if (znhVar != null) {
                if (znhVar == null) {
                    p = null;
                } else {
                    p = znhVar.p();
                }
                jSONObject.put("userHandle", u2h.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            v8f.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x60) {
            x60 x60Var = (x60) obj;
            if (t5i.a(this.a, x60Var.a) && t5i.a(this.b, x60Var.b) && t5i.a(this.c, x60Var.c) && t5i.a(this.d, x60Var.d) && t5i.a(this.e, x60Var.e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        byte[] p;
        qqf qqfVar = new qqf(getClass().getSimpleName(), (byte) 12);
        fkh fkhVar = wkh.d;
        byte[] p2 = this.a.p();
        qqfVar.f(fkhVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        qqfVar.f(fkhVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        qqfVar.f(fkhVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        qqfVar.f(fkhVar.c(p5.length, p5), "signature");
        znh znhVar = this.e;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        if (p != null) {
            qqfVar.f(fkhVar.c(p.length, p), "userHandle");
        }
        return qqfVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a.p());
        o8i.c(parcel, 3, this.b.p());
        o8i.c(parcel, 4, this.c.p());
        o8i.c(parcel, 5, this.d.p());
        znh znhVar = this.e;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        o8i.c(parcel, 6, p);
        o8i.s(parcel, r);
    }
}
