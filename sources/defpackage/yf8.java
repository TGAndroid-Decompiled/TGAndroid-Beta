package defpackage;

import android.util.Log;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yf8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yf8(fm8 fm8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 8;
        this.b = fm8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        boolean z;
        we6 we6Var = (we6) this.b;
        bq9 bq9Var = (bq9) this.c;
        String str = (String) this.d;
        if (we6Var != null) {
            try {
                if (((gf6) we6Var).b.compareTo(ve6.c) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bq9Var.a();
                    return;
                }
            } catch (u51 e) {
                Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str), e);
                return;
            }
        }
        Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + bq9Var);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf8.run():void");
    }

    public yf8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public yf8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
