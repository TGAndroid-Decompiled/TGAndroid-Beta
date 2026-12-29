package defpackage;

import android.os.Parcelable;
public final class zag implements Parcelable.Creator {
    public final byte a;

    public zag(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zag.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mg0[i];
            case 1:
                return new ql2[i];
            case 2:
                return new wu2[i];
            case 3:
                return new gl6[i];
            case 4:
                return new fc8[i];
            case 5:
                return new ky7[i];
            case 6:
                return new vni[i];
            case 7:
                return new qni[i];
            case 8:
                return new hl6[i];
            case 9:
                return new gc8[i];
            case 10:
                return new rbg[i];
            case 11:
                return new tbg[i];
            case 12:
                return new bcg[i];
            case 13:
                return new id8[i];
            case 14:
                return new ecg[i];
            case 15:
                return new jd8[i];
            case 16:
                return new u85[i];
            case 17:
                return new tw9[i];
            case 18:
                return new vcg[i];
            case 19:
                return new gdg[i];
            case 20:
                return new odg[i];
            case 21:
                return new zdg[i];
            case 22:
                return new lta[i];
            case 23:
                return new d89[i];
            case 24:
                return new b89[i];
            case 25:
                return new s0f[i];
            case 26:
                return new seg[i];
            case 27:
                return new e89[i];
            case 28:
                return new f89[i];
            default:
                return new g89[i];
        }
    }
}
