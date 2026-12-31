package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class zeg extends kfg {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public zeg(afg afgVar, jfg jfgVar, gt2 gt2Var) {
        super(jfgVar);
        this.c = gt2Var;
        this.d = afgVar;
    }

    @Override
    public final void a() {
        fm5 ycgVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((afg) obj).c.g((gt2) obj2);
                return;
            default:
                dfg dfgVar = (dfg) obj2;
                xgg xggVar = (xgg) obj;
                if (dfgVar.i(0)) {
                    gt2 gt2Var = xggVar.b;
                    if (gt2Var.d()) {
                        ghg ghgVar = xggVar.c;
                        z6i.h(ghgVar);
                        gt2 gt2Var2 = ghgVar.c;
                        if (!gt2Var2.d()) {
                            String valueOf = String.valueOf(gt2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            dfgVar.g(gt2Var2);
                            return;
                        }
                        dfgVar.H = true;
                        IBinder iBinder = ghgVar.b;
                        if (iBinder == null) {
                            ycgVar = 0;
                        } else {
                            int i = h5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof fm5) {
                                ycgVar = (fm5) queryLocalInterface;
                            } else {
                                ycgVar = new ycg(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        z6i.h(ycgVar);
                        dfgVar.I = ycgVar;
                        dfgVar.J = ghgVar.d;
                        dfgVar.K = ghgVar.e;
                        dfgVar.a();
                        return;
                    } else if (dfgVar.x && !gt2Var.b()) {
                        dfgVar.f();
                        dfgVar.a();
                        return;
                    } else {
                        dfgVar.g(gt2Var);
                        return;
                    }
                }
                return;
        }
    }

    public zeg(bfg bfgVar, dfg dfgVar, dfg dfgVar2, xgg xggVar) {
        super(dfgVar);
        this.c = dfgVar2;
        this.d = xggVar;
    }
}
