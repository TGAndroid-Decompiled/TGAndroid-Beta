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

    public zm3(u47 u47Var, v47 v47Var, int i, t47 t47Var, boolean z) {
        this.a = (byte) 2;
        this.f = u47Var;
        this.c = v47Var;
        this.b = i;
        this.e = t47Var;
        this.d = z;
    }

    public zm3(lj7 lj7Var, TLRPC.Chat chat, boolean z, int i, ao1 ao1Var) {
        this.a = (byte) 3;
        this.f = lj7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = ao1Var;
    }

    public zm3(b68 b68Var, z98 z98Var, int i, boolean z, hw5 hw5Var) {
        this.a = (byte) 4;
        this.f = b68Var;
        this.c = z98Var;
        this.b = i;
        this.d = z;
        this.e = hw5Var;
    }

    public zm3(qga qgaVar, TLObject tLObject, cga cgaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = qgaVar;
        this.e = tLObject;
        this.c = cgaVar;
        this.d = z;
        this.b = i;
    }

    public zm3(u6b u6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = u6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public zm3(rjc rjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = rjcVar;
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
