package defpackage;

import android.util.Log;
public final class yra extends lob implements vv4 {
    public boolean a;
    public xp4 b;
    public Throwable c;
    public final dsa d;

    public yra(dsa dsaVar, gz2 gz2Var) {
        super(3, gz2Var);
        this.d = dsaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        yra yraVar = new yra(this.d, (gz2) obj3);
        yraVar.b = (xp4) obj;
        yraVar.c = (Throwable) obj2;
        return yraVar.invokeSuspend(whc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                f7f.b(obj);
            } else {
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            f7f.b(obj);
            xp4 xp4Var = this.b;
            Throwable th = this.c;
            sha a = this.d.b.a(null);
            oha ohaVar = new oha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = xp4Var.c(ohaVar, this);
            c03 c03Var = c03.a;
            if (c == c03Var) {
                return c03Var;
            }
        }
        return whc.a;
    }
}
