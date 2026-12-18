package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y49 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public y49(String str, zvc zvcVar, e eVar, yvc yvcVar) {
        this.a = (byte) 9;
        this.e = str;
        this.b = zvcVar;
        this.d = eVar;
        this.c = yvcVar;
    }

    private final void a() {
        pcb pcbVar = (pcb) this.b;
        boolean[] zArr = (boolean[]) this.d;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
        b71[] b71VarArr = (b71[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift o1 = pcbVar.o1();
        i45.c(pcbVar.a).j(o1.gift_id, new ew0(pcbVar, o1, starGiftAttribute, b71VarArr, zArr, (byte) 8));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y49.run():void");
    }

    public y49(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public y49(Object obj, Object obj2, Object obj3, Object obj4, byte b, byte b2) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public y49(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public y49(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public y49(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
