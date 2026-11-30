package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class xqe implements Parcelable.Creator {
    public final byte a;

    public xqe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xqe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mn6[i];
            case 1:
                return new ole[i];
            case 2:
                return new ue0[i];
            case 3:
                return new qk6[i];
            case 4:
                return new rle[i];
            case 5:
                return new g1f[i];
            case 6:
                return new wqe[i];
            case 7:
                return new x48[i];
            case 8:
                return new wv9[i];
            case 9:
                return new te0[i];
            case 10:
                return new pk6[i];
            case 11:
                return new zqe[i];
            case 12:
                return new a50[i];
            case 13:
                return new bre[i];
            case 14:
                return new xve[i];
            case 15:
                return new we0[i];
            case 16:
                return new ipb[i];
            case 17:
                return new ewe[i];
            case 18:
                return new b50[i];
            case 19:
                return new iwe[i];
            case 20:
                return new h1f[i];
            case 21:
                return new ve0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new mvb[i];
            case 24:
                return new it2[i];
            case 25:
                return new c50[i];
            case 26:
                return new m1f[i];
            case 27:
                return new ye0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new pec[i];
        }
    }
}
