package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x50 extends a60 {
    public static final Parcelable.Creator<x50> CREATOR = new zse((byte) 12);
    public final yle a;
    public final yle b;
    public final yle c;
    public final yle d;
    public final yle e;

    public x50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        yle o;
        v2f.h(bArr);
        yle o2 = yle.o(bArr.length, bArr);
        v2f.h(bArr2);
        yle o3 = yle.o(bArr2.length, bArr2);
        v2f.h(bArr3);
        yle o4 = yle.o(bArr3.length, bArr3);
        v2f.h(bArr4);
        yle o5 = yle.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = yle.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", lzd.b(this.b.p()));
            jSONObject.put("authenticatorData", lzd.b(this.c.p()));
            jSONObject.put("signature", lzd.b(this.d.p()));
            yle yleVar = this.e;
            if (yleVar != null) {
                if (yleVar == null) {
                    p = null;
                } else {
                    p = yleVar.p();
                }
                jSONObject.put("userHandle", lzd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            rkc.f("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x50) {
            x50 x50Var = (x50) obj;
            if (q1f.a(this.a, x50Var.a) && q1f.a(this.b, x50Var.b) && q1f.a(this.c, x50Var.c) && q1f.a(this.d, x50Var.d) && q1f.a(this.e, x50Var.e)) {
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
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        die dieVar = uie.d;
        byte[] p2 = this.a.p();
        ys9Var.B(dieVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        ys9Var.B(dieVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        ys9Var.B(dieVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        ys9Var.B(dieVar.c(p5.length, p5), "signature");
        yle yleVar = this.e;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        if (p != null) {
            ys9Var.B(dieVar.c(p.length, p), "userHandle");
        }
        return ys9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a.p());
        w4f.c(parcel, 3, this.b.p());
        w4f.c(parcel, 4, this.c.p());
        w4f.c(parcel, 5, this.d.p());
        yle yleVar = this.e;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        w4f.c(parcel, 6, p);
        w4f.s(parcel, r);
    }
}
