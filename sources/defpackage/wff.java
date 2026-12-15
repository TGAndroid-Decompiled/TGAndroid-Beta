package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class wff implements Parcelable.Creator {
    public final byte a;

    public wff(byte b) {
        this.a = b;
    }

    public static void a(zz4 zz4Var, Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = zz4Var.a;
        q9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = zz4Var.b;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = zz4Var.c;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        q9f.l(parcel, 4, zz4Var.d);
        q9f.f(parcel, 5, zz4Var.e);
        q9f.o(parcel, 6, zz4Var.f, i);
        q9f.b(parcel, 7, zz4Var.h);
        q9f.k(parcel, 8, zz4Var.n, i);
        q9f.o(parcel, 10, zz4Var.r, i);
        q9f.o(parcel, 11, zz4Var.s, i);
        boolean z = zz4Var.w;
        q9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = zz4Var.x;
        q9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = zz4Var.y;
        q9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q9f.l(parcel, 15, zz4Var.E);
        q9f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wff.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gcf[i];
            case 1:
                return new zz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new icf[i];
            case 4:
                return new uff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new qff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new px5[i];
            case 9:
                return new c4d[i];
            case 10:
                return new xlf[i];
            case 11:
                return new cmf[i];
            case 12:
                return new qkf[i];
            case 13:
                return new ukf[i];
            case 14:
                return new vkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new d06[i];
            case 17:
                return new zof[i];
            case 18:
                return new apf[i];
            case 19:
                return new fpf[i];
            case 20:
                return new fp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new zqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new rsf[i];
            case 25:
                return new ssf[i];
            case 26:
                return new lsf[i];
            case 27:
                return new zuf[i];
            case 28:
                return new lvf[i];
            default:
                return new nvf[i];
        }
    }
}
