package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vza(m2b m2bVar, Runnable runnable, p11 p11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 2;
        this.b = runnable;
        this.c = p11Var;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vza.run():void");
    }

    public vza(m2b m2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str) {
        this.a = (byte) 5;
        this.b = m2bVar;
        this.d = tL_starGiftUnique;
        this.c = str;
    }

    public vza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
