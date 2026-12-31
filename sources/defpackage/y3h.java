package defpackage;

import org.telegram.ui.ActionBar.e;
public abstract class y3h {
    public static void a(e eVar, int i, s8d s8dVar) {
        if (eVar != null && s8dVar != null) {
            String r = iif.r(s8dVar);
            if (s8dVar.bot && s8dVar.bot_can_edit) {
                String M0 = rf6.M0(2131753006, null);
                String M02 = rf6.M0(2131748816, null);
                xr0 xr0Var = new xr0(i, s8dVar, (byte) 0);
                i15 i15Var = i15.r2;
                oh2 oh2Var = new oh2((byte) 17, false);
                oh2Var.b = M0;
                oh2Var.c = M02;
                oh2Var.d = xr0Var;
                i15.b1(eVar, false, null, oh2Var);
                return;
            }
            j41.b0(eVar).t(pm.X2(rf6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
