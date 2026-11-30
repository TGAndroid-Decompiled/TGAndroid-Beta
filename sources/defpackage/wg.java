package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
public final class wg implements gt7, rp5, mz0, mh7, hj, ga9, yn3, ha6, ze6, fd, ca9, xt2, mgc {
    public final byte a;
    public final int b;
    public final Object c;

    public wg(qq1 qq1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = qq1Var;
        this.b = i;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = ((qq1) this.c).b;
        int i = this.b;
        if (i == 15 && gd2.T(cv1Var.e)) {
            TLRPC.Chat chat = cv1Var.e;
            if (!chat.megagroup || gd2.t0(chat)) {
                cv1Var.getMessagesController().V(2, cv1Var.l6, z);
                return;
            }
        }
        if (i != 15) {
            lq7 notificationCenter = cv1Var.getNotificationCenter();
            int i2 = lq7.s;
            notificationCenter.n(cv1Var, i2);
            cv1Var.getNotificationCenter().k(i2, new Object[0]);
            cv1Var.finishFragment();
            cv1Var.getNotificationCenter().k(lq7.J2, Long.valueOf(cv1Var.l6), cv1Var.f, cv1Var.e, Boolean.valueOf(z));
            return;
        }
        cv1Var.Ga(cv1Var.s4, z);
    }

    @Override
    public final void a(float[] fArr, long j, int i) {
        Object obj;
        switch (this.a) {
            case 7:
                po3 po3Var = (po3) this.c;
                int i2 = this.b;
                if (!po3Var.h && i2 == po3Var.p) {
                    if (fArr != null && DictationAsr.E()) {
                        po3Var.c.d(DictationLid.d, fArr, i);
                    }
                    zn3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    cn3 cn3Var = null;
                    if (l != null) {
                        if (l.c) {
                            String str = l.a;
                            cn3 cn3Var2 = po3Var.l;
                            an3 M = DictationAsr.M(str, cn3Var2, false, false);
                            if (M != null) {
                                cn3Var = new cn3(M, str, (ArrayList) cn3Var2.d, (byte) 0);
                            }
                            if (cn3Var != null) {
                                DictationLid.j(l.a);
                                po3Var.k(l.a);
                            }
                        } else {
                            cn3Var = DictationAsr.Z(DictationLid.d, fArr, po3Var.l, false);
                            if (cn3Var != null) {
                                po3Var.k(cn3Var.t());
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder("tinyasr stop: tinylid ");
                    sb.append(i);
                    sb.append(" ms speech in ");
                    sb.append(j);
                    sb.append(" ms: ");
                    sb.append(l);
                    sb.append(" → ");
                    if (cn3Var != null) {
                        obj = cn3Var;
                    } else {
                        obj = "-";
                    }
                    sb.append(obj);
                    Log.d("Dictation", sb.toString());
                    if (cn3Var != null) {
                        an3 an3Var = (an3) cn3Var.b;
                        cn3 cn3Var3 = po3Var.l;
                        if (an3Var != ((an3) cn3Var3.b) || !((String) cn3Var.c).equals((String) cn3Var3.c)) {
                            po3Var.i(cn3Var);
                            return;
                        }
                    }
                    po3Var.e();
                    return;
                }
                return;
            default:
                za6 za6Var = (za6) this.c;
                za6Var.x.b.add(new c70(za6Var, this.b, fArr, i, j));
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        z46 z46Var;
        z46 z46Var2;
        cz6 cz6Var = (cz6) this.c;
        int i = this.b;
        try {
            try {
                z46Var2 = (z46) ((da6) obj).get();
                u0f.l(z46Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                xjd.g("MediaSessionStub", "Library operation failed", e);
                String str = z46.d;
                mda mdaVar = new mda("no error message provided", -1, Bundle.EMPTY);
                z46Var = new z46(mdaVar.a, SystemClock.elapsedRealtime(), mdaVar);
                z46Var2 = z46Var;
                bz6 bz6Var = cz6Var.e;
                bz6Var.getClass();
                bz6Var.d(i, z46Var2);
            } catch (CancellationException e2) {
                xjd.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = z46.d;
                mda mdaVar2 = new mda("no error message provided", 1, Bundle.EMPTY);
                z46Var = new z46(mdaVar2.a, SystemClock.elapsedRealtime(), mdaVar2);
                z46Var2 = z46Var;
                bz6 bz6Var2 = cz6Var.e;
                bz6Var2.getClass();
                bz6Var2.d(i, z46Var2);
            } catch (ExecutionException e3) {
                e = e3;
                xjd.g("MediaSessionStub", "Library operation failed", e);
                String str3 = z46.d;
                mda mdaVar3 = new mda("no error message provided", -1, Bundle.EMPTY);
                z46Var = new z46(mdaVar3.a, SystemClock.elapsedRealtime(), mdaVar3);
                z46Var2 = z46Var;
                bz6 bz6Var22 = cz6Var.e;
                bz6Var22.getClass();
                bz6Var22.d(i, z46Var2);
            }
            bz6 bz6Var222 = cz6Var.e;
            bz6Var222.getClass();
            bz6Var222.d(i, z46Var2);
        } catch (RemoteException e4) {
            xjd.g("MediaSessionStub", "Failed to send result to browser " + cz6Var, e4);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        String str = LaunchActivity.C1;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            a77 a77Var = (a77) entry.getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            kba.B(this.b).q0(iba.d(messageMedia2, a77.B0(a77Var.k), a77Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) == i2) {
            xd6 D0 = xd6.D0();
            if (D0.r == null) {
                synchronized (D0) {
                    if (D0.r == null) {
                        Locale locale = D0.y;
                        if (locale == null) {
                            locale = Locale.getDefault();
                        }
                        D0.r = xd6.k(D0.O0(2131742316, "formatterMonthOnly", null), "MMMM", locale);
                    }
                }
            }
            return D0.r.format(calendar.getTimeInMillis());
        }
        return xd6.D0().u0().format(calendar.getTimeInMillis());
    }

    @Override
    public final void cancel() {
        ConnectionsManager.getInstance(((j01) this.c).a).cancelRequest(this.b, true);
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return ((ep7) this.c).D0(this.b, accVar, view);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).k0(view, i2, i);
                return;
            default:
                bl7 bl7Var = (bl7) obj;
                yk7 yk7Var = bl7Var.T1;
                HashSet hashSet = bl7Var.Y1;
                if (view instanceof w6a) {
                    TLRPC.User user = ((w6a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        bl7Var.d2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() == i2 + 1) {
                        hashSet.remove(Long.valueOf(j));
                        String G = xd6.G(bl7Var.k2, "BotMultiContactsSelectorLimit", new Object[0]);
                        ex0 ex0Var = bl7Var.c;
                        new e31(ex0Var, bl7Var.J0).Q(2131623982, 36, G).k(true);
                        try {
                            ex0Var.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    yk7Var.b(true, hashSet, new tk7(bl7Var, (byte) 2), null);
                    bl7Var.c1(true, false);
                    if (!TextUtils.isEmpty(bl7Var.e2)) {
                        bl7Var.e2 = null;
                        yk7Var.setText("");
                        hl.r(bl7Var.o2);
                        bl7Var.b1(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        lj8 lj8Var = (lj8) obj;
        lj8Var.r(this.b, (lv6) this.c);
    }

    @Override
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int run() {
        e76 e76Var = ((wa6) this.c).c;
        int M = hl.M(60.0f);
        int i = this.b;
        e76Var.g1(i, M);
        return i;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    ef7.s1(i2).H3("spambot", (e) b00.g(1, arrayList), 1, null);
                    return;
                }
                return;
            case 13:
                ak6 ak6Var = ((zj6) obj).h0;
                if (wec.t0 != i2) {
                    ((LaunchActivity) ak6Var.getParentActivity()).N0(i2);
                }
                ak6Var.finishFragment();
                return;
            case 17:
                g48 g48Var = ((r38) obj).a;
                g48Var.B1(g48Var.Z[i2]);
                return;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().l2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.e4();
                profileActivity.d.s(i2);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int i;
        y10 y10Var = (y10) this.c;
        if (this.b == y10Var.b) {
            i20 i20Var = y10Var.e;
            Bitmap n = imageReceiver.n();
            if ((n != null && imageReceiver.C()) || imageReceiver.B()) {
                i = hl.M(64.0f);
            } else {
                i = 0;
            }
            z10 z10Var = i20Var.C1;
            ValueAnimator valueAnimator = i20Var.M2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i20Var.M2 = null;
            }
            if (z10Var.getCustomPaddingRight() != i) {
                ValueAnimator ofInt = ValueAnimator.ofInt(z10Var.getCustomPaddingRight(), i);
                i20Var.M2 = ofInt;
                if (i == 0) {
                    ofInt.setStartDelay(200L);
                    i20Var.M2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                i20Var.M2.setInterpolator(new DecelerateInterpolator());
                i20Var.M2.addUpdateListener(new g0(i20Var, (byte) 9));
                i20Var.M2.start();
            }
            if (i20Var.b2.getTag() != null) {
                i20Var.c2.setImageBitmap(n);
            }
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                hl.e3(new at(i, i3, (wc2) obj, (byte) 3), 16L);
                return;
            default:
                hl.e3(new at(i, i3, (qc2) obj, (byte) 4), 16L);
                return;
        }
    }

    public wg(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public wg(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
