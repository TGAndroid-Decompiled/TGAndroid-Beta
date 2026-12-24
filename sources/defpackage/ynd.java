package defpackage;

import android.os.Parcelable;
public final class ynd implements Parcelable.Creator {
    public final byte a;

    public ynd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wf0[i];
            case 1:
                return new gm2[i];
            case 2:
                return new kv2[i];
            case 3:
                return new xk6[i];
            case 4:
                return new cc8[i];
            case 5:
                return new dy7[i];
            case 6:
                return new d1g[i];
            case 7:
                return new y0g[i];
            case 8:
                return new yk6[i];
            case 9:
                return new dc8[i];
            case 10:
                return new rod[i];
            case 11:
                return new sod[i];
            case 12:
                return new apd[i];
            case 13:
                return new kd8[i];
            case 14:
                return new epd[i];
            case 15:
                return new ld8[i];
            case 16:
                return new n75[i];
            case 17:
                return new wx9[i];
            case 18:
                return new xpd[i];
            case 19:
                return new iqd[i];
            case 20:
                return new qqd[i];
            case 21:
                return new brd[i];
            case 22:
                return new iva[i];
            case 23:
                return new x89[i];
            case 24:
                return new v89[i];
            case 25:
                return new kfc[i];
            case 26:
                return new urd[i];
            case 27:
                return new y89[i];
            case 28:
                return new z89[i];
            default:
                return new a99[i];
        }
    }
}
