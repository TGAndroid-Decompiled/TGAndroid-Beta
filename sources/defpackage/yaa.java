package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class yaa implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public yaa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pm.h3(new pu8((Object) this, tLObject, (Object) ((uce) obj), jxbVar, (byte) 18));
                return;
            case 1:
                pm.h3(new s2a(this, (String) obj, (byte) 7));
                return;
            case 2:
                pm.h3(new yy8(this, jxbVar, (nfe) obj, (byte) 27));
                return;
            default:
                pm.h3(new pu8(this, jxbVar, (rle) obj, tLObject));
                return;
        }
    }
}
