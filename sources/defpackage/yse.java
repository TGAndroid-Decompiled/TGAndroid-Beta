package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class yse implements Parcelable.Creator {
    public final byte a;

    public yse(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yse.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ep6[i];
            case 1:
                return new pne[i];
            case 2:
                return new sf0[i];
            case 3:
                return new jm6[i];
            case 4:
                return new sne[i];
            case 5:
                return new g3f[i];
            case 6:
                return new xse[i];
            case 7:
                return new s68[i];
            case 8:
                return new px9[i];
            case 9:
                return new rf0[i];
            case 10:
                return new im6[i];
            case 11:
                return new ate[i];
            case 12:
                return new y50[i];
            case 13:
                return new cte[i];
            case 14:
                return new xxe[i];
            case 15:
                return new uf0[i];
            case 16:
                return new jrb[i];
            case 17:
                return new eye[i];
            case 18:
                return new z50[i];
            case 19:
                return new iye[i];
            case 20:
                return new h3f[i];
            case 21:
                return new tf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new lxb[i];
            case 24:
                return new uu2[i];
            case 25:
                return new a60[i];
            case 26:
                return new m3f[i];
            case 27:
                return new wf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new rgc[i];
        }
    }
}
