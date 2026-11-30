package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y27 extends z74 {
    public final cpa X;
    public final f37 Y;

    public y27(f37 f37Var) {
        super(100, false);
        this.Y = f37Var;
        this.X = new Object();
    }

    @Override
    public final cpa B1(int i) {
        f37 f37Var;
        TLRPC.PhotoSize x;
        float f;
        v27 v27Var = this.Y.f;
        cpa cpaVar = this.X;
        int i2 = 0;
        cpaVar.c = false;
        if (i == 0) {
            cpaVar.a = this.m;
            cpaVar.b = f37Var.e.h;
            cpaVar.c = true;
            return cpaVar;
        }
        int i3 = i - 1;
        if (v27Var.I() == null && v27Var.V == null) {
            i = i3;
        }
        cpaVar.a = 0.0f;
        cpaVar.b = 0.0f;
        Object J = v27Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = tc4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                cpaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                cpaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cpaVar.a = documentAttribute.w;
                        cpaVar.b = documentAttribute.h;
                        return cpaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cpaVar.a = documentAttribute2.w;
                        cpaVar.b = documentAttribute2.h;
                        return cpaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cpaVar.a = documentAttribute3.w;
                        cpaVar.b = documentAttribute3.h;
                        return cpaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = tc4.x(photo.sizes, gl.Z0(false), false, null, false)) != null) {
                    cpaVar.a = x.w;
                    cpaVar.b = x.h;
                }
            }
        }
        return cpaVar;
    }

    @Override
    public final int z() {
        v27 v27Var = this.Y.f;
        if (v27Var.I() == null && v27Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
