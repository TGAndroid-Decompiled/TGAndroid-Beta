package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class x34 extends r94 {
    public final fsa X;
    public final r44 Y;

    public x34(r44 r44Var) {
        super(100, true);
        this.Y = r44Var;
        this.X = new Object();
        this.O = new as1(this, (byte) 5);
    }

    @Override
    public final fsa B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        r44 r44Var = this.Y;
        w34 w34Var = r44Var.k0;
        rc9 adapter = r44Var.i0.getAdapter();
        w34 w34Var2 = r44Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == w34Var2) {
            int i2 = w34Var2.I;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) w34Var2.y.get((i - i2) - 1);
                document = botInlineResult.document;
                if (document != null) {
                    arrayList2 = document.attributes;
                } else {
                    TLRPC.WebDocument webDocument = botInlineResult.content;
                    if (webDocument != null) {
                        arrayList2 = webDocument.attributes;
                    } else {
                        TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                        if (webDocument2 != null) {
                            arrayList2 = webDocument2.attributes;
                        }
                    }
                }
                arrayList = arrayList2;
                document2 = document;
                return D1(document2, arrayList);
            } else if (i == i2) {
                return null;
            } else {
                document2 = (TLRPC.Document) r44Var.j1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!w34Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) w34Var.y.get(i);
            document = botInlineResult2.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                TLRPC.WebDocument webDocument3 = botInlineResult2.content;
                if (webDocument3 != null) {
                    arrayList2 = webDocument3.attributes;
                } else {
                    TLRPC.WebDocument webDocument4 = botInlineResult2.thumb;
                    if (webDocument4 != null) {
                        arrayList2 = webDocument4.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        } else {
            arrayList = null;
            return D1(document2, arrayList);
        }
    }

    public final fsa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize x;
        int i;
        int i2;
        fsa fsaVar = this.X;
        fsaVar.b = 100.0f;
        fsaVar.a = 100.0f;
        if (document != null && (x = pe4.x(document.thumbs, 90, false, null, false)) != null && (i = x.w) != 0 && (i2 = x.h) != 0) {
            fsaVar.a = i;
            fsaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fsaVar.a = documentAttribute.w;
                    fsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fsaVar;
    }

    @Override
    public final int z() {
        r44 r44Var = this.Y;
        rc9 adapter = r44Var.i0.getAdapter();
        w34 w34Var = r44Var.k0;
        if (adapter == w34Var && w34Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
