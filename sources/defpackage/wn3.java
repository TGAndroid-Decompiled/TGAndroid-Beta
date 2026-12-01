package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class wn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public wn3(Context context, bkc bkcVar) {
        this.d = context.getApplicationContext();
        this.e = bkcVar;
        this.c = 15000L;
        this.h = new ckc();
        this.g = ylb.a;
    }

    public static wn3 c(un3 un3Var, xb6 xb6Var) {
        int i;
        long nativeSessionNew;
        sn3 sn3Var = (sn3) un3Var.b;
        long h = DictationAsr.h(sn3Var);
        if (h == 0) {
            return null;
        }
        wn3 wn3Var = new wn3(un3Var, xb6Var);
        String a = sn3Var.a((String) un3Var.c);
        String str = a.split(",")[0];
        if (wja.o() == 0) {
            i = 2;
        } else {
            i = 4;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i);
        wn3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.V(sn3Var);
            return null;
        }
        return wn3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.V((sn3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn3.b(java.lang.String):void");
    }

    public wn3(un3 un3Var, xb6 xb6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = un3Var;
        this.e = (sn3) un3Var.b;
        this.f = xb6Var;
    }
}
