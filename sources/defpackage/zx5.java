package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class zx5 implements glc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public zx5(xi7 xi7Var, de deVar, kw1 kw1Var, sn1 sn1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = xi7Var;
        this.b = deVar;
        this.e = kw1Var;
        this.f = sn1Var;
        this.c = j;
        this.g = xzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx5.a(java.lang.Object):void");
    }

    public zx5(h3b h3bVar, boolean[] zArr, de deVar, d25 d25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = h3bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = d25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public zx5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
