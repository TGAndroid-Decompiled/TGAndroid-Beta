package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wqa implements nu7 {
    public boolean E;
    public final k7d F;
    public boolean f;
    public boolean h;
    public final tqa[] n;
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

    public wqa(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof r02) {
            r02 r02Var = (r02) eVar;
            long a = r02Var.a();
            this.r = a;
            this.w = r02Var.N();
            this.s = r02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new xkc(this) {
                    public final wqa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        wqa wqaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = wqaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                wqaVar.f = booleanValue;
                                wqaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((xqa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = wqaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                wqaVar.f = booleanValue2;
                                wqaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((xqa) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new xkc(this) {
                        public final wqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            wqa wqaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = wqaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    wqaVar.f = booleanValue;
                                    wqaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((xqa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = wqaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    wqaVar.f = booleanValue2;
                                    wqaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((xqa) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof zr6) {
            this.r = ((zr6) eVar).e;
        } else if (eVar instanceof am3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && fi3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new tqa[9];
        int i2 = 0;
        while (true) {
            tqa[] tqaVarArr = this.n;
            if (i2 >= tqaVarArr.length) {
                break;
            }
            tqaVarArr[i2] = new tqa();
            tqa tqaVar = this.n[i2];
            if (fi3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            tqaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        ru7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar = new k7d(notificationCenter, this);
        k7dVar.b(ru7.Z);
        k7dVar.b(ru7.Y);
        k7dVar.b(1);
        k7dVar.b(ru7.J);
        k7dVar.b(ru7.X);
        k7dVar.b(ru7.v);
        k7dVar.b(ru7.o0);
        k7dVar.b(ru7.V);
        k7dVar.b(ru7.a2);
        k7dVar.b(ru7.C5);
        k7dVar.b(ru7.j3);
        this.F = k7dVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            rx6 mediaDataController = eVar.getMediaDataController();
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
            k7d k7dVar = this.F;
            if (k7dVar != null) {
                k7dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
