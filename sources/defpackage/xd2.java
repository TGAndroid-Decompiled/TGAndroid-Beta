package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class xd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xd2(cy5 cy5Var, int i, long j, long j2, bw1 bw1Var, stb stbVar) {
        this.a = (byte) 0;
        this.e = cy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw1Var;
        this.h = stbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd2.run():void");
    }

    public xd2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public xd2(pd6 pd6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = pd6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public xd2(hw6 hw6Var, long j, long j2, TL_bots.BotInfo botInfo, fd7 fd7Var, int i) {
        this.a = (byte) 2;
        this.e = hw6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = fd7Var;
        this.b = i;
    }

    public xd2(zg7 zg7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = zg7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public xd2(pj7 pj7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = pj7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public xd2(pj7 pj7Var, long j, String str, long j2, int i, ky7 ky7Var) {
        this.a = (byte) 4;
        this.e = pj7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = ky7Var;
    }
}
