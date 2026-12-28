package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class z72 implements d8f {
    public final byte a;
    public final d8f b;

    public z72(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(new qp8((String) obj));
                return;
            case 1:
                qsf qsfVar = (qsf) obj;
                if (qsfVar != null) {
                    d8fVar.a(qsfVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                sc5.m("disconnect session", str);
                d8fVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                d8fVar.a(Boolean.valueOf(z));
                return;
            case 4:
                d8fVar.a((TL_stars.StarGift) obj);
                return;
            default:
                d8fVar.a((Boolean) obj);
                return;
        }
    }
}
