package defpackage;

import android.os.Build;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class we7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public we7(gw1 gw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = gw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we7.a():void");
    }

    private final void b() {
        int i;
        int i2;
        TLObject tLObject = (TLObject) this.d;
        gw1 gw1Var = ((qv1) this.c).a;
        gw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            yw6.d0(i2).M1(tL_messages_stickerSet, false);
            if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    t04 t04Var = new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
                    boolean X7 = gw1Var.X7();
                    t04Var.g0 = X7;
                    t04Var.h = X7;
                    gw1Var.showDialog(t04Var);
                    return;
                }
                icb icbVar = new icb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Da);
                boolean X72 = gw1Var.X7();
                icbVar.g0 = X72;
                icbVar.h = X72;
                gw1Var.showDialog(icbVar);
                return;
            }
            return;
        }
        h41 b0 = h41.b0(gw1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, fg6.M0(i, null)).k(true);
    }

    private final void c() {
        dc2 dc2Var = (dc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        hc2 hc2Var = dc2Var.y.d;
        hc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            hc2Var.Q = true;
            hc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new bc2(dc2Var, (byte) 1), new cc2(dc2Var, chat, (byte) 3));
        }
    }

    private final void d() {
        ((ep2) this.c).T0((mkc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        xl3 xl3Var = ((ol3) this.c).b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null) {
                xv7 notificationsController = xl3Var.getNotificationsController();
                long j = dialog.id;
                if (z) {
                    i = 3;
                } else {
                    i = 4;
                }
                notificationsController.T(j, i, 0L);
                i3++;
            }
            i2++;
        }
        g31 g31Var = new g31(xl3Var.getParentActivity(), null);
        TextView textView = g31Var.b;
        if (z) {
            G = fg6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = fg6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            g31Var.h(2131624055, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            g31Var.h(2131624061, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        z31.g(xl3Var, g31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we7.f():void");
    }

    private final void g() {
        ug4 ug4Var;
        df4 df4Var = (df4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            ug4Var = (ug4) df4Var.h.get(str);
        } else {
            ug4Var = (ug4) df4Var.n.get(str);
        }
        df4Var.y.remove(str);
        if (ug4Var != null) {
            df4Var.n.remove(str);
            df4Var.e.remove(ug4Var);
            df4Var.f.remove(ug4Var);
            if (ug4Var.m != 3) {
                ug4Var.m = (byte) 2;
                Utilities.d.b(new qg4(ug4Var, (byte) 1));
                String str2 = ug4Var.l;
                if (str2 == null) {
                    Set set = w70.a;
                } else {
                    w70.a.remove(str2);
                }
                ug4Var.o.a();
                ug4Var.b();
            }
        }
    }

    private final void h() {
        ((rh4) this.c).c0((qq4) this.d, !this.b);
    }

    private final void i() {
        ((tq4) this.c).U0((qq4) this.d, !this.b);
    }

    private final void j() {
        gx4 gx4Var = (gx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = gx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            gx4Var.h = messages_botresults.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < messages_botresults.results.size(); i++) {
                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i);
                TLRPC.Document document = botInlineResult.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = botInlineResult.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (botInlineResult.content != null) {
                        arrayList.add(botInlineResult);
                    }
                }
            }
            gx4Var.d = false;
            gx4Var.F(false);
            gx4Var.f();
        }
    }

    private final void k() {
        x75 x75Var = (x75) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (!x75Var.b) {
            try {
                if (m12Var.b == ((s75) m12Var.c).l()) {
                    swe.b = x75Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.t().P()) {
                        x75Var.e = launchActivity;
                        try {
                            if (z) {
                                x75Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                x75Var.d();
                            } else {
                                x75Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            x75Var.a();
                            return;
                        }
                    }
                    x75Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                x75Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                if4.g(e2, true);
                x75Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        te5 te5Var = (te5) this.c;
        te5 te5Var2 = (te5) this.d;
        if (this.b) {
            te5Var.y.removeView(te5Var2);
        }
        te5Var2.setVisibility(8);
        te5Var.A0 = null;
    }

    private final void m() {
        rr5 rr5Var = (rr5) this.c;
        ImageReceiver imageReceiver = (ImageReceiver) this.d;
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i < 3) {
                if (i <= 0 || this.b) {
                    if (i == 0) {
                        i2 = 1;
                    } else if (i == 1) {
                        i2 = 0;
                    }
                    int A = imageReceiver.A(i2);
                    if (A != 0) {
                        if (i == 0) {
                            HashMap hashMap = rr5Var.l;
                            SparseArray sparseArray = rr5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                pr5 pr5Var = (pr5) hashMap.get(str);
                                if (pr5Var != null) {
                                    ArrayList arrayList = pr5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        pr5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        fr5 fr5Var = (fr5) rr5Var.k.get(A);
                        if (fr5Var != null) {
                            fr5Var.b(imageReceiver);
                        }
                    }
                    i++;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((wd) this.d).dismiss();
        if (!this.b) {
            ul.f3(new v36(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void p() {
        pi0 pi0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        pi0 pi0Var2 = (pi0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        si0 e = si0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            pi0Var = new pi0(str2, i, e.c);
        } else {
            pi0Var = null;
        }
        if (pi0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!si0.e().j) {
                if (this.b || pi0Var2 == null || (fma.Q(pi0Var.b, pi0Var2.b) && pi0Var.a > pi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new fic(launchActivity, pi0Var).show();
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void q() {
        vq6 vq6Var = (vq6) this.c;
        vq6Var.getMessagesController().O1().r0(vq6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we7.run():void");
    }

    public we7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public we7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
