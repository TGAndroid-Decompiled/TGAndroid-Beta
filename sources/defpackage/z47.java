package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z47 extends x84 {
    public final pra X;
    public final g57 Y;

    public z47(g57 g57Var) {
        super(100, false);
        this.Y = g57Var;
        this.X = new Object();
    }

    @Override
    public final pra B1(int i) {
        g57 g57Var;
        TLRPC.PhotoSize x;
        float f;
        w47 w47Var = this.Y.f;
        pra praVar = this.X;
        int i2 = 0;
        praVar.c = false;
        if (i == 0) {
            praVar.a = this.m;
            praVar.b = g57Var.e.h;
            praVar.c = true;
            return praVar;
        }
        int i3 = i - 1;
        if (w47Var.I() == null && w47Var.V == null) {
            i = i3;
        }
        praVar.a = 0.0f;
        praVar.b = 0.0f;
        Object J = w47Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = vd4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                praVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                praVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        praVar.a = documentAttribute.w;
                        praVar.b = documentAttribute.h;
                        return praVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        praVar.a = documentAttribute2.w;
                        praVar.b = documentAttribute2.h;
                        return praVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        praVar.a = documentAttribute3.w;
                        praVar.b = documentAttribute3.h;
                        return praVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = vd4.x(photo.sizes, gl.Z0(false), false, null, false)) != null) {
                    praVar.a = x.w;
                    praVar.b = x.h;
                }
            }
        }
        return praVar;
    }

    @Override
    public final int z() {
        w47 w47Var = this.Y.f;
        if (w47Var.I() == null && w47Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
