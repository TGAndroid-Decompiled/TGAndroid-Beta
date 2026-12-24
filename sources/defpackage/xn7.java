package defpackage;

import android.content.Context;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class xn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public xn7(yx1 yx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = yx1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn7.b():void");
    }

    private final void c() {
        vd2 vd2Var = (vd2) this.c;
        xd2 xd2Var = vd2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.r2, xd2Var.getContext());
        String M0 = xo6.M0(2131743118, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131743119, null);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new wi(vd2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void d() {
        pe2 pe2Var = (pe2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        te2 te2Var = pe2Var.y.d;
        te2Var.S = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            te2Var.T = true;
            te2Var.getMessagesController().v5(chat.id, 0L, false, false, false, new oe2(pe2Var, (byte) 1), new ke2(pe2Var, chat, (byte) 4));
        }
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        gq3 gq3Var = ((xp3) this.c).b;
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
                h58 notificationsController = gq3Var.getNotificationsController();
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
        d51 d51Var = new d51(gq3Var.getParentActivity(), null);
        TextView textView = d51Var.b;
        if (z) {
            G = xo6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = xo6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            d51Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d51Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w51.g(gq3Var, d51Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn7.f():void");
    }

    private final void g() {
        hm4 hm4Var;
        ok4 ok4Var = (ok4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            hm4Var = (hm4) ok4Var.h.get(str);
        } else {
            hm4Var = (hm4) ok4Var.n.get(str);
        }
        ok4Var.y.remove(str);
        if (hm4Var != null) {
            ok4Var.n.remove(str);
            ok4Var.e.remove(hm4Var);
            ok4Var.f.remove(hm4Var);
            if (hm4Var.m != 3) {
                hm4Var.m = (byte) 2;
                Utilities.d.b(new dm4(hm4Var, (byte) 1));
                String str2 = hm4Var.l;
                if (str2 == null) {
                    Set set = n90.a;
                } else {
                    n90.a.remove(str2);
                }
                hm4Var.o.a();
                hm4Var.b();
            }
        }
    }

    private final void h() {
        ((nw4) this.c).V0((kw4) this.d, !this.b);
    }

    private final void i() {
        h35 h35Var = (h35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = h35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            h35Var.h = messages_botresults.next_offset;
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
            h35Var.d = false;
            h35Var.F(false);
            h35Var.f();
        }
    }

    private final void j() {
        uf5 uf5Var = (uf5) this.c;
        l32 l32Var = (l32) this.d;
        boolean z = this.b;
        if (!uf5Var.b) {
            try {
                if (l32Var.b == ((pf5) l32Var.c).l()) {
                    scf.b = uf5Var;
                    LaunchActivity launchActivity = LaunchActivity.O1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        uf5Var.e = launchActivity;
                        try {
                            if (z) {
                                uf5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                uf5Var.d();
                            } else {
                                uf5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            uf5Var.a();
                            return;
                        }
                    }
                    uf5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                uf5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                tk4.g(e2, true);
                uf5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void k() {
        ym5 ym5Var = (ym5) this.c;
        ym5 ym5Var2 = (ym5) this.d;
        if (this.b) {
            ym5Var.y.removeView(ym5Var2);
        }
        ym5Var2.setVisibility(8);
        ym5Var.D0 = null;
    }

    private final void l() {
        wz5 wz5Var = (wz5) this.c;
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
                    int z = imageReceiver.z(i2);
                    if (z != 0) {
                        if (i == 0) {
                            HashMap hashMap = wz5Var.l;
                            SparseArray sparseArray = wz5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                uz5 uz5Var = (uz5) hashMap.get(str);
                                if (uz5Var != null) {
                                    ArrayList arrayList = uz5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        uz5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        kz5 kz5Var = (kz5) wz5Var.k.get(z);
                        if (kz5Var != null) {
                            kz5Var.b(imageReceiver);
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

    private final void m() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((ef) this.d).dismiss();
        if (!this.b) {
            cn.h3(new mc6(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void n() {
        hk0 hk0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hk0 hk0Var2 = (hk0) this.d;
        String str = LaunchActivity.J1;
        ((ApplicationLoaderImpl) a.a).getClass();
        kk0 e = kk0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            hk0Var = new hk0(str2, i, e.c);
        } else {
            hk0Var = null;
        }
        if (hk0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!kk0.e().j) {
                if (this.b || hk0Var2 == null || (yxa.S(hk0Var.b, hk0Var2.b) && hk0Var.a > hk0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new tvc(launchActivity, hk0Var).show();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void o() {
        String str = LaunchActivity.J1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn7.run():void");
    }

    public xn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public xn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public xn7(boolean z, b73 b73Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = b73Var;
        this.d = context;
    }
}
