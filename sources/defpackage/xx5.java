package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class xx5 implements xkc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public xx5(li7 li7Var, ce ceVar, hw1 hw1Var, pn1 pn1Var, long j, wz wzVar) {
        this.a = (byte) 1;
        this.d = li7Var;
        this.b = ceVar;
        this.e = hw1Var;
        this.f = pn1Var;
        this.c = j;
        this.g = wzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx5.a(java.lang.Object):void");
    }

    public xx5(d3b d3bVar, boolean[] zArr, ce ceVar, d25 d25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = d3bVar;
        this.e = zArr;
        this.b = ceVar;
        this.f = d25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public xx5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
