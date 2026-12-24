package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class wq2 implements o7, iyc, k14, fk3, mv2, Continuation, jo9, OnSuccessListener, m8, k6b, hl6, ny2, y0d, ts4, ko9, we, bq7, e6, f09, iu3 {
    public final byte a;
    public final Object b;

    public wq2(pl plVar, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = w67Var;
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.i.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.v();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((iy3) obj).a((o7g) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g60) this.b).run();
        return true;
    }

    @Override
    public final void c(v0d v0dVar) {
        fx7 fx7Var = (fx7) ((oo4) this.b).b;
        fx7Var.e.execute(new ar7(fx7Var, v0dVar, (byte) 15));
    }

    @Override
    public final boolean d(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        sr2 sr2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        g76 g76Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final vo3 vo3Var = (vo3) this.b;
        if (vo3Var.R == 0.0f && vo3Var.r0 == 0.0f) {
            final long j = ((dn3) view).I;
            gq3 gq3Var = vo3Var.S0;
            x57.e0(((e) gq3Var).currentAccount).Q0(true);
            g76 K = g76.K(gq3Var, view);
            K.G.set(0, cn.M(8.0f), 0, 0);
            K.Z(l8c.a0(cn.M(12.0f), cn.M(12.0f), gq3Var.getThemedColor(l8c.X5)));
            K.d0(0.0f, cn.M(8.0f));
            gq3Var.P0 = K;
            if (uwc.C(j)) {
                tz0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == hwc.h(((e) gq3Var).currentAccount).e()) {
                    if (!gq3Var.U3) {
                        vo3 vo3Var2 = gq3Var.I0;
                        if (vo3Var2 != null) {
                            vo3Var2.n();
                        }
                    } else {
                        g76 g76Var2 = gq3Var.P0;
                        String M0 = xo6.M0(2131754377, null);
                        int i3 = l8c.z8;
                        int i4 = l8c.y8;
                        g76Var2.a(2131232398, null, M0, null, i3, i4, new um3(vo3Var, (byte) 1));
                        gq3Var.P0.a(2131232399, null, xo6.M0(2131754076, null), null, i3, i4, new um3(vo3Var, (byte) 2));
                        gq3Var.P0.a(2131232406, null, xo6.M0(2131745444, null), null, i3, i4, new um3(vo3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(j));
                    TLRPC.Chat N0 = gq3Var.getMessagesController().N0(Long.valueOf(-j));
                    String p = h58.p(j, 0L, false);
                    boolean k0 = NotificationsCustomSettingsActivity.k0(((e) gq3Var).currentAccount, j);
                    boolean R3 = pq7.v1(((e) gq3Var).currentAccount).R3();
                    boolean p2 = hwc.h(((e) gq3Var).currentAccount).p();
                    boolean K2 = pq7.v1(((e) gq3Var).currentAccount).R1().K(j);
                    boolean G = pq7.v1(((e) gq3Var).currentAccount).R1().G(j);
                    if (!R3 && j > 0 && !p2 && (drawable = vo3Var.getContext().getDrawable(2131232184)) != null) {
                        Drawable drawable2 = vo3Var.getContext().getDrawable(2131232396);
                        if (drawable2 != null) {
                            chat = N0;
                            n9c.x(vo3Var, drawable2, l8c.z8, gq3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = N0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        sr2Var = new sr2(drawable2, drawable);
                    } else {
                        chat = N0;
                        str = p;
                        sr2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && gq3Var.C3().i(j)) {
                        gq3Var.P0.a(2131232398, null, xo6.M0(2131754377, null), null, l8c.z8, l8c.y8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b2 = r4;
                                long j2 = j;
                                vo3 vo3Var3 = vo3Var;
                                switch (b2) {
                                    case 0:
                                        vo3Var3.S0.presentFragment(yx1.na(j2));
                                        return;
                                    case 1:
                                        gq3 gq3Var2 = vo3Var3.S0;
                                        cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        gq3 gq3Var3 = vo3Var3.S0;
                                        cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        gq3 gq3Var4 = vo3Var3.S0;
                                        i6 = ((e) gq3Var4).currentAccount;
                                        x57.e0(i6).S1(j2);
                                        gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        vo3Var3.S0.I0.j(j2);
                                        return;
                                    case 5:
                                        vo3Var3.S0.presentFragment(yx1.na(j2));
                                        return;
                                    default:
                                        vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (a2 != null && !a2.contact && x57.e0(((e) gq3Var).currentAccount).J(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g76 g76Var3 = gq3Var.P0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g76Var3.l(2131232128, xo6.M0(2131745154, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    g76Var3.l(2131232281, xo6.M0(2131747348, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (hh2.V(chat)) {
                        i2 = 2131747373;
                    } else {
                        i2 = 2131747361;
                    }
                    g76Var3.l(2131232103, xo6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z4);
                    if (k0 && i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final String str2 = str;
                    g76Var3.l(2131232271, xo6.M0(2131747425, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = a2;
                            String str4 = str2;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    i6 = ((e) gq3Var2).currentAccount;
                                    SharedPreferences.Editor edit = pq7.v1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    gq3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                                default:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    i7 = ((e) gq3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = pq7.v1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    gq3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    g76Var3.H();
                    if (!k0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    g76Var3.l(2131232427, xo6.M0(2131747422, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = a2;
                            String str4 = str2;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    i6 = ((e) gq3Var2).currentAccount;
                                    SharedPreferences.Editor edit = pq7.v1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    gq3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                                default:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    i7 = ((e) gq3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = pq7.v1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    gq3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    g76Var3.H();
                    if (!R3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    g76Var3.l(2131232408, xo6.M0(2131743005, null), new Runnable() {
                        @Override
                        public final void run() {
                            h8c h8cVar;
                            int i6;
                            h8c h8cVar2;
                            byte b2 = r3;
                            View view2 = view;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) gq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof dn3) {
                                                gq3Var2.I0.i((dn3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = vo3Var3.getContext();
                                    h8cVar = ((e) gq3Var2).resourceProvider;
                                    vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                    vlbVar.n1 = new uo3(vo3Var3, view2, (byte) 1);
                                    gq3Var2.showDialog(vlbVar);
                                    return;
                                default:
                                    Context context2 = vo3Var3.getContext();
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    h8cVar2 = ((e) gq3Var3).resourceProvider;
                                    vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                    vlbVar2.n1 = new uo3(vo3Var3, view2, (byte) 0);
                                    gq3Var3.showDialog(vlbVar2);
                                    return;
                            }
                        }
                    }, z7);
                    g76Var3.H();
                    if (!R3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M02 = xo6.M0(2131743005, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            h8c h8cVar;
                            int i6;
                            h8c h8cVar2;
                            byte b2 = r3;
                            View view2 = view;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) gq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof dn3) {
                                                gq3Var2.I0.i((dn3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = vo3Var3.getContext();
                                    h8cVar = ((e) gq3Var2).resourceProvider;
                                    vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                    vlbVar.n1 = new uo3(vo3Var3, view2, (byte) 1);
                                    gq3Var2.showDialog(vlbVar);
                                    return;
                                default:
                                    Context context2 = vo3Var3.getContext();
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    h8cVar2 = ((e) gq3Var3).resourceProvider;
                                    vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                    vlbVar2.n1 = new uo3(vo3Var3, view2, (byte) 0);
                                    gq3Var3.showDialog(vlbVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        g76Var = g76Var3;
                    } else {
                        g76Var3.a(2131232408, sr2Var, M02, null, l8c.z8, l8c.y8, runnable);
                        g76Var = g76Var3;
                    }
                    g76Var.H();
                    if (!z && !gq3Var.N3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    g76Var.l(2131232066, xo6.M0(2131754106, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z9);
                    g76Var.H();
                    g76Var.l(2131232424, xo6.M0(2131743360, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, (z || !gq3Var.N3()) ? false : false);
                    g76Var.H();
                    b = 3;
                    g76Var.l(2131232123, xo6.M0(2131744198, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            vo3 vo3Var3 = vo3Var;
                            switch (b2) {
                                case 0:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                case 1:
                                    gq3 gq3Var2 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var2, j, !gq3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    gq3 gq3Var3 = vo3Var3.S0;
                                    cn.h3(new wn3(gq3Var3, j, !gq3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    gq3 gq3Var4 = vo3Var3.S0;
                                    i6 = ((e) gq3Var4).currentAccount;
                                    x57.e0(i6).S1(j2);
                                    gq3Var4.getMessagesController().R1().l0(j2, true, false);
                                    return;
                                case 4:
                                    vo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    vo3Var3.S0.presentFragment(yx1.na(j2));
                                    return;
                                default:
                                    vo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                g76 g76Var4 = gq3Var.P0;
                g76Var4.i = b;
                g76Var4.d0(cn.M(-8.0f), cn.M(-10.0f));
                g76Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        htc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                j63 j63Var = (j63) obj2;
                HashSet hashSet = j63Var.V1;
                if (!j63Var.W1 && (G = j63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof TLRPC.User) {
                        j = ((TLRPC.User) obj).id;
                    } else if (obj instanceof TLRPC.Chat) {
                        j = ((TLRPC.Chat) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof rla) {
                        ((rla) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                return;
        }
    }

    @Override
    public final void h(int i) {
        ar2 ar2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                ar2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        ar2Var.a(z);
    }

    @Override
    public final void i(float f) {
        k1d k1dVar = ((f1d) this.b).b;
        if (k1dVar.f == f) {
            return;
        }
        k1dVar.f = f;
        k1dVar.c(false);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ql) obj).o((jd4) obj2);
                return;
            case 17:
                ((ql) obj).onSeekStarted((pl) obj2);
                return;
            case 18:
                ((ql) obj).i((ye3) obj2);
                return;
            default:
                ((ql) obj).a((w67) obj2);
                return;
        }
    }

    @Override
    public final void j(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ta2) this.b).e;
        hx3 hx3Var = (hx3) dataAutoDownloadActivity.c.get(i);
        if (hx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (hx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (hx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ix3.q(DataAutoDownloadActivity.p0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ix3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            ix3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = pq7.v1(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        ix3.q(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            vp9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void k(ne9 ne9Var) {
        y33 y33Var = (y33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        y33Var.b.set((y33) ne9Var.get());
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((zp3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bz2 bz2Var = (bz2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((htc) obj).d;
        if (i == 1) {
            TLRPC.User a2 = bz2Var.getMessagesController().a2(Long.valueOf(bz2Var.L));
            if (a2 != null && bz2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bz2Var.r, bz2Var.getParentActivity());
                String M0 = xo6.M0(2131751475, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131754056, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new lb2(bz2Var, a2, (byte) 10));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !bz2Var.b0;
            bz2Var.b0 = z;
            ((g5c) view).setChecked(z);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((m63) obj2).invoke(obj);
                return;
            case 9:
                ((o73) obj2).invoke(obj);
                return;
            case 10:
                ((o73) obj2).invoke(obj);
                return;
            case 11:
                ((o73) obj2).invoke(obj);
                return;
            default:
                ((e83) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((t33) this.b).call();
    }

    @Override
    public final Object w(rq2 rq2Var) {
        String str;
        String str2;
        String str3;
        bb7 bb7Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        kr4 kr4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        eua b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        hr4 hr4Var = (hr4) rq2Var.a(hr4.class);
        qr4 qr4Var = (qr4) rq2Var.a(qr4.class);
        qa8 l = rq2Var.l(y33.class);
        qa8 l2 = rq2Var.l(ml.class);
        qa8 l3 = rq2Var.l(cs4.class);
        ExecutorService executorService = (ExecutorService) rq2Var.g(crashlyticsRegistrar.c);
        hr4Var.a();
        Context context = hr4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        bb7 bb7Var2 = new bb7((ExecutorService) rq2Var.g(crashlyticsRegistrar.a), (ExecutorService) rq2Var.g(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((xb0) s59.a.b(context)).a;
        obj.a = str7;
        File filesDir = context.getFilesDir();
        obj.b = filesDir;
        if (str7.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            if (str7.length() > 40) {
                replaceAll = bs2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        am4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        am4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        am4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        am4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        am4.c(file5);
        obj.h = file5;
        ub3 ub3Var = new ub3(hr4Var);
        ky5 ky5Var = new ky5(context, packageName, qr4Var, ub3Var);
        y33 y33Var = new y33(l);
        ol olVar = new ol(l2);
        r33 r33Var = new r33(ub3Var, obj);
        ks4 ks4Var = ks4.a;
        eta etaVar = eta.a;
        ks4 ks4Var2 = ks4.a;
        is4 a = ks4.a(etaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + etaVar + " already registered.");
        } else {
            a.b = r33Var;
            Log.d("FirebaseSessions", "Subscriber " + etaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        eg1 eg1Var = new eg1(hr4Var, ky5Var, y33Var, ub3Var, new nl(olVar), new nl(olVar), obj, r33Var, new zp8(l3, (byte) 11), bb7Var2);
        bb7 bb7Var3 = (bb7) eg1Var.n;
        hr4Var.a();
        String str9 = hr4Var.c.b;
        int e = bs2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = bs2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new e41(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    bb7Var3 = bb7Var3;
                }
                bb7Var = bb7Var3;
                str4 = str9;
            } else {
                bb7Var = bb7Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            bb7Var = bb7Var3;
            str4 = str9;
            i = 0;
            i2 = 1;
            i3 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i8 = y50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            e41 e41Var = (e41) obj2;
            String str10 = e41Var.a;
            String str11 = e41Var.b;
            String str12 = e41Var.c;
            int i10 = size;
            StringBuilder l4 = xyb.l("Build id for ", str10, " on ", str11, ": ");
            l4.append(str12);
            String sb2 = l4.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            et a2 = et.a(context, ky5Var, str13, str3, arrayList, new ab7(context, (byte) 24));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            cyf cyfVar = new cyf((byte) 21);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = ky5Var.d();
            ?? obj3 = new Object();
            dw8 dw8Var = new dw8(obj3, (byte) 17);
            ew6 ew6Var = new ew6((am4) obj);
            Locale locale = Locale.US;
            oi3 oi3Var = new oi3(yz6.m("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), cyfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = ky5.h;
            String r = rl4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = bs2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = bs2.e(context, "com.crashlytics.android.build_id", "string");
            }
            if (e5 != 0) {
                str5 = context.getResources().getString(e5);
            } else {
                str5 = null;
            }
            String[] strArr = {str5, str13, str16, str15};
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < 4) {
                String str19 = strArr[i11];
                String[] strArr2 = strArr;
                if (str19 != null) {
                    arrayList2.add(str19.replace("-", "").toLowerCase(Locale.US));
                }
                i11++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj4 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj4);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = bs2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            lf1 lf1Var = new lf1(context, new zua(str13, r, replaceAll2, replaceAll3, ky5Var, str6, str16, str15, ax2.h(i4)), obj3, dw8Var, ew6Var, oi3Var, ub3Var);
            AtomicReference atomicReference = (AtomicReference) lf1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) lf1Var.g;
            if (((Context) lf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zua) lf1Var.c).f) && (b = lf1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                eua b2 = lf1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                ub3 ub3Var2 = (ub3) lf1Var.f;
                Task task2 = ub3Var2.h.getTask();
                synchronized (ub3Var2.c) {
                    task = ub3Var2.d.getTask();
                }
                onSuccessTask = q46.c(task2, task).onSuccessTask((g53) bb7Var2.b, new aj4(lf1Var, bb7Var2, false, (byte) 29));
            }
            onSuccessTask.addOnFailureListener(executorService, new jr4((byte) 4));
            am4 am4Var = (am4) eg1Var.h;
            Context context2 = (Context) eg1Var.a;
            boolean c = bs2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", bs2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str20 = a2.b;
            if (!c) {
                if (Log.isLoggable(str8, 2)) {
                    Log.v(str8, "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str20)) {
                Log.e(str8, ".");
                Log.e(str8, ".     |  | ");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".   \\ |  | /");
                Log.e(str8, ".    \\    /");
                Log.e(str8, ".     \\  /");
                Log.e(str8, ".      \\/");
                Log.e(str8, ".");
                Log.e(str8, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e(str8, ".");
                Log.e(str8, ".      /\\");
                Log.e(str8, ".     /  \\");
                Log.e(str8, ".    /    \\");
                Log.e(str8, ".   / |  | \\");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".");
                w5c.h("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new u81().a;
            try {
                eg1Var.e = new ab7("crash_marker", am4Var, (byte) 17);
                eg1Var.d = new ab7("initialization_marker", am4Var, (byte) 17);
                bb7 bb7Var4 = bb7Var;
                am4 am4Var2 = new am4(str21, am4Var, bb7Var4);
                bm2 bm2Var = new bm2(am4Var);
                ct4 ct4Var = new ct4(new x9b[]{new cyf((byte) 25)});
                ((qa8) ((zp8) eg1Var.m).b).a(new qf8((byte) 26));
                eg1Var.f = new v33((Context) eg1Var.a, (ky5) eg1Var.g, (ub3) eg1Var.b, (am4) eg1Var.h, (ab7) eg1Var.e, a2, am4Var2, bm2Var, bta.d((Context) eg1Var.a, (ky5) eg1Var.g, (am4) eg1Var.h, a2, bm2Var, am4Var2, ct4Var, lf1Var, (aj4) eg1Var.c, (r33) eg1Var.k, (bb7) eg1Var.n), (y33) eg1Var.l, (nl) eg1Var.j, (r33) eg1Var.k, (bb7) eg1Var.n);
                ab7 ab7Var = (ab7) eg1Var.d;
                boolean exists = new File((File) ((am4) ab7Var.c).c, (String) ab7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((g53) bb7Var4.b).a.submit(new hm(eg1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                v33 v33Var = (v33) eg1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((g53) v33Var.e.b).a(new a03(v33Var, str21, (byte) 5));
                f53 f53Var = new f53(new n4a(v33Var, (byte) 25), lf1Var, defaultUncaughtExceptionHandler, v33Var.j);
                v33Var.n = f53Var;
                Thread.setDefaultUncaughtExceptionHandler(f53Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((v33) eg1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    eg1Var.b(lf1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((g53) bb7Var4.b).a(new w33(eg1Var, lf1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                eg1Var.f = null;
            }
            kr4Var = new kr4(eg1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            kr4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = j19.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return kr4Var;
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        ((ij2) this.b).run();
    }

    public wq2(pl plVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
