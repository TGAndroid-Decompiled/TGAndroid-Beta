package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class yka implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yka(jwa jwaVar, TLObject tLObject, Context context) {
        this.a = (byte) 10;
        this.b = jwaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yka.run():void");
    }

    public yka(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
