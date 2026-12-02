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
        h66 h66Var = (h66) this.b;
        f29 f29Var = (f29) this.c;
        synchronized (h66Var) {
            if (h66Var.b == null) {
                h66Var.a.add(f29Var);
            } else {
                h66Var.b.add(f29Var.get());
            }
        }
    }

    @Override
    public final void run() {
        qf3 qf3Var;
        int i;
        int i2 = 4;
        m1d m1dVar = null;
        switch (this.a) {
            case 0:
                ((yb2) this.b).y.d.Q = false;
                ((i06) this.c).run();
                return;
            case 1:
                ((yb2) this.b).y.d.P = false;
                ((j06) this.c).run();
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
                t87 t87Var = (t87) this.c;
                if (ld2Var.T5 == t87Var && ld2Var.E8 && ld2Var.ib != null) {
                    if (((wj8) bk8.b.get(Long.valueOf(t87Var.F0().id))) != null) {
                        ld2Var.J8 = ld2Var.I8;
                        ld2Var.H8 = true;
                        ld2Var.ib.l1(ld2Var, false);
                        return;
                    }
                    ld2Var.ib.A0(ld2Var, false);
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
                ou0 ou0Var = (ou0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    m1dVar = new m1d(bitmap, 0, null);
                }
                ou0Var.a(m1dVar);
                return;
            case 14:
                ((rh2) this.b).getMessagesController().d3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                TLRPC.User user = (TLRPC.User) this.c;
                rh2 rh2Var = ((hh2) this.b).a;
                if (b41.a(rh2Var)) {
                    b41.C(user.first_name, rh2Var).j();
                    return;
                }
                return;
            case 16:
                th2 th2Var = (th2) this.b;
                w41.a(th2Var.a).b();
                ((ni7) this.c).run();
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
                    boolean W0 = rk2Var.W0(view, sk2Var.b, sk2Var.c);
                    int i3 = sk2Var.a;
                    if (W0) {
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
                ((pq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                yp2 yp2Var = (yp2) this.b;
                yp2Var.getClass();
                yp2Var.presentFragment(bw1.ga(((tp2) this.c).b.id));
                return;
            case 21:
                ((nq2) this.b).p1.presentFragment(bw1.ga(((tp2) this.c).b.id));
                return;
            case 22:
                yy7 yy7Var = (yy7) this.b;
                f29 f29Var = (f29) this.c;
                if (yy7Var.b == yy7.d) {
                    synchronized (yy7Var) {
                        qf3Var = yy7Var.a;
                        yy7Var.a = null;
                        yy7Var.b = f29Var;
                    }
                    qf3Var.i(f29Var);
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
                ((o17) this.b).F((pu2) this.c);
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
                es7 notificationCenter = ix2Var.getNotificationCenter();
                int i4 = zg7.s5;
                notificationCenter.k(2, 1);
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                ix2 ix2Var2 = (ix2) this.b;
                ws8 ws8Var = (ws8) this.c;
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
                    Account account2 = new Account("" + ix2Var2.getUserConfig().e(), "org.telegram.messenger");
                    ix2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                ix2Var2.getMessagesStorage().a1(new HashMap(), false, true);
                ix2Var2.getMessagesStorage().d1(new ArrayList(), true);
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
                ws8Var.run();
                return;
            default:
                ((ix2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
