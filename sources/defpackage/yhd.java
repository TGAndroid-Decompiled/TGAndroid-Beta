package defpackage;

import android.os.Parcelable;
public final class yhd implements Parcelable.Creator {
    public final byte a;

    public yhd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yhd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qf0[i];
            case 1:
                return new ql2[i];
            case 2:
                return new wu2[i];
            case 3:
                return new gi6[i];
            case 4:
                return new k88[i];
            case 5:
                return new ev7[i];
            case 6:
                return new evf[i];
            case 7:
                return new zuf[i];
            case 8:
                return new hi6[i];
            case 9:
                return new l88[i];
            case 10:
                return new rid[i];
            case 11:
                return new sid[i];
            case 12:
                return new ajd[i];
            case 13:
                return new r98[i];
            case 14:
                return new ejd[i];
            case 15:
                return new s98[i];
            case 16:
                return new g55[i];
            case 17:
                return new cu9[i];
            case 18:
                return new xjd[i];
            case 19:
                return new ikd[i];
            case 20:
                return new qkd[i];
            case 21:
                return new bld[i];
            case 22:
                return new ora[i];
            case 23:
                return new x49[i];
            case 24:
                return new v49[i];
            case 25:
                return new eac[i];
            case 26:
                return new uld[i];
            case 27:
                return new y49[i];
            case 28:
                return new z49[i];
            default:
                return new a59[i];
        }
    }
}
