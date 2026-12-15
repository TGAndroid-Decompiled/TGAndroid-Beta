package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class xgd extends ihd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public xgd(ygd ygdVar, hhd hhdVar, mv2 mv2Var) {
        super(hhdVar);
        this.c = mv2Var;
        this.d = ygdVar;
    }

    @Override
    public final void a() {
        gp5 wedVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ygd) obj).c.f((mv2) obj2);
                return;
            default:
                bhd bhdVar = (bhd) obj2;
                uid uidVar = (uid) obj;
                if (bhdVar.i(0)) {
                    mv2 mv2Var = uidVar.b;
                    if (mv2Var.c()) {
                        fjd fjdVar = uidVar.c;
                        l7f.h(fjdVar);
                        mv2 mv2Var2 = fjdVar.c;
                        if (!mv2Var2.c()) {
                            String valueOf = String.valueOf(mv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            bhdVar.f(mv2Var2);
                            return;
                        }
                        bhdVar.E = true;
                        IBinder iBinder = fjdVar.b;
                        if (iBinder == null) {
                            wedVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof gp5) {
                                wedVar = (gp5) queryLocalInterface;
                            } else {
                                wedVar = new wed(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        l7f.h(wedVar);
                        bhdVar.F = wedVar;
                        bhdVar.G = fjdVar.d;
                        bhdVar.H = fjdVar.e;
                        bhdVar.b();
                        return;
                    } else if (bhdVar.x && !mv2Var.b()) {
                        bhdVar.e();
                        bhdVar.b();
                        return;
                    } else {
                        bhdVar.f(mv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public xgd(zgd zgdVar, bhd bhdVar, bhd bhdVar2, uid uidVar) {
        super(bhdVar);
        this.c = bhdVar2;
        this.d = uidVar;
    }
}
