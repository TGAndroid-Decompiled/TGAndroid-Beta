package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class yn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public yn3(Context context, whc whcVar) {
        this.d = context.getApplicationContext();
        this.e = whcVar;
        this.c = 15000L;
        this.h = new xhc();
        this.g = vjb.a;
    }

    public static yn3 c(wn3 wn3Var, ra6 ra6Var) {
        int i;
        long nativeSessionNew;
        un3 un3Var = (un3) wn3Var.b;
        long h = DictationAsr.h(un3Var);
        if (h == 0) {
            return null;
        }
        yn3 yn3Var = new yn3(wn3Var, ra6Var);
        String a = un3Var.a((String) wn3Var.c);
        String str = a.split(",")[0];
        if (rha.o() == 0) {
            i = 2;
        } else {
            i = 4;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i);
        yn3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.U(un3Var);
            return null;
        }
        return yn3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.U((un3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn3.b(java.lang.String):void");
    }

    public yn3(wn3 wn3Var, ra6 ra6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = wn3Var;
        this.e = (un3) wn3Var.b;
        this.f = ra6Var;
    }
}
