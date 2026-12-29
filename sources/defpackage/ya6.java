package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ya6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ya6(int i, ArrayList arrayList, HashMap hashMap, ga4 ga4Var) {
        this.a = (byte) 26;
        this.b = i;
        this.d = arrayList;
        this.c = hashMap;
        this.e = ga4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya6.run():void");
    }

    public ya6(int i, TLRPC.TL_error tL_error, e eVar, m7e m7eVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = m7eVar;
    }

    public ya6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ya6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ya6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public ya6(ArrayList arrayList, cn7 cn7Var, int i, ga4 ga4Var) {
        this.a = (byte) 25;
        this.d = arrayList;
        this.c = cn7Var;
        this.b = i;
        this.e = ga4Var;
    }
}
