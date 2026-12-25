package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class w8f implements Parcelable.Creator {
    public final byte a;

    public w8f(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new oy6[i];
            case 1:
                return new n3f[i];
            case 2:
                return new ph0[i];
            case 3:
                return new rv6[i];
            case 4:
                return new q3f[i];
            case 5:
                return new ejf[i];
            case 6:
                return new v8f[i];
            case 7:
                return new oh8[i];
            case 8:
                return new f9a[i];
            case 9:
                return new oh0[i];
            case 10:
                return new qv6[i];
            case 11:
                return new y8f[i];
            case 12:
                return new u70[i];
            case 13:
                return new a9f[i];
            case 14:
                return new vdf[i];
            case 15:
                return new rh0[i];
            case 16:
                return new p4c[i];
            case 17:
                return new cef[i];
            case 18:
                return new v70[i];
            case 19:
                return new gef[i];
            case 20:
                return new fjf[i];
            case 21:
                return new qh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new zac[i];
            case 24:
                return new vx2[i];
            case 25:
                return new w70[i];
            case 26:
                return new kjf[i];
            case 27:
                return new th0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ruc[i];
        }
    }
}
