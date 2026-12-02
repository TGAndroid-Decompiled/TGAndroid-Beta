package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class zse implements Parcelable.Creator {
    public final byte a;

    public zse(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zse.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dp6[i];
            case 1:
                return new qne[i];
            case 2:
                return new rf0[i];
            case 3:
                return new im6[i];
            case 4:
                return new tne[i];
            case 5:
                return new h3f[i];
            case 6:
                return new yse[i];
            case 7:
                return new s68[i];
            case 8:
                return new px9[i];
            case 9:
                return new qf0[i];
            case 10:
                return new hm6[i];
            case 11:
                return new bte[i];
            case 12:
                return new x50[i];
            case 13:
                return new dte[i];
            case 14:
                return new yxe[i];
            case 15:
                return new tf0[i];
            case 16:
                return new jrb[i];
            case 17:
                return new fye[i];
            case 18:
                return new y50[i];
            case 19:
                return new jye[i];
            case 20:
                return new i3f[i];
            case 21:
                return new sf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new mxb[i];
            case 24:
                return new tu2[i];
            case 25:
                return new z50[i];
            case 26:
                return new n3f[i];
            case 27:
                return new vf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new rgc[i];
        }
    }
}
