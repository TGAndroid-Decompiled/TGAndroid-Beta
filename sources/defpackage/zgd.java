package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class zgd extends khd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public zgd(ahd ahdVar, jhd jhdVar, mv2 mv2Var) {
        super(jhdVar);
        this.c = mv2Var;
        this.d = ahdVar;
    }

    @Override
    public final void a() {
        ip5 yedVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ahd) obj).c.f((mv2) obj2);
                return;
            default:
                dhd dhdVar = (dhd) obj2;
                wid widVar = (wid) obj;
                if (dhdVar.i(0)) {
                    mv2 mv2Var = widVar.b;
                    if (mv2Var.c()) {
                        hjd hjdVar = widVar.c;
                        n7f.h(hjdVar);
                        mv2 mv2Var2 = hjdVar.c;
                        if (!mv2Var2.c()) {
                            String valueOf = String.valueOf(mv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            dhdVar.f(mv2Var2);
                            return;
                        }
                        dhdVar.E = true;
                        IBinder iBinder = hjdVar.b;
                        if (iBinder == null) {
                            yedVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof ip5) {
                                yedVar = (ip5) queryLocalInterface;
                            } else {
                                yedVar = new yed(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        n7f.h(yedVar);
                        dhdVar.F = yedVar;
                        dhdVar.G = hjdVar.d;
                        dhdVar.H = hjdVar.e;
                        dhdVar.b();
                        return;
                    } else if (dhdVar.x && !mv2Var.b()) {
                        dhdVar.e();
                        dhdVar.b();
                        return;
                    } else {
                        dhdVar.f(mv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public zgd(bhd bhdVar, dhd dhdVar, dhd dhdVar2, wid widVar) {
        super(dhdVar);
        this.c = dhdVar2;
        this.d = widVar;
    }
}
