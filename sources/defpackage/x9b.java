package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class x9b implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public x9b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r15, org.telegram.tgnet.TLRPC.TL_error r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9b.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }
}
