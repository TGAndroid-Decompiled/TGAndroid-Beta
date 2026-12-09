package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class ydf implements Parcelable.Creator {
    public final byte a;

    public ydf(byte b) {
        this.a = b;
    }

    public static void a(iz4 iz4Var, Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = iz4Var.a;
        r7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = iz4Var.b;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = iz4Var.c;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        r7f.l(parcel, 4, iz4Var.d);
        r7f.f(parcel, 5, iz4Var.e);
        r7f.o(parcel, 6, iz4Var.f, i);
        r7f.b(parcel, 7, iz4Var.h);
        r7f.k(parcel, 8, iz4Var.n, i);
        r7f.o(parcel, 10, iz4Var.r, i);
        r7f.o(parcel, 11, iz4Var.s, i);
        boolean z = iz4Var.w;
        r7f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = iz4Var.x;
        r7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = iz4Var.y;
        r7f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        r7f.l(parcel, 15, iz4Var.E);
        r7f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ydf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iaf[i];
            case 1:
                return new iz4[i];
            case 2:
                return new m60[i];
            case 3:
                return new kaf[i];
            case 4:
                return new wdf[i];
            case 5:
                return new fg0[i];
            case 6:
                return new sdf[i];
            case 7:
                return new we1[i];
            case 8:
                return new qw5[i];
            case 9:
                return new d2d[i];
            case 10:
                return new zjf[i];
            case 11:
                return new ekf[i];
            case 12:
                return new sif[i];
            case 13:
                return new wif[i];
            case 14:
                return new xif[i];
            case 15:
                return new c71[i];
            case 16:
                return new ez5[i];
            case 17:
                return new bnf[i];
            case 18:
                return new cnf[i];
            case 19:
                return new hnf[i];
            case 20:
                return new fo6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new apf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new sqf[i];
            case 25:
                return new tqf[i];
            case 26:
                return new mqf[i];
            case 27:
                return new atf[i];
            case 28:
                return new mtf[i];
            default:
                return new otf[i];
        }
    }
}
