package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class ytd implements Parcelable.Creator {
    public final byte a;

    public ytd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new std[i];
            case 1:
                return new py6[i];
            case 2:
                return new xj2[i];
            case 3:
                return new ak5[i];
            case 4:
                return new kid[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new bs2[i];
            case 7:
                return new g60[i];
            case 8:
                return new da[i];
            case 9:
                return new ry6[i];
            case 10:
                return new svd[i];
            case 11:
                return new ty6[i];
            case 12:
                return new jz6[i];
            case 13:
                return new hwd[i];
            case 14:
                return new kz6[i];
            case 15:
                return new lz6[i];
            case 16:
                return new p57[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new jud[i];
            case 19:
                return new v74[i];
            case 20:
                return new wf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new n46[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new vud[i];
            case 25:
                return new Scope[i];
            case 26:
                return new f60[i];
            case 27:
                return new us[i];
            case 28:
                return new z1e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
