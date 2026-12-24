package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w47 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public w47(x57 x57Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = x57Var;
        this.c = z;
        this.f = tL_messages_stickerSet;
        this.b = i;
        this.h = str;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                x57 x57Var = (x57) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        cn.h3(new c37(x57Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 0L);
                        if (tL_messages_stickerSet == null) {
                            return;
                        }
                    }
                }
                if (tL_messages_stickerSet != null) {
                    if (!z) {
                        x57Var.K1(str, tL_messages_stickerSet, i);
                    }
                    cn.g3(new yt6(x57Var, str, tL_messages_stickerSet, (byte) 8));
                    return;
                } else if (!z) {
                    x57Var.K1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((cf7) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                cn.g3(new vub(l8c.o1((g8c) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 17));
                return;
        }
    }

    public w47(cf7 cf7Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = cf7Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public w47(g8c g8cVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = g8cVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
