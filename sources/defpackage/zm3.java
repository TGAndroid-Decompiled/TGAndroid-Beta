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

    public zm3(r47 r47Var, s47 s47Var, int i, q47 q47Var, boolean z) {
        this.a = (byte) 2;
        this.f = r47Var;
        this.c = s47Var;
        this.b = i;
        this.e = q47Var;
        this.d = z;
    }

    public zm3(ij7 ij7Var, TLRPC.Chat chat, boolean z, int i, ao1 ao1Var) {
        this.a = (byte) 3;
        this.f = ij7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = ao1Var;
    }

    public zm3(y58 y58Var, w98 w98Var, int i, boolean z, fw5 fw5Var) {
        this.a = (byte) 4;
        this.f = y58Var;
        this.c = w98Var;
        this.b = i;
        this.d = z;
        this.e = fw5Var;
    }

    public zm3(nga ngaVar, TLObject tLObject, zfa zfaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ngaVar;
        this.e = tLObject;
        this.c = zfaVar;
        this.d = z;
        this.b = i;
    }

    public zm3(r6b r6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = r6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public zm3(kjc kjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kjcVar;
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
