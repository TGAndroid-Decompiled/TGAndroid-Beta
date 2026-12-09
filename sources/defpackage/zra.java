package defpackage;

import android.util.Log;
public final class zra extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public final dsa c;

    public zra(dsa dsaVar, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = dsaVar;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        dsa dsaVar = this.c;
        switch (b) {
            case 0:
                return new zra(dsaVar, gz2Var, (byte) 0);
            default:
                return new zra(dsaVar, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((zra) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((zra) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj2 = c03.a;
        dsa dsaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                        return whcVar;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                i37 i37Var = new i37(dsaVar.e.getData(), new yra(dsaVar, null), false, (byte) 28);
                ia3 ia3Var = new ia3(dsaVar, (byte) 2);
                this.b = true;
                if (i37Var.i(ia3Var, this) == obj2) {
                    return obj2;
                }
                return whcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            f7f.b(obj);
                        } else {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        f7f.b(obj);
                        x93 x93Var = dsaVar.e;
                        bsa bsaVar = new bsa(dsaVar, null, (byte) 0);
                        this.b = true;
                        if (x93Var.a(bsaVar, this) == obj2) {
                            whcVar = obj2;
                        }
                    }
                    return whcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    oha ohaVar = dsaVar.h;
                    if (ohaVar != null) {
                        dsaVar.d.getClass();
                        dsaVar.h = oha.a(ohaVar, null, g0c.a(), null, 5);
                        return whcVar;
                    }
                    hx5.e("localSessionData");
                    throw null;
                }
        }
    }
}
