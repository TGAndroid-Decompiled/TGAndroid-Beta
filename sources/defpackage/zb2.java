package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zb2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        f96 f96Var = (f96) this.b;
        n59 n59Var = (n59) this.c;
        synchronized (f96Var) {
            if (f96Var.b == null) {
                f96Var.a.add(n59Var);
            } else {
                f96Var.b.add(n59Var.get());
            }
        }
    }

    @Override
    public final void run() {
        bh3 bh3Var;
        int i;
        int i2 = 4;
        qsf qsfVar = null;
        switch (this.a) {
            case 0:
                dc2 dc2Var = (dc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof uad) {
                    uad uadVar = (uad) tLObject;
                    dc2Var.getMessagesController().j4(uadVar.chats, false);
                    ArrayList<tub> arrayList = uadVar.chats;
                    dc2Var.w = arrayList;
                    Iterator<tub> it = arrayList.iterator();
                    while (it.hasNext()) {
                        tub next = it.next();
                        if (pe2.c0(next) || pe2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                dc2Var.x = false;
                dc2Var.y = true;
                dc2Var.o0();
                return;
            case 1:
                ((dc2) ((m82) ((kb2) this.b).H).e).S = false;
                ((j36) this.c).run();
                return;
            case 2:
                ((dc2) ((m82) ((kb2) this.b).H).e).T = false;
                ((i36) this.c).run();
                return;
            case 3:
                dc2 dc2Var2 = (dc2) ((m82) ((kb2) this.b).H).e;
                dc2Var2.S = false;
                dc2Var2.T = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                kb2 kb2Var = (kb2) this.b;
                ((tub) this.c).join_request = true;
                kb2Var.h = true;
                kb2Var.c.setChecked(true);
                return;
            case 5:
                od2 od2Var = (od2) this.b;
                xa7 xa7Var = (xa7) this.c;
                if (od2Var.W5 == xa7Var && od2Var.J8 && od2Var.rb != null) {
                    if (((bn8) gn8.b.get(Long.valueOf(xa7Var.I0().id))) != null) {
                        od2Var.O8 = od2Var.N8;
                        od2Var.M8 = true;
                        od2Var.rb.s1(od2Var, false);
                        return;
                    }
                    od2Var.rb.G0(od2Var, false);
                    return;
                }
                return;
            case 6:
                ((od2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((od2) this.b).post(new wc2((od2) this.c, (byte) 8));
                return;
            case 8:
                ((yd2) this.b).a.getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((dg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((eg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((eg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                rg2 rg2Var = ((sg2) this.b).f;
                rg2Var.b = System.currentTimeMillis();
                rg2Var.c = true;
                ((eg2) this.c).onComplete(null);
                return;
            case 14:
                hv0 hv0Var = (hv0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    qsfVar = new qsf(bitmap, 0, null);
                }
                hv0Var.a(qsfVar);
                return;
            case 15:
                ((uh2) this.b).getMessagesController().j3(0, ((ezc) this.c).chats.get(0).id, true);
                return;
            case 16:
                qzc qzcVar = (qzc) this.c;
                uh2 uh2Var = ((lh2) this.b).a;
                if (u41.a(uh2Var)) {
                    u41.C(qzcVar.first_name, uh2Var).j();
                    return;
                }
                return;
            case 17:
                yh2 yh2Var = (yh2) this.b;
                p51.a(yh2Var.a).b();
                ((sk7) this.c).run();
                yh2Var.dismiss();
                return;
            case 18:
                ((hi2) this.b).k0((TLObject) this.c);
                return;
            case 19:
                vk2 vk2Var = (vk2) this.b;
                View view = (View) this.c;
                uk2 uk2Var = (uk2) vk2Var.d;
                if ((vk2Var.a & 2) != 0) {
                    boolean I0 = uk2Var.I0(view, vk2Var.b, vk2Var.c);
                    int i3 = vk2Var.a;
                    if (I0) {
                        vk2Var.a = i3 & (-3);
                        vk2Var.e = null;
                        view.performHapticFeedback(0);
                        vk2Var.a = (vk2Var.a | 4) & (-11);
                        vk2Var.e = null;
                        return;
                    }
                    vk2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((vq2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                fq2 fq2Var = (fq2) this.b;
                fq2Var.getClass();
                fq2Var.presentFragment(yv1.ra(((zp2) this.c).b.id));
                return;
            case 22:
                ((tq2) this.b).s1.presentFragment(yv1.ra(((zp2) this.c).b.id));
                return;
            case 23:
                v28 v28Var = (v28) this.b;
                n59 n59Var = (n59) this.c;
                if (v28Var.b == v28.d) {
                    synchronized (v28Var) {
                        bh3Var = v28Var.a;
                        v28Var.a = null;
                        v28Var.b = n59Var;
                    }
                    bh3Var.g(n59Var);
                    return;
                }
                vce.b("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((ezc) this.c);
                return;
            case 26:
                ((bl2) this.b).p((tu2) this.c);
                return;
            case 27:
                ((hx2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                hx2 hx2Var = (hx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    qzc qzcVar2 = (qzc) entry.getKey();
                    rxb rxbVar = (rxb) entry.getValue();
                    qzcVar2.contact = true;
                    hx2Var.i0.add(rxbVar);
                    hx2Var.j0.put(Long.valueOf(qzcVar2.id), rxbVar);
                }
                hx2Var.d(true);
                yv7 notificationCenter = hx2Var.getNotificationCenter();
                int i4 = gj7.A5;
                notificationCenter.k(2, 1);
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                hx2 hx2Var2 = (hx2) this.b;
                cw8 cw8Var = (cw8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    hx2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                qzc f = b6f.h(i6).f();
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
                    Account account2 = new Account("" + hx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    hx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                hx2Var2.getMessagesStorage().e1(new HashMap(), false, true);
                hx2Var2.getMessagesStorage().h1(new ArrayList(), true);
                hx2Var2.e0.clear();
                hx2Var2.i0.clear();
                hx2Var2.j0.clear();
                hx2Var2.k0.clear();
                hx2Var2.m0.clear();
                hx2Var2.l0.clear();
                hx2Var2.f0.clear();
                hx2Var2.g0.clear();
                hx2Var2.h0.clear();
                hx2Var2.x.clear();
                hx2Var2.n0.clear();
                hx2Var2.o0.clear();
                hx2Var2.p0.clear();
                hx2Var2.getNotificationCenter().k(25, new Object[0]);
                hx2Var2.A(0L, false);
                cw8Var.run();
                return;
        }
    }
}
