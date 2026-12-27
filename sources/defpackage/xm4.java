package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class xm4 implements ve, eo9 {
    public final byte a;
    public final zn4 b;

    public xm4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override
    public final boolean e(int i, View view) {
        zn4 zn4Var = this.b;
        rn4 rn4Var = (rn4) zn4Var.T.get(i);
        if (rn4Var != null && (view instanceof jfe)) {
            jfe jfeVar = (jfe) view;
            zn4Var.J0(rn4Var, jfeVar.getName(), jfeVar.getCurrentObject(), rn4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                zn4Var.E0();
                return;
            case 1:
            default:
                zn4Var.finishFragment();
                return;
            case 2:
                df dfVar2 = null;
                if (zn4Var.getParentActivity() != null) {
                    df dfVar3 = new df(3, null, zn4Var.getParentActivity());
                    dfVar3.m0 = false;
                    dfVar3.show();
                    dfVar2 = dfVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = zn4Var.r.a;
                zn4Var.getConnectionsManager().sendRequest(tLMethod, new l34(zn4Var, dfVar2, (byte) 3));
                return;
            case 3:
                zn4Var.E0();
                return;
        }
    }
}
