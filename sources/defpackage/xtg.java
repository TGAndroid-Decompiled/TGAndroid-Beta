package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class xtg implements Parcelable.Creator {
    public final byte a;

    public xtg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rtg[i];
            case 1:
                return new zw6[i];
            case 2:
                return new ii2[i];
            case 3:
                return new ci5[i];
            case 4:
                return new qig[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new jq2[i];
            case 7:
                return new v60[i];
            case 8:
                return new ea[i];
            case 9:
                return new bx6[i];
            case 10:
                return new rvg[i];
            case 11:
                return new dx6[i];
            case 12:
                return new tx6[i];
            case 13:
                return new gwg[i];
            case 14:
                return new ux6[i];
            case 15:
                return new vx6[i];
            case 16:
                return new y37[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new iug[i];
            case 19:
                return new t64[i];
            case 20:
                return new hg0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new l26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new uug[i];
            case 25:
                return new Scope[i];
            case 26:
                return new u60[i];
            case 27:
                return new kt[i];
            case 28:
                return new w1h[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
