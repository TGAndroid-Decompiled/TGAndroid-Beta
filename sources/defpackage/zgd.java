package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class zgd implements Parcelable.Creator {
    public final byte a;

    public zgd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o33[i];
            case 1:
                return new h09[i];
            case 2:
                return new i09[i];
            case 3:
                return new chd[i];
            case 4:
                return new ihd[i];
            case 5:
                return new zf9[i];
            case 6:
                return new rhd[i];
            case 7:
                return new xhd[i];
            case 8:
                return new pwb[i];
            case 9:
                return new rwb[i];
            case 10:
                return new dy[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new v54[i];
            case 13:
                return new icd[i];
            case 14:
                return new ze0[i];
            case 15:
                return new lcd[i];
            case 16:
                return new qcd[i];
            case 17:
                return new vud[i];
            case 18:
                return new j94[i];
            case 19:
                return new z9[i];
            case 20:
                return new kec[i];
            case 21:
                return new lec[i];
            case 22:
                return new nfc[i];
            case 23:
                return new ofc[i];
            case 24:
                return new jkd[i];
            case 25:
                return new cmd[i];
            case 26:
                return new h36[i];
            case 27:
                return new gnd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
