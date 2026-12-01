package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class zb7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public zb7(g2b g2bVar, fg7 fg7Var, long j) {
        this.a = (byte) 18;
        this.d = g2bVar;
        this.b = fg7Var;
        this.c = j;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r25, org.telegram.tgnet.TLRPC.TL_error r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public zb7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public zb7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
