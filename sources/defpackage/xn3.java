package defpackage;

import android.content.Context;
import org.telegram.ui.Dictation.DictationAsr;
public final class xn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public xn3(Context context, yjc yjcVar) {
        this.d = context.getApplicationContext();
        this.e = yjcVar;
        this.c = 15000L;
        this.h = new zjc();
        this.g = xlb.a;
    }

    public static xn3 c(vn3 vn3Var, xb6 xb6Var) {
        int i;
        long nativeSessionNew;
        tn3 tn3Var = (tn3) vn3Var.b;
        long h = DictationAsr.h(tn3Var);
        if (h == 0) {
            return null;
        }
        xn3 xn3Var = new xn3(vn3Var, xb6Var);
        String a = tn3Var.a((String) vn3Var.c);
        String str = a.split(",")[0];
        if (vja.o() == 0) {
            i = 2;
        } else {
            i = 4;
        }
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, i);
        xn3Var.c = nativeSessionNew;
        if (nativeSessionNew == 0) {
            DictationAsr.V(tn3Var);
            return null;
        }
        return xn3Var;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j != 0) {
            nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
            b(nativeSessionFinish);
            DictationAsr.nativeSessionFree(this.c);
            this.c = 0L;
            DictationAsr.V((tn3) this.e);
        }
    }

    public final void b(java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn3.b(java.lang.String):void");
    }

    public xn3(vn3 vn3Var, xb6 xb6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = vn3Var;
        this.e = (tn3) vn3Var.b;
        this.f = xb6Var;
    }
}
