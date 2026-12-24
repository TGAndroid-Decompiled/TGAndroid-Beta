package defpackage;

import android.util.Log;
public final class yua extends lsb implements ow4 {
    public final byte a;
    public boolean b;
    public final cva c;

    public yua(cva cvaVar, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = cvaVar;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                return new yua(cvaVar, nz2Var, (byte) 0);
            default:
                return new yua(cvaVar, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((yua) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((yua) create(i03Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj2 = j03.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        icf.b(obj);
                        return emcVar;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                a57 a57Var = new a57(cvaVar.e.getData(), new xua(cvaVar, null), false, (byte) 29);
                pa3 pa3Var = new pa3(cvaVar, (byte) 2);
                this.b = true;
                if (a57Var.e(pa3Var, this) == obj2) {
                    return obj2;
                }
                return emcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            icf.b(obj);
                        } else {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        icf.b(obj);
                        ea3 ea3Var = cvaVar.e;
                        ava avaVar = new ava(cvaVar, null, (byte) 0);
                        this.b = true;
                        if (ea3Var.a(avaVar, this) == obj2) {
                            emcVar = obj2;
                        }
                    }
                    return emcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    ska skaVar = cvaVar.h;
                    if (skaVar != null) {
                        cvaVar.d.getClass();
                        cvaVar.h = ska.a(skaVar, null, q4c.a(), null, 5);
                        return emcVar;
                    }
                    ry5.e("localSessionData");
                    throw null;
                }
        }
    }
}
