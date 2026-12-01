package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y47 extends w84 {
    public final mra X;
    public final f57 Y;

    public y47(f57 f57Var) {
        super(100, false);
        this.Y = f57Var;
        this.X = new Object();
    }

    @Override
    public final mra B1(int i) {
        f57 f57Var;
        TLRPC.PhotoSize x;
        float f;
        v47 v47Var = this.Y.f;
        mra mraVar = this.X;
        int i2 = 0;
        mraVar.c = false;
        if (i == 0) {
            mraVar.a = this.m;
            mraVar.b = f57Var.e.h;
            mraVar.c = true;
            return mraVar;
        }
        int i3 = i - 1;
        if (v47Var.I() == null && v47Var.V == null) {
            i = i3;
        }
        mraVar.a = 0.0f;
        mraVar.b = 0.0f;
        Object J = v47Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = ud4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                mraVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                mraVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        mraVar.a = documentAttribute.w;
                        mraVar.b = documentAttribute.h;
                        return mraVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        mraVar.a = documentAttribute2.w;
                        mraVar.b = documentAttribute2.h;
                        return mraVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        mraVar.a = documentAttribute3.w;
                        mraVar.b = documentAttribute3.h;
                        return mraVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = ud4.x(photo.sizes, gl.Z0(false), false, null, false)) != null) {
                    mraVar.a = x.w;
                    mraVar.b = x.h;
                }
            }
        }
        return mraVar;
    }

    @Override
    public final int z() {
        v47 v47Var = this.Y.f;
        if (v47Var.I() == null && v47Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
