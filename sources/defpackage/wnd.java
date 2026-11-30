package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class wnd implements Parcelable.Creator {
    public final byte a;

    public wnd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wnd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qnd[i];
            case 1:
                return new mu6[i];
            case 2:
                return new hi2[i];
            case 3:
                return new mf5[i];
            case 4:
                return new kcd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new lq2[i];
            case 7:
                return new y40[i];
            case 8:
                return new aa[i];
            case 9:
                return new ou6[i];
            case 10:
                return new qpd[i];
            case 11:
                return new qu6[i];
            case 12:
                return new gv6[i];
            case 13:
                return new fqd[i];
            case 14:
                return new hv6[i];
            case 15:
                return new iv6[i];
            case 16:
                return new n17[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new hod[i];
            case 19:
                return new w54[i];
            case 20:
                return new oe0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new a06[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new tod[i];
            case 25:
                return new Scope[i];
            case 26:
                return new x40[i];
            case 27:
                return new wr[i];
            case 28:
                return new wvd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
