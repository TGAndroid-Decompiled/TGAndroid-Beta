package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class xwe implements Parcelable.Creator {
    public final byte a;

    public xwe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xwe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ur6[i];
            case 1:
                return new ore[i];
            case 2:
                return new dg0[i];
            case 3:
                return new zo6[i];
            case 4:
                return new rre[i];
            case 5:
                return new f7f[i];
            case 6:
                return new wwe[i];
            case 7:
                return new fa8[i];
            case 8:
                return new z0a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new yo6[i];
            case 11:
                return new zwe[i];
            case 12:
                return new j60[i];
            case 13:
                return new bxe[i];
            case 14:
                return new w1f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new ivb[i];
            case 17:
                return new d2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new h2f[i];
            case 20:
                return new g7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new p1c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new l7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new pkc[i];
        }
    }
}
