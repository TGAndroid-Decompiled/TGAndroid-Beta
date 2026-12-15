package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w77 extends ma4 {
    public final ewa X;
    public final d87 Y;

    public w77(d87 d87Var) {
        super(100, false);
        this.Y = d87Var;
        this.X = new Object();
    }

    @Override
    public final ewa B1(int i) {
        d87 d87Var;
        TLRPC.PhotoSize x;
        float f;
        t77 t77Var = this.Y.f;
        ewa ewaVar = this.X;
        int i2 = 0;
        ewaVar.c = false;
        if (i == 0) {
            ewaVar.a = this.m;
            ewaVar.b = d87Var.e.h;
            ewaVar.c = true;
            return ewaVar;
        }
        int i3 = i - 1;
        if (t77Var.I() == null && t77Var.V == null) {
            i = i3;
        }
        ewaVar.a = 0.0f;
        ewaVar.b = 0.0f;
        Object J = t77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = uf4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                ewaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                ewaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        ewaVar.a = documentAttribute.w;
                        ewaVar.b = documentAttribute.h;
                        return ewaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        ewaVar.a = documentAttribute2.w;
                        ewaVar.b = documentAttribute2.h;
                        return ewaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        ewaVar.a = documentAttribute3.w;
                        ewaVar.b = documentAttribute3.h;
                        return ewaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = uf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    ewaVar.a = x.w;
                    ewaVar.b = x.h;
                }
            }
        }
        return ewaVar;
    }

    @Override
    public final int z() {
        t77 t77Var = this.Y.f;
        if (t77Var.I() == null && t77Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
