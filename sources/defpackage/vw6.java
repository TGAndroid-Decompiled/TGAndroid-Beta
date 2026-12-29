package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vw6 implements RequestDelegate {
    public final byte a;
    public final zz6 b;

    public vw6(zz6 zz6Var, byte b) {
        this.a = b;
        this.b = zz6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    nm.h3(new mz6(zz6Var, (byte) 11));
                    return;
                }
                zz6Var.getMessagesController().d4((y1d) tLObject, false);
                nm.h3(new mz6(zz6Var, (byte) 12));
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                nm.h3(new qz6(zz6Var, tL_error, tLObject, (byte) 0));
                return;
            case 4:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    nm.h3(new uw6(zz6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    zz6Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        zz6 zz6Var2 = zz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var3 = zz6Var;
                                    zz6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    zz6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    zz6Var3.getUserConfig().u(false);
                                    zz6Var3.v1(zz6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (zz6Var3.currentAccount == t9f.w0) {
                                            zz6Var3.o1(au5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    zz6Var2.getMessagesStorage().a.b(new mz6(zz6Var2, (byte) 13));
                                    zz6Var2.j0[0].clear();
                                    ex7.f(zz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var4 = zz6Var;
                                    zz6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    zz6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    zz6Var4.getUserConfig().u(false);
                                    zz6Var4.v1(zz6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof bdd) {
                                    zz6Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof add) {
                                    add addVar = (add) tLObject2;
                                    zz6Var2.A1(addVar.hash, currentTimeMillis2, addVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var5 = zz6Var;
                                    zz6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    zz6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    zz6Var5.getUserConfig().u(false);
                                    zz6Var5.v1(zz6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    zz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    zz6 zz6Var6 = zz6Var;
                                    zz6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    zz6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    zz6Var6.getUserConfig().u(false);
                                    zz6Var6.v1(zz6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
