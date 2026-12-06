package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class yo3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public yo3(Context context, rmc rmcVar) {
        this.d = context.getApplicationContext();
        this.e = rmcVar;
        this.c = 15000L;
        this.h = new smc();
        this.g = mob.a;
    }

    public static yo3 c(uo3 uo3Var, hd6 hd6Var) {
        int i;
        long nativeSessionNew;
        so3 so3Var = (so3) uo3Var.b;
        long h = DictationAsr.h(so3Var);
        if (h == 0) {
            return null;
        }
        yo3 yo3Var = new yo3(uo3Var, hd6Var);
        String a = so3Var.a((String) uo3Var.c);
        String str = a.split(",")[0];
        if (DictationAsr.D()) {
            i = 4;
        } else {
            i = 2;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i, !DictationAsr.D());
        yo3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.d0(so3Var);
            return null;
        }
        return yo3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.d0((so3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo3.b(java.lang.String):void");
    }

    public yo3(uo3 uo3Var, hd6 hd6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = uo3Var;
        this.e = (so3) uo3Var.b;
        this.f = hd6Var;
    }
}
