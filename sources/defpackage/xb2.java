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
public final class xb2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        r66 r66Var = (r66) this.b;
        m39 m39Var = (m39) this.c;
        synchronized (r66Var) {
            if (r66Var.b == null) {
                r66Var.a.add(m39Var);
            } else {
                r66Var.b.add(m39Var.get());
            }
        }
    }

    @Override
    public final void run() {
        qf3 qf3Var;
        int i;
        int i2 = 4;
        c3d c3dVar = null;
        switch (this.a) {
            case 0:
                ((yb2) this.b).y.d.Q = false;
                ((s06) this.c).run();
                return;
            case 1:
                ((yb2) this.b).y.d.P = false;
                ((t06) this.c).run();
                return;
            case 2:
                cc2 cc2Var = ((yb2) this.b).y.d;
                cc2Var.P = false;
                cc2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 3:
                yb2 yb2Var = (yb2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                yb2Var.h = true;
                yb2Var.c.setChecked(true);
                return;
            case 4:
                ld2 ld2Var = (ld2) this.b;
                e97 e97Var = (e97) this.c;
                if (ld2Var.T5 == e97Var && ld2Var.E8 && ld2Var.ib != null) {
                    if (((dl8) il8.b.get(Long.valueOf(e97Var.F0().id))) != null) {
                        ld2Var.J8 = ld2Var.I8;
                        ld2Var.H8 = true;
                        ld2Var.ib.m1(ld2Var, false);
                        return;
                    }
                    ld2Var.ib.B0(ld2Var, false);
                    return;
                }
                return;
            case 5:
                ((ld2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 6:
                ((ld2) this.b).post(new vc2((ld2) this.c, (byte) 6));
                return;
            case 7:
                ((vd2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((ag2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((bg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((bg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                pg2 pg2Var = ((qg2) this.b).f;
                pg2Var.b = System.currentTimeMillis();
                pg2Var.c = true;
                ((bg2) this.c).onComplete(null);
                return;
            case 13:
                pu0 pu0Var = (pu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    c3dVar = new c3d(bitmap, 0, null);
                }
                pu0Var.a(c3dVar);
                return;
            case 14:
                ((rh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                TLRPC.User user = (TLRPC.User) this.c;
                rh2 rh2Var = ((hh2) this.b).a;
                if (c41.a(rh2Var)) {
                    c41.C(user.first_name, rh2Var).j();
                    return;
                }
                return;
            case 16:
                th2 th2Var = (th2) this.b;
                x41.a(th2Var.a).b();
                ((yi7) this.c).run();
                th2Var.dismiss();
                return;
            case 17:
                ((bi2) this.b).c0((TLObject) this.c);
                return;
            case 18:
                sk2 sk2Var = (sk2) this.b;
                View view = (View) this.c;
                rk2 rk2Var = (rk2) sk2Var.d;
                if ((sk2Var.a & 2) != 0) {
                    boolean Y0 = rk2Var.Y0(view, sk2Var.b, sk2Var.c);
                    int i3 = sk2Var.a;
                    if (Y0) {
                        sk2Var.a = i3 & (-3);
                        sk2Var.e = null;
                        view.performHapticFeedback(0);
                        sk2Var.a = (sk2Var.a | 4) & (-11);
                        sk2Var.e = null;
                        return;
                    }
                    sk2Var.a = i3 | 8;
                    return;
                }
                return;
            case 19:
                ((qq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                zp2 zp2Var = (zp2) this.b;
                zp2Var.getClass();
                zp2Var.presentFragment(bw1.ga(((up2) this.c).b.id));
                return;
            case 21:
                ((oq2) this.b).p1.presentFragment(bw1.ga(((up2) this.c).b.id));
                return;
            case 22:
                g08 g08Var = (g08) this.b;
                m39 m39Var = (m39) this.c;
                if (g08Var.b == g08.d) {
                    synchronized (g08Var) {
                        qf3Var = g08Var.a;
                        g08Var.a = null;
                        g08Var.b = m39Var;
                    }
                    qf3Var.h(m39Var);
                    return;
                }
                xob.c("provide() can be called only once.");
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((z17) this.b).F((qu2) this.c);
                return;
            case 26:
                ((ix2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                ix2 ix2Var = (ix2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    ix2Var.f0.add(tL_contact);
                    ix2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                ix2Var.d(true);
                rt7 notificationCenter = ix2Var.getNotificationCenter();
                int i4 = kh7.u5;
                notificationCenter.k(2, 1);
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                ix2 ix2Var2 = (ix2) this.b;
                gu8 gu8Var = (gu8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    ix2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = nic.h(i6).f();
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
                    Account account2 = new Account("" + ix2Var2.getUserConfig().e(), "org.telegram.messenger");
                    ix2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                ix2Var2.getMessagesStorage().b1(new HashMap(), false, true);
                ix2Var2.getMessagesStorage().e1(new ArrayList(), true);
                ix2Var2.b0.clear();
                ix2Var2.f0.clear();
                ix2Var2.g0.clear();
                ix2Var2.h0.clear();
                ix2Var2.j0.clear();
                ix2Var2.i0.clear();
                ix2Var2.c0.clear();
                ix2Var2.d0.clear();
                ix2Var2.e0.clear();
                ix2Var2.x.clear();
                ix2Var2.k0.clear();
                ix2Var2.l0.clear();
                ix2Var2.m0.clear();
                ix2Var2.getNotificationCenter().k(25, new Object[0]);
                ix2Var2.A(0L, false);
                gu8Var.run();
                return;
            default:
                ((ix2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
