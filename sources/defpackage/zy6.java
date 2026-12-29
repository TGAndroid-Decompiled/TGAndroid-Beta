package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zy6 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public zy6(zz6 zz6Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = zz6Var;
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
                zz6 zz6Var = (zz6) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        nm.i3(new fx6(zz6Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 0L);
                        if (tL_messages_stickerSet == null) {
                            return;
                        }
                    }
                }
                if (tL_messages_stickerSet != null) {
                    if (!z) {
                        zz6Var.K1(str, tL_messages_stickerSet, i);
                    }
                    nm.h3(new un6(zz6Var, str, tL_messages_stickerSet, (byte) 9));
                    return;
                } else if (!z) {
                    zz6Var.K1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((d97) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                nm.h3(new vib(yle.o1((tle) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 22));
                return;
        }
    }

    public zy6(d97 d97Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = d97Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public zy6(tle tleVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = tleVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
