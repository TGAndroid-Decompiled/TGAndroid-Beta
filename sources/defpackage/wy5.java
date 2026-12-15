package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class wy5 implements zmc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wy5(mj7 mj7Var, de deVar, gw1 gw1Var, on1 on1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = mj7Var;
        this.b = deVar;
        this.e = gw1Var;
        this.f = on1Var;
        this.c = j;
        this.g = xzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wy5.a(java.lang.Object):void");
    }

    public wy5(t4b t4bVar, boolean[] zArr, de deVar, u25 u25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = t4bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = u25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public wy5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
