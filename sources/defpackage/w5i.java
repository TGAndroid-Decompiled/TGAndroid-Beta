package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class w5i implements Parcelable.Creator {
    public final byte a;

    public w5i(byte b) {
        this.a = b;
    }

    public static void a(z05 z05Var, Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = z05Var.a;
        n0i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = z05Var.b;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = z05Var.c;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i4);
        n0i.l(parcel, 4, z05Var.d);
        n0i.f(parcel, 5, z05Var.e);
        n0i.o(parcel, 6, z05Var.f, i);
        n0i.b(parcel, 7, z05Var.h);
        n0i.k(parcel, 8, z05Var.n, i);
        n0i.o(parcel, 10, z05Var.r, i);
        n0i.o(parcel, 11, z05Var.s, i);
        boolean z = z05Var.w;
        n0i.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = z05Var.x;
        n0i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = z05Var.y;
        n0i.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        n0i.l(parcel, 15, z05Var.H);
        n0i.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5i.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g2i[i];
            case 1:
                return new z05[i];
            case 2:
                return new g70[i];
            case 3:
                return new j2i[i];
            case 4:
                return new u5i[i];
            case 5:
                return new wg0[i];
            case 6:
                return new q5i[i];
            case 7:
                return new cf1[i];
            case 8:
                return new ey5[i];
            case 9:
                return new muf[i];
            case 10:
                return new ybi[i];
            case 11:
                return new dci[i];
            case 12:
                return new rai[i];
            case 13:
                return new vai[i];
            case 14:
                return new wai[i];
            case 15:
                return new n71[i];
            case 16:
                return new p06[i];
            case 17:
                return new zei[i];
            case 18:
                return new afi[i];
            case 19:
                return new gfi[i];
            case 20:
                return new bq6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new zgi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new rii[i];
            case 25:
                return new sii[i];
            case 26:
                return new lii[i];
            case 27:
                return new zki[i];
            case 28:
                return new lli[i];
            default:
                return new nli[i];
        }
    }
}
