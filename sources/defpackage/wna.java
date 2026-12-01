package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wna implements jr7 {
    public boolean E;
    public final rda F;
    public boolean f;
    public boolean h;
    public final tna[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    public wna(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof yz1) {
            yz1 yz1Var = (yz1) eVar;
            long a = yz1Var.a();
            this.r = a;
            this.w = yz1Var.M();
            this.s = yz1Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new shc(this) {
                    public final wna b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        wna wnaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = wnaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                wnaVar.f = booleanValue;
                                wnaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((xna) arrayList.get(i2)).Q();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = wnaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                wnaVar.f = booleanValue2;
                                wnaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((xna) arrayList2.get(i2)).Q();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.h1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.g1;
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().F1().f(a2, new shc(this) {
                        public final wna b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            wna wnaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = wnaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    wnaVar.f = booleanValue;
                                    wnaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((xna) arrayList.get(i2)).Q();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = wnaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    wnaVar.f = booleanValue2;
                                    wnaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((xna) arrayList2.get(i2)).Q();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof kp6) {
            this.r = ((kp6) eVar).e;
        } else if (eVar instanceof yk3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && bh3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new tna[9];
        int i2 = 0;
        while (true) {
            tna[] tnaVarArr = this.n;
            if (i2 >= tnaVarArr.length) {
                break;
            }
            tnaVarArr[i2] = new tna();
            tna tnaVar = this.n[i2];
            if (bh3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            tnaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        nr7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar = new rda(notificationCenter, this);
        rdaVar.b(nr7.X);
        rdaVar.b(nr7.W);
        rdaVar.b(1);
        rdaVar.b(nr7.J);
        rdaVar.b(nr7.V);
        rdaVar.b(nr7.v);
        rdaVar.b(nr7.m0);
        rdaVar.b(nr7.T);
        rdaVar.b(nr7.Y1);
        rdaVar.b(nr7.A5);
        rdaVar.b(nr7.h3);
        this.F = rdaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            ov6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            rda rdaVar = this.F;
            if (rdaVar != null) {
                rdaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wna.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
