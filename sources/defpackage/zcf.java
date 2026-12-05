package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class zcf implements Parcelable.Creator {
    public final byte a;

    public zcf(byte b) {
        this.a = b;
    }

    public static void a(yy4 yy4Var, Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = yy4Var.a;
        q6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yy4Var.b;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yy4Var.c;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        q6f.l(parcel, 4, yy4Var.d);
        q6f.f(parcel, 5, yy4Var.e);
        q6f.o(parcel, 6, yy4Var.f, i);
        q6f.b(parcel, 7, yy4Var.h);
        q6f.k(parcel, 8, yy4Var.n, i);
        q6f.o(parcel, 10, yy4Var.r, i);
        q6f.o(parcel, 11, yy4Var.s, i);
        boolean z = yy4Var.w;
        q6f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yy4Var.x;
        q6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yy4Var.y;
        q6f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q6f.l(parcel, 15, yy4Var.E);
        q6f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zcf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j9f[i];
            case 1:
                return new yy4[i];
            case 2:
                return new c60[i];
            case 3:
                return new l9f[i];
            case 4:
                return new xcf[i];
            case 5:
                return new vf0[i];
            case 6:
                return new tcf[i];
            case 7:
                return new me1[i];
            case 8:
                return new hv5[i];
            case 9:
                return new d1d[i];
            case 10:
                return new ajf[i];
            case 11:
                return new fjf[i];
            case 12:
                return new thf[i];
            case 13:
                return new xhf[i];
            case 14:
                return new yhf[i];
            case 15:
                return new s61[i];
            case 16:
                return new ux5[i];
            case 17:
                return new cmf[i];
            case 18:
                return new dmf[i];
            case 19:
                return new imf[i];
            case 20:
                return new um6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new bof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new tpf[i];
            case 25:
                return new upf[i];
            case 26:
                return new npf[i];
            case 27:
                return new bsf[i];
            case 28:
                return new nsf[i];
            default:
                return new psf[i];
        }
    }
}
