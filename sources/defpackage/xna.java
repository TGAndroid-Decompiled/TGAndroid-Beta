package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xna implements kr7 {
    public boolean E;
    public final sda F;
    public boolean f;
    public boolean h;
    public final una[] n;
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

    public xna(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof yz1) {
            yz1 yz1Var = (yz1) eVar;
            long a = yz1Var.a();
            this.r = a;
            this.w = yz1Var.N();
            this.s = yz1Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new vhc(this) {
                    public final xna b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        xna xnaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = xnaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                xnaVar.f = booleanValue;
                                xnaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((yna) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = xnaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                xnaVar.f = booleanValue2;
                                xnaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((yna) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new vhc(this) {
                        public final xna b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            xna xnaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = xnaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    xnaVar.f = booleanValue;
                                    xnaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((yna) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = xnaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    xnaVar.f = booleanValue2;
                                    xnaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((yna) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof jp6) {
            this.r = ((jp6) eVar).e;
        } else if (eVar instanceof yk3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && bh3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new una[9];
        int i2 = 0;
        while (true) {
            una[] unaVarArr = this.n;
            if (i2 >= unaVarArr.length) {
                break;
            }
            unaVarArr[i2] = new una();
            una unaVar = this.n[i2];
            if (bh3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            unaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        or7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar = new sda(notificationCenter, this);
        sdaVar.b(or7.X);
        sdaVar.b(or7.W);
        sdaVar.b(1);
        sdaVar.b(or7.J);
        sdaVar.b(or7.V);
        sdaVar.b(or7.v);
        sdaVar.b(or7.m0);
        sdaVar.b(or7.T);
        sdaVar.b(or7.Y1);
        sdaVar.b(or7.A5);
        sdaVar.b(or7.h3);
        this.F = sdaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            nv6 mediaDataController = eVar.getMediaDataController();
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
            sda sdaVar = this.F;
            if (sdaVar != null) {
                sdaVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xna.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
