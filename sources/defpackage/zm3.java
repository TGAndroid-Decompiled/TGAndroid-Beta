package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public zm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, g82 g82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = g82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.run():void");
    }

    public zm3(v47 v47Var, w47 w47Var, int i, u47 u47Var, boolean z) {
        this.a = (byte) 2;
        this.f = v47Var;
        this.c = w47Var;
        this.b = i;
        this.e = u47Var;
        this.d = z;
    }

    public zm3(mj7 mj7Var, TLRPC.Chat chat, boolean z, int i, ao1 ao1Var) {
        this.a = (byte) 3;
        this.f = mj7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = ao1Var;
    }

    public zm3(c68 c68Var, aa8 aa8Var, int i, boolean z, iw5 iw5Var) {
        this.a = (byte) 4;
        this.f = c68Var;
        this.c = aa8Var;
        this.b = i;
        this.d = z;
        this.e = iw5Var;
    }

    public zm3(rga rgaVar, TLObject tLObject, dga dgaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = rgaVar;
        this.e = tLObject;
        this.c = dgaVar;
        this.d = z;
        this.b = i;
    }

    public zm3(v6b v6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = v6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public zm3(tjc tjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = tjcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public zm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
