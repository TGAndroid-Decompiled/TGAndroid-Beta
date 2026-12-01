package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class zre implements Parcelable.Creator {
    public final byte a;

    public zre(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zre.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ko6[i];
            case 1:
                return new qme[i];
            case 2:
                return new ef0[i];
            case 3:
                return new ol6[i];
            case 4:
                return new tme[i];
            case 5:
                return new i2f[i];
            case 6:
                return new yre[i];
            case 7:
                return new a68[i];
            case 8:
                return new yw9[i];
            case 9:
                return new df0[i];
            case 10:
                return new nl6[i];
            case 11:
                return new bse[i];
            case 12:
                return new k50[i];
            case 13:
                return new dse[i];
            case 14:
                return new zwe[i];
            case 15:
                return new gf0[i];
            case 16:
                return new oqb[i];
            case 17:
                return new gxe[i];
            case 18:
                return new l50[i];
            case 19:
                return new kxe[i];
            case 20:
                return new j2f[i];
            case 21:
                return new ff0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rwb[i];
            case 24:
                return new bu2[i];
            case 25:
                return new m50[i];
            case 26:
                return new o2f[i];
            case 27:
                return new if0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ufc[i];
        }
    }
}
