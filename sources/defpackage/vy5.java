package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class vy5 implements xmc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public vy5(lj7 lj7Var, de deVar, gw1 gw1Var, on1 on1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = lj7Var;
        this.b = deVar;
        this.e = gw1Var;
        this.f = on1Var;
        this.c = j;
        this.g = xzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy5.a(java.lang.Object):void");
    }

    public vy5(s4b s4bVar, boolean[] zArr, de deVar, t25 t25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = s4bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = t25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public vy5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
