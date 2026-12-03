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

    public xd2(by5 by5Var, int i, long j, long j2, bw1 bw1Var, rtb rtbVar) {
        this.a = (byte) 0;
        this.e = by5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw1Var;
        this.h = rtbVar;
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

    public xd2(od6 od6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = od6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public xd2(gw6 gw6Var, long j, long j2, TL_bots.BotInfo botInfo, ed7 ed7Var, int i) {
        this.a = (byte) 2;
        this.e = gw6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = ed7Var;
        this.b = i;
    }

    public xd2(yg7 yg7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = yg7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public xd2(oj7 oj7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = oj7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public xd2(oj7 oj7Var, long j, String str, long j2, int i, jy7 jy7Var) {
        this.a = (byte) 4;
        this.e = oj7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = jy7Var;
    }
}
