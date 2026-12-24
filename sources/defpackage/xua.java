package defpackage;

import android.util.Log;
public final class xua extends lsb implements qw4 {
    public boolean a;
    public kq4 b;
    public Throwable c;
    public final cva d;

    public xua(cva cvaVar, nz2 nz2Var) {
        super(3, nz2Var);
        this.d = cvaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        xua xuaVar = new xua(this.d, (nz2) obj3);
        xuaVar.b = (kq4) obj;
        xuaVar.c = (Throwable) obj2;
        return xuaVar.invokeSuspend(emc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                jcf.b(obj);
            } else {
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            jcf.b(obj);
            kq4 kq4Var = this.b;
            Throwable th = this.c;
            wka a = this.d.b.a(null);
            ska skaVar = new ska(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = kq4Var.c(skaVar, this);
            j03 j03Var = j03.a;
            if (c == j03Var) {
                return j03Var;
            }
        }
        return emc.a;
    }
}
