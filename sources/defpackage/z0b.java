package defpackage;

import android.util.Log;
public final class z0b extends gyb implements n05 {
    public boolean a;
    public eu4 b;
    public Throwable c;
    public final e1b d;

    public z0b(e1b e1bVar, v03 v03Var) {
        super(3, v03Var);
        this.d = e1bVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        z0b z0bVar = new z0b(this.d, (v03) obj3);
        z0bVar.b = (eu4) obj;
        z0bVar.c = (Throwable) obj2;
        return z0bVar.invokeSuspend(fsc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                wjf.b(obj);
            } else {
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            wjf.b(obj);
            eu4 eu4Var = this.b;
            Throwable th = this.c;
            xqa a = this.d.b.a(null);
            tqa tqaVar = new tqa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = eu4Var.c(tqaVar, this);
            r13 r13Var = r13.a;
            if (c == r13Var) {
                return r13Var;
            }
        }
        return fsc.a;
    }
}
