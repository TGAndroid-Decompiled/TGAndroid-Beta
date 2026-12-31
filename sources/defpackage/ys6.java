package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class ys6 implements RequestDelegate {
    public final byte a;
    public final cw6 b;

    public ys6(cw6 cw6Var, byte b) {
        this.a = b;
        this.b = cw6Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (jxbVar != null) {
                    pm.h3(new rv6(cw6Var, (byte) 10));
                    return;
                }
                cw6Var.getMessagesController().d4((g8d) tLObject, false);
                pm.h3(new rv6(cw6Var, (byte) 11));
                return;
            case 2:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                pm.h3(new ft6(cw6Var, jxbVar, tLObject, (byte) 0));
                return;
            case 4:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    pm.h3(new xs6(cw6Var, (dpd) tLObject, (byte) 1));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof gkd) {
                    cw6Var.z1((gkd) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        cw6 cw6Var2 = cw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    cw6 cw6Var3 = cw6Var;
                                    cw6Var3.getUserConfig().h0 = dpdVar.set.short_name;
                                    cw6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    cw6Var3.getUserConfig().u(false);
                                    cw6Var3.v1(cw6Var3.getUserConfig().h0, false, dpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < dpdVar.documents.size(); i++) {
                                        if (cw6Var3.currentAccount == zhf.w0) {
                                            cw6Var3.o1(tq5.c(dpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    cw6Var2.getMessagesStorage().a.b(new rv6(cw6Var2, (byte) 13));
                                    cw6Var2.j0[0].clear();
                                    ws7.f(cw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof hld) {
                                    cw6Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof gld) {
                                    gld gldVar = (gld) tLObject2;
                                    cw6Var2.A1(gldVar.hash, currentTimeMillis2, gldVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 3:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar2 = (dpd) tLObject2;
                                    cw6 cw6Var4 = cw6Var;
                                    cw6Var4.getUserConfig().g0 = dpdVar2.set.short_name;
                                    cw6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    cw6Var4.getUserConfig().u(false);
                                    cw6Var4.v1(cw6Var4.getUserConfig().g0, false, dpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var4.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            case 4:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar3 = (dpd) tLObject2;
                                    cw6 cw6Var5 = cw6Var;
                                    cw6Var5.getUserConfig().i0 = dpdVar3.set.short_name;
                                    cw6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    cw6Var5.getUserConfig().u(false);
                                    cw6Var5.v1(cw6Var5.getUserConfig().i0, false, dpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar4 = (dpd) tLObject2;
                                    cw6 cw6Var6 = cw6Var;
                                    cw6Var6.getUserConfig().f0 = dpdVar4.set.short_name;
                                    cw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    cw6Var6.getUserConfig().u(false);
                                    cw6Var6.v1(cw6Var6.getUserConfig().f0, false, dpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    cw6Var6.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
