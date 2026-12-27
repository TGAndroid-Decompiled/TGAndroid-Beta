package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class z92 implements qhe {
    public final byte a;
    public final qhe b;

    public z92(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(new ay8((String) obj));
                return;
            case 1:
                f2f f2fVar = (f2f) obj;
                if (f2fVar != null) {
                    qheVar.a(f2fVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                wg5.m("disconnect session", str);
                qheVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qheVar.a(Boolean.valueOf(z));
                return;
            case 4:
                qheVar.a((TL_stars.StarGift) obj);
                return;
            default:
                qheVar.a((Boolean) obj);
                return;
        }
    }
}
