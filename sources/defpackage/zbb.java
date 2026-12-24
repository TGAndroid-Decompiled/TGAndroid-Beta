package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class zbb implements Runnable {
    public final byte a;
    public final o b;
    public final b81[] c;
    public final TL_stars.UniqueStarGiftValueInfo d;
    public final String e;

    public zbb(o oVar, b81[] b81VarArr, TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = b81VarArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        b81[] b81VarArr = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                oVar.a(b81VarArr[0], xo6.a0(null, null, 2131749236, yk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), str));
                return;
            default:
                oVar.a(b81VarArr[0], xo6.a0(null, null, 2131749244, yk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), str));
                return;
        }
    }
}
