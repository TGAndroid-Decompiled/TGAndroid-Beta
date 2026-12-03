package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yb2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        i66 i66Var = (i66) this.b;
        f29 f29Var = (f29) this.c;
        synchronized (i66Var) {
            if (i66Var.b == null) {
                i66Var.a.add(f29Var);
            } else {
                i66Var.b.add(f29Var.get());
            }
        }
    }

    @Override
    public final void run() {
        rf3 rf3Var;
        int i;
        int i2 = 4;
        m1d m1dVar = null;
        switch (this.a) {
            case 0:
                ((zb2) this.b).y.d.Q = false;
                ((j06) this.c).run();
                return;
            case 1:
                ((zb2) this.b).y.d.P = false;
                ((k06) this.c).run();
                return;
            case 2:
                dc2 dc2Var = ((zb2) this.b).y.d;
                dc2Var.P = false;
                dc2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 3:
                zb2 zb2Var = (zb2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                zb2Var.h = true;
                zb2Var.c.setChecked(true);
                return;
            case 4:
                md2 md2Var = (md2) this.b;
                u87 u87Var = (u87) this.c;
                if (md2Var.T5 == u87Var && md2Var.E8 && md2Var.ib != null) {
                    if (((wj8) bk8.b.get(Long.valueOf(u87Var.F0().id))) != null) {
                        md2Var.J8 = md2Var.I8;
                        md2Var.H8 = true;
                        md2Var.ib.l1(md2Var, false);
                        return;
                    }
                    md2Var.ib.A0(md2Var, false);
                    return;
                }
                return;
            case 5:
                ((md2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 6:
                ((md2) this.b).post(new wc2((md2) this.c, (byte) 6));
                return;
            case 7:
                ((wd2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((bg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((cg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((cg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                qg2 qg2Var = ((rg2) this.b).f;
                qg2Var.b = System.currentTimeMillis();
                qg2Var.c = true;
                ((cg2) this.c).onComplete(null);
                return;
            case 13:
                pu0 pu0Var = (pu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    m1dVar = new m1d(bitmap, 0, null);
                }
                pu0Var.a(m1dVar);
                return;
            case 14:
                ((sh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                TLRPC.User user = (TLRPC.User) this.c;
                sh2 sh2Var = ((ih2) this.b).a;
                if (c41.a(sh2Var)) {
                    c41.C(user.first_name, sh2Var).j();
                    return;
                }
                return;
            case 16:
                uh2 uh2Var = (uh2) this.b;
                x41.a(uh2Var.a).b();
                ((oi7) this.c).run();
                uh2Var.dismiss();
                return;
            case 17:
                ((ci2) this.b).c0((TLObject) this.c);
                return;
            case 18:
                tk2 tk2Var = (tk2) this.b;
                View view = (View) this.c;
                sk2 sk2Var = (sk2) tk2Var.d;
                if ((tk2Var.a & 2) != 0) {
                    boolean W0 = sk2Var.W0(view, tk2Var.b, tk2Var.c);
                    int i3 = tk2Var.a;
                    if (W0) {
                        tk2Var.a = i3 & (-3);
                        tk2Var.e = null;
                        view.performHapticFeedback(0);
                        tk2Var.a = (tk2Var.a | 4) & (-11);
                        tk2Var.e = null;
                        return;
                    }
                    tk2Var.a = i3 | 8;
                    return;
                }
                return;
            case 19:
                ((qq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                zp2 zp2Var = (zp2) this.b;
                zp2Var.getClass();
                zp2Var.presentFragment(cw1.ga(((up2) this.c).b.id));
                return;
            case 21:
                ((oq2) this.b).p1.presentFragment(cw1.ga(((up2) this.c).b.id));
                return;
            case 22:
                yy7 yy7Var = (yy7) this.b;
                f29 f29Var = (f29) this.c;
                if (yy7Var.b == yy7.d) {
                    synchronized (yy7Var) {
                        rf3Var = yy7Var.a;
                        yy7Var.a = null;
                        yy7Var.b = f29Var;
                    }
                    rf3Var.i(f29Var);
                    return;
                }
                knb.g("provide() can be called only once.");
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((p17) this.b).F((qu2) this.c);
                return;
            case 26:
                ((jx2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                jx2 jx2Var = (jx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    jx2Var.f0.add(tL_contact);
                    jx2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                jx2Var.d(true);
                es7 notificationCenter = jx2Var.getNotificationCenter();
                int i4 = ah7.u5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                jx2 jx2Var2 = (jx2) this.b;
                ws8 ws8Var = (ws8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    jx2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = ygc.h(i6).f();
                                if (f != null) {
                                    String str = account.name;
                                    i = i2;
                                    if (str.equals("" + f.id)) {
                                        accountManager.removeAccount(account, null, null);
                                    }
                                } else {
                                    i = i2;
                                }
                                i6++;
                                i2 = i;
                            } else {
                                i = i2;
                            }
                        }
                        i5++;
                        i2 = i;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + jx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    jx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                jx2Var2.getMessagesStorage().b1(new HashMap(), false, true);
                jx2Var2.getMessagesStorage().e1(new ArrayList(), true);
                jx2Var2.b0.clear();
                jx2Var2.f0.clear();
                jx2Var2.g0.clear();
                jx2Var2.h0.clear();
                jx2Var2.j0.clear();
                jx2Var2.i0.clear();
                jx2Var2.c0.clear();
                jx2Var2.d0.clear();
                jx2Var2.e0.clear();
                jx2Var2.x.clear();
                jx2Var2.k0.clear();
                jx2Var2.l0.clear();
                jx2Var2.m0.clear();
                jx2Var2.getNotificationCenter().k(25, new Object[0]);
                jx2Var2.A(0L, false);
                ws8Var.run();
                return;
            default:
                ((jx2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
