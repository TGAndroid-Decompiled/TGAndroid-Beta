package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class zvd implements Parcelable.Creator {
    public final byte a;

    public zvd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tvd[i];
            case 1:
                return new nz6[i];
            case 2:
                return new jk2[i];
            case 3:
                return new xk5[i];
            case 4:
                return new nkd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ns2[i];
            case 7:
                return new h60[i];
            case 8:
                return new ea[i];
            case 9:
                return new pz6[i];
            case 10:
                return new txd[i];
            case 11:
                return new rz6[i];
            case 12:
                return new h07[i];
            case 13:
                return new jyd[i];
            case 14:
                return new i07[i];
            case 15:
                return new j07[i];
            case 16:
                return new n67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new kwd[i];
            case 19:
                return new l84[i];
            case 20:
                return new xf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new l56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new wwd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new g60[i];
            case 27:
                return new vs[i];
            case 28:
                return new b4e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
