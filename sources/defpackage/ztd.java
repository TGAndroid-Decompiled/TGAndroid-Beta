package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ztd extends kud {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ztd(aud audVar, jud judVar, vx2 vx2Var) {
        super(judVar);
        this.c = vx2Var;
        this.d = audVar;
    }

    @Override
    public final void a() {
        hv5 yrdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((aud) obj).c.h((vx2) obj2);
                return;
            default:
                dud dudVar = (dud) obj2;
                wvd wvdVar = (wvd) obj;
                if (dudVar.j(0)) {
                    vx2 vx2Var = wvdVar.b;
                    if (vx2Var.d()) {
                        hwd hwdVar = wvdVar.c;
                        zkf.h(hwdVar);
                        vx2 vx2Var2 = hwdVar.c;
                        if (!vx2Var2.d()) {
                            String valueOf = String.valueOf(vx2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            dudVar.h(vx2Var2);
                            return;
                        }
                        dudVar.H = true;
                        IBinder iBinder = hwdVar.b;
                        if (iBinder == null) {
                            yrdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof hv5) {
                                yrdVar = (hv5) queryLocalInterface;
                            } else {
                                yrdVar = new yrd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        zkf.h(yrdVar);
                        dudVar.I = yrdVar;
                        dudVar.J = hwdVar.d;
                        dudVar.K = hwdVar.e;
                        dudVar.a();
                        return;
                    } else if (dudVar.x && !vx2Var.b()) {
                        dudVar.g();
                        dudVar.a();
                        return;
                    } else {
                        dudVar.h(vx2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ztd(bud budVar, dud dudVar, dud dudVar2, wvd wvdVar) {
        super(dudVar);
        this.c = dudVar2;
        this.d = wvdVar;
    }
}
