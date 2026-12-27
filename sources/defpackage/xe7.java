package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xe7 extends we4 {
    public final v5b X;
    public final df7 Y;

    public xe7(df7 df7Var) {
        super(100, false);
        this.Y = df7Var;
        this.X = new Object();
    }

    @Override
    public final v5b B1(int i) {
        df7 df7Var;
        TLRPC.PhotoSize y;
        float f;
        ue7 ue7Var = this.Y.f;
        v5b v5bVar = this.X;
        int i2 = 0;
        v5bVar.c = false;
        if (i == 0) {
            v5bVar.a = this.m;
            v5bVar.b = df7Var.e.h;
            v5bVar.c = true;
            return v5bVar;
        }
        int i3 = i - 1;
        if (ue7Var.I() == null && ue7Var.Y == null) {
            i = i3;
        }
        v5bVar.a = 0.0f;
        v5bVar.b = 0.0f;
        Object J = ue7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = hk4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                v5bVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                v5bVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        v5bVar.a = documentAttribute.w;
                        v5bVar.b = documentAttribute.h;
                        return v5bVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        v5bVar.a = documentAttribute2.w;
                        v5bVar.b = documentAttribute2.h;
                        return v5bVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        v5bVar.a = documentAttribute3.w;
                        v5bVar.b = documentAttribute3.h;
                        return v5bVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = hk4.y(photo.sizes, an.b1(false), false, null, false)) != null) {
                    v5bVar.a = y.w;
                    v5bVar.b = y.h;
                }
            }
        }
        return v5bVar;
    }

    @Override
    public final int z() {
        ue7 ue7Var = this.Y.f;
        if (ue7Var.I() == null && ue7Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
