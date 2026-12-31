package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xi6 implements RequestDelegate {
    public final byte a;
    public final ej6 b;
    public final Bundle c;
    public final v0e d;

    public xi6(ej6 ej6Var, Bundle bundle, v0e v0eVar, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = bundle;
        this.d = v0eVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final ej6 ej6Var = this.b;
                final Bundle bundle = this.c;
                final v0e v0eVar = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        v0e v0eVar2 = v0eVar;
                        jxb jxbVar2 = jxbVar;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        ej6 ej6Var2 = ej6Var;
                        switch (b) {
                            case 0:
                                tl6 tl6Var = ej6Var2.d0;
                                if (tl6Var.getParentActivity() != null) {
                                    ej6Var2.c0 = false;
                                    if (tLObject2 instanceof ahd) {
                                        tl6Var.F1(bundle2, (ahd) tLObject2, true);
                                        return;
                                    } else if (jxbVar2 != null && (str = jxbVar2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ej6Var2.getContext());
                                            String M0 = rf6.M0(2131748335, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            oc8 g = oc8.g();
                                            bfVar.X = pm.X2(rf6.a0(null, null, 2131748336, rf6.a(g.f("+" + ej6Var2.P))));
                                            c50.v(null, 2131747363, alertDialog$Builder, null);
                                            return;
                                        } else if (!jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) tl6Var).currentAccount;
                                            sk.c0(i, jxbVar2, tl6Var, v0eVar2, new Object[0]);
                                            return;
                                        } else {
                                            tl6Var.a2(0, true, null, true);
                                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                tl6 tl6Var2 = ej6Var2.d0;
                                if (tLObject2 instanceof ahd) {
                                    ahd ahdVar = (ahd) tLObject2;
                                    ogd ogdVar = ahdVar.type;
                                    if (ogdVar instanceof rgd) {
                                        ogdVar.email_pattern = ej6Var2.H.getString("emailPattern");
                                        ej6Var2.y = true;
                                    }
                                    tl6Var2.F1(bundle2, ahdVar, true);
                                    return;
                                } else if (jxbVar2 != null && (str2 = jxbVar2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) tl6Var2).currentAccount;
                                        sk.c0(i2, jxbVar2, tl6Var2, v0eVar2, new Object[0]);
                                        return;
                                    }
                                    tl6Var2.a2(0, true, null, true);
                                    tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final ej6 ej6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final v0e v0eVar2 = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        v0e v0eVar22 = v0eVar2;
                        jxb jxbVar2 = jxbVar;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        ej6 ej6Var22 = ej6Var2;
                        switch (b) {
                            case 0:
                                tl6 tl6Var = ej6Var22.d0;
                                if (tl6Var.getParentActivity() != null) {
                                    ej6Var22.c0 = false;
                                    if (tLObject2 instanceof ahd) {
                                        tl6Var.F1(bundle22, (ahd) tLObject2, true);
                                        return;
                                    } else if (jxbVar2 != null && (str = jxbVar2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ej6Var22.getContext());
                                            String M0 = rf6.M0(2131748335, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            oc8 g = oc8.g();
                                            bfVar.X = pm.X2(rf6.a0(null, null, 2131748336, rf6.a(g.f("+" + ej6Var22.P))));
                                            c50.v(null, 2131747363, alertDialog$Builder, null);
                                            return;
                                        } else if (!jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) tl6Var).currentAccount;
                                            sk.c0(i, jxbVar2, tl6Var, v0eVar22, new Object[0]);
                                            return;
                                        } else {
                                            tl6Var.a2(0, true, null, true);
                                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                tl6 tl6Var2 = ej6Var22.d0;
                                if (tLObject2 instanceof ahd) {
                                    ahd ahdVar = (ahd) tLObject2;
                                    ogd ogdVar = ahdVar.type;
                                    if (ogdVar instanceof rgd) {
                                        ogdVar.email_pattern = ej6Var22.H.getString("emailPattern");
                                        ej6Var22.y = true;
                                    }
                                    tl6Var2.F1(bundle22, ahdVar, true);
                                    return;
                                } else if (jxbVar2 != null && (str2 = jxbVar2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) tl6Var2).currentAccount;
                                        sk.c0(i2, jxbVar2, tl6Var2, v0eVar22, new Object[0]);
                                        return;
                                    }
                                    tl6Var2.a2(0, true, null, true);
                                    tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
