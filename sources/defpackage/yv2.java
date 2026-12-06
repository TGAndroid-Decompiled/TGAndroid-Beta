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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class yv2 implements kkc, xw3, wf3, os2, Continuation, rd9, OnSuccessListener, m8, mua, pc6, ov2, of3, bn4, sd9, td, ch7, e6, aq8, vp3, by7, fxa {
    public final byte a;
    public final Object b;

    public yv2(ik ikVar, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = xx6Var;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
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
            DictationAsr.p();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((tt3) obj).a((ll2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((q40) this.b).run();
        return true;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        yfc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                l33 l33Var = (l33) obj2;
                HashSet hashSet = l33Var.S1;
                if (!l33Var.T1 && (G = l33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof haa) {
                        ((haa) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                return;
        }
    }

    @Override
    public final boolean d(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        uo2 uo2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        sy5 sy5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final mk3 mk3Var = (mk3) this.b;
        if (mk3Var.O == 0.0f && mk3Var.o0 == 0.0f) {
            final long j = ((si3) view).F;
            xl3 xl3Var = mk3Var.P0;
            yw6.d0(xl3.h2(xl3Var)).P0(true);
            sy5 K = sy5.K(xl3Var, view);
            K.G.set(0, ul.M(8.0f), 0, 0);
            K.Z(svb.c0(ul.M(12.0f), ul.M(12.0f), xl3Var.getThemedColor(svb.d6)));
            K.d0(0.0f, ul.M(8.0f));
            xl3Var.M0 = K;
            if (ijc.C(j)) {
                by0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == uic.h(xl3.i2(xl3Var)).e()) {
                    if (!xl3Var.R3) {
                        mk3 mk3Var2 = xl3Var.F0;
                        if (mk3Var2 != null) {
                            mk3Var2.n();
                        }
                    } else {
                        sy5 sy5Var2 = xl3Var.M0;
                        String M0 = fg6.M0(2131754377, null);
                        int i3 = svb.F8;
                        int i4 = svb.E8;
                        sy5Var2.a(2131232391, null, M0, null, i3, i4, new ki3(mk3Var, (byte) 1));
                        xl3Var.M0.a(2131232392, null, fg6.M0(2131754108, null), null, i3, i4, new ki3(mk3Var, (byte) 2));
                        xl3Var.M0.a(2131232399, null, fg6.M0(2131745558, null), null, i3, i4, new ki3(mk3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = xl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = xv7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(xl3.j2(xl3Var), j);
                    boolean N3 = qh7.s1(xl3.k2(xl3Var)).N3();
                    boolean p2 = uic.h(xl3.l2(xl3Var)).p();
                    boolean K2 = qh7.s1(xl3.m2(xl3Var)).O1().K(j);
                    boolean G = qh7.s1(xl3.n2(xl3Var)).O1().G(j);
                    if (!N3 && j > 0 && !p2 && (drawable = mk3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = mk3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            qwb.x(mk3Var, drawable2, svb.F8, xl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M02;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        uo2Var = new uo2(drawable2, drawable);
                    } else {
                        chat = M02;
                        str = p;
                        uo2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && xl3Var.u3().i(j)) {
                        xl3Var.M0.a(2131232391, null, fg6.M0(2131754377, null), null, svb.F8, svb.E8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b2 = r4;
                                long j2 = j;
                                mk3 mk3Var3 = mk3Var;
                                switch (b2) {
                                    case 0:
                                        mk3Var3.P0.presentFragment(gw1.ga(j2));
                                        return;
                                    case 1:
                                        xl3 xl3Var2 = mk3Var3.P0;
                                        ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        xl3 xl3Var3 = mk3Var3.P0;
                                        ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        xl3 xl3Var4 = mk3Var3.P0;
                                        i6 = ((e) xl3Var4).currentAccount;
                                        yw6.d0(i6).R1(j2);
                                        xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        mk3Var3.P0.F0.j(j2);
                                        return;
                                    case 5:
                                        mk3Var3.P0.presentFragment(gw1.ga(j2));
                                        return;
                                    default:
                                        mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact && yw6.d0(xl3.o2(xl3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sy5 sy5Var3 = xl3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sy5Var3.l(2131232121, fg6.M0(2131745274, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sy5Var3.l(2131232274, fg6.M0(2131747461, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (se2.V(chat)) {
                        i2 = 2131747486;
                    } else {
                        i2 = 2131747474;
                    }
                    sy5Var3.l(2131232096, fg6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, z4);
                    if (d0 && i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final String str2 = str;
                    sy5Var3.l(2131232264, fg6.M0(2131747538, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    i6 = ((e) xl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = qh7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    xl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, str3)), null, null).j();
                                    return;
                                default:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    i7 = ((e) xl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = qh7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    xl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    sy5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sy5Var3.l(2131232420, fg6.M0(2131747535, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    i6 = ((e) xl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = qh7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    xl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, str3)), null, null).j();
                                    return;
                                default:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    i7 = ((e) xl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = qh7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    xl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    sy5Var3.H();
                    if (!N3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    sy5Var3.l(2131232401, fg6.M0(2131743156, null), new Runnable() {
                        @Override
                        public final void run() {
                            nvb nvbVar;
                            int i6;
                            nvb nvbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) xl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof si3) {
                                                xl3Var2.F0.i((si3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = mk3Var3.getContext();
                                    nvbVar = ((e) xl3Var2).resourceProvider;
                                    v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                    v9bVar.k1 = new lk3(mk3Var3, view2, (byte) 1);
                                    xl3Var2.showDialog(v9bVar);
                                    return;
                                default:
                                    Context context2 = mk3Var3.getContext();
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    nvbVar2 = ((e) xl3Var3).resourceProvider;
                                    v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                    v9bVar2.k1 = new lk3(mk3Var3, view2, (byte) 0);
                                    xl3Var3.showDialog(v9bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    sy5Var3.H();
                    if (!N3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = fg6.M0(2131743156, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            nvb nvbVar;
                            int i6;
                            nvb nvbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) xl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof si3) {
                                                xl3Var2.F0.i((si3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = mk3Var3.getContext();
                                    nvbVar = ((e) xl3Var2).resourceProvider;
                                    v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                    v9bVar.k1 = new lk3(mk3Var3, view2, (byte) 1);
                                    xl3Var2.showDialog(v9bVar);
                                    return;
                                default:
                                    Context context2 = mk3Var3.getContext();
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    nvbVar2 = ((e) xl3Var3).resourceProvider;
                                    v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                    v9bVar2.k1 = new lk3(mk3Var3, view2, (byte) 0);
                                    xl3Var3.showDialog(v9bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        sy5Var = sy5Var3;
                    } else {
                        sy5Var3.a(2131232401, uo2Var, M03, null, svb.F8, svb.E8, runnable);
                        sy5Var = sy5Var3;
                    }
                    sy5Var.H();
                    if (!z && !xl3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    sy5Var.l(2131232059, fg6.M0(2131754138, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, z9);
                    sy5Var.H();
                    sy5Var.l(2131232417, fg6.M0(2131743511, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, (z || !xl3Var.F3()) ? false : false);
                    sy5Var.H();
                    b = 3;
                    sy5Var.l(2131232116, fg6.M0(2131744347, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            mk3 mk3Var3 = mk3Var;
                            switch (b2) {
                                case 0:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                case 1:
                                    xl3 xl3Var2 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var2, j, !xl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    xl3 xl3Var3 = mk3Var3.P0;
                                    ul.f3(new mj3(xl3Var3, j, !xl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    xl3 xl3Var4 = mk3Var3.P0;
                                    i6 = ((e) xl3Var4).currentAccount;
                                    yw6.d0(i6).R1(j2);
                                    xl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    mk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    mk3Var3.P0.presentFragment(gw1.ga(j2));
                                    return;
                                default:
                                    mk3Var3.P0.presentFragment(ProfileActivity.a3(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                sy5 sy5Var4 = xl3Var.M0;
                sy5Var4.i = b;
                sy5Var4.d0(ul.M(-8.0f), ul.M(-10.0f));
                sy5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        String str;
        String str2;
        String str3;
        f27 f27Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        rl4 rl4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        mia b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ol4 ol4Var = (ol4) vn2Var.b(ol4.class);
        xl4 xl4Var = (xl4) vn2Var.b(xl4.class);
        n08 o = vn2Var.o(b13.class);
        n08 o2 = vn2Var.o(fk.class);
        n08 o3 = vn2Var.o(jm4.class);
        ExecutorService executorService = (ExecutorService) vn2Var.j(crashlyticsRegistrar.c);
        ol4Var.a();
        Context context = ol4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        f27 f27Var2 = new f27((ExecutorService) vn2Var.j(crashlyticsRegistrar.a), (ExecutorService) vn2Var.j(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ga0) jv8.a.b(context)).a;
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
                replaceAll = dp2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ng4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        ng4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        ng4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        ng4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        ng4.c(file5);
        obj.h = file5;
        t83 t83Var = new t83(ol4Var);
        iq5 iq5Var = new iq5(context, packageName, xl4Var, t83Var);
        b13 b13Var = new b13(o);
        hk hkVar = new hk(o2);
        v03 v03Var = new v03(t83Var, obj);
        sm4 sm4Var = sm4.a;
        nha nhaVar = nha.a;
        sm4 sm4Var2 = sm4.a;
        qm4 a = sm4.a(nhaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + nhaVar + " already registered.");
        } else {
            a.b = v03Var;
            Log.d("FirebaseSessions", "Subscriber " + nhaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        fe1 fe1Var = new fe1(ol4Var, iq5Var, b13Var, t83Var, new gk(hkVar), new gk(hkVar), obj, v03Var, new sg9(o3, (byte) 0), f27Var2);
        f27 f27Var3 = (f27) fe1Var.n;
        ol4Var.a();
        String str9 = ol4Var.c.b;
        int e = dp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = dp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 2;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new h21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    f27Var3 = f27Var3;
                }
                f27Var = f27Var3;
                str4 = str9;
            } else {
                f27Var = f27Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            f27Var = f27Var3;
            str4 = str9;
            i = 2;
            i2 = 1;
            i3 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i8 = f10.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            h21 h21Var = (h21) obj2;
            String str10 = h21Var.a;
            String str11 = h21Var.b;
            String str12 = h21Var.c;
            int i10 = size;
            StringBuilder l = pvb.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        int i11 = i;
        String str13 = str4;
        try {
            vr a2 = vr.a(context, iq5Var, str13, str3, arrayList, new fj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, i11)) {
                Log.v(str8, str14, null);
            }
            grf grfVar = new grf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = iq5Var.d();
            lcf lcfVar = new lcf((byte) 27);
            cp8 cp8Var = new cp8(lcfVar, (byte) 15);
            v35 v35Var = new v35((ng4) obj);
            Locale locale = Locale.US;
            xe3 xe3Var = new xe3(xg4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), grfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = iq5.h;
            String p = xg4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = dp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = dp2.e(context, "com.crashlytics.android.build_id", "string");
            }
            if (e5 != 0) {
                str5 = context.getResources().getString(e5);
            } else {
                str5 = null;
            }
            String[] strArr = {str5, str13, str16, str15};
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            while (i12 < 4) {
                String str19 = strArr[i12];
                String[] strArr2 = strArr;
                if (str19 != null) {
                    arrayList2.add(str19.replace("-", "").toLowerCase(Locale.US));
                }
                i12++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj3 = arrayList2.get(i13);
                i13++;
                sb3.append((String) obj3);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = dp2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            md1 md1Var = new md1(context, new gja(str13, p, replaceAll2, replaceAll3, iq5Var, str6, str16, str15, gu2.f(i4)), lcfVar, cp8Var, v35Var, xe3Var, t83Var);
            AtomicReference atomicReference = (AtomicReference) md1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) md1Var.g;
            if (((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((gja) md1Var.c).f) && (b2 = md1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                mia b3 = md1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                t83 t83Var2 = (t83) md1Var.f;
                Task task2 = t83Var2.h.getTask();
                synchronized (t83Var2.c) {
                    task = t83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = dw5.c(task2, task).onSuccessTask((j23) f27Var2.b, new xp4(md1Var, f27Var2, false, (byte) 25));
            }
            onSuccessTask.addOnFailureListener(executorService, new ql4(b));
            ng4 ng4Var = (ng4) fe1Var.h;
            Context context2 = (Context) fe1Var.a;
            boolean c = dp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", dp2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                fpb.c("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new v61().a;
            try {
                fe1Var.e = new e27("crash_marker", ng4Var, false, (byte) 16);
                fe1Var.d = new e27("initialization_marker", ng4Var, false, (byte) 16);
                f27 f27Var4 = f27Var;
                ss2 ss2Var = new ss2(str21, ng4Var, f27Var4);
                fj2 fj2Var = new fj2(ng4Var);
                xp4 xp4Var = new xp4(new aya[]{new grf((byte) 24)});
                ((n08) ((sg9) fe1Var.m).b).a(new hb8((byte) 20));
                fe1Var.f = new z03((Context) fe1Var.a, (iq5) fe1Var.g, (t83) fe1Var.b, (ng4) fe1Var.h, (e27) fe1Var.e, a2, ss2Var, fj2Var, kha.d((Context) fe1Var.a, (iq5) fe1Var.g, (ng4) fe1Var.h, a2, fj2Var, ss2Var, xp4Var, md1Var, (xp4) fe1Var.c, (v03) fe1Var.k, (f27) fe1Var.n), (b13) fe1Var.l, (gk) fe1Var.j, (v03) fe1Var.k, (f27) fe1Var.n);
                e27 e27Var = (e27) fe1Var.d;
                boolean exists = new File((File) ((ng4) e27Var.c).c, (String) e27Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((j23) f27Var4.b).a.submit(new al(fe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                z03 z03Var = (z03) fe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((j23) z03Var.e.b).a(new dx2(z03Var, str21, (byte) 4));
                i23 i23Var = new i23(new v35(z03Var, (byte) 19), md1Var, defaultUncaughtExceptionHandler, z03Var.j);
                z03Var.n = i23Var;
                Thread.setDefaultUncaughtExceptionHandler(i23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((z03) fe1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    fe1Var.b(md1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((j23) f27Var4.b).a(new a13(fe1Var, md1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                fe1Var.f = null;
            }
            rl4Var = new rl4(fe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            rl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = er8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return rl4Var;
    }

    @Override
    public final void e(axa axaVar, float f, float f2) {
        ((jw3) this.b).i(axaVar, f, f2);
    }

    @Override
    public final void f(float f) {
        wmc wmcVar = ((rmc) this.b).b;
        if (wmcVar.f == f) {
            return;
        }
        wmcVar.f = f;
        wmcVar.c(false);
    }

    @Override
    public final void g(v39 v39Var) {
        b13 b13Var = (b13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        b13Var.b.set((b13) v39Var.get());
    }

    @Override
    public final void h(Canvas canvas, float f, Rect rect, Paint paint) {
        ((ql3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final ig9 i(int i, l9c l9cVar, int[] iArr) {
        mf3 mf3Var = (mf3) this.b;
        vs5 p = ys5.p();
        for (int i2 = 0; i2 < l9cVar.a; i2++) {
            p.c(new jf3(i, l9cVar, i2, mf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((jk) obj).u((j84) obj2);
                return;
            case 15:
                ((jk) obj).onSeekStarted((ik) obj2);
                return;
            case 16:
                ((jk) obj).j((tb3) obj2);
                return;
            default:
                ((jk) obj).a((xx6) obj2);
                return;
        }
    }

    @Override
    public final void j(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((v30) this.b).e;
        rs3 rs3Var = (rs3) dataAutoDownloadActivity.c.get(i);
        if (rs3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (rs3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (rs3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ss3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ss3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            ss3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = qh7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ss3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            ef9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dw2 dw2Var = (dw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((yfc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = dw2Var.getMessagesController().X1(Long.valueOf(dw2Var.I));
            if (X1 != null && dw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dw2Var.r, dw2Var.getParentActivity());
                String M0 = fg6.M0(2131751510, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131754088, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new j92(dw2Var, X1, (byte) 10));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !dw2Var.Y;
            dw2Var.Y = z;
            ((osb) view).setChecked(z);
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((h9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void m() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((o33) obj2).invoke(obj);
                return;
            case 7:
                ((o43) obj2).invoke(obj);
                return;
            case 8:
                ((o43) obj2).invoke(obj);
                return;
            case 9:
                ((o43) obj2).invoke(obj);
                return;
            default:
                ((f53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        ((pg2) this.b).run();
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((x03) this.b).call();
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        kt3 kt3Var = (kt3) this.b;
        kt3Var.e = zadVar;
        uu5 I0 = ul.I0(zadVar, false);
        uu5 I02 = ul.I0(zadVar, true);
        if (!kt3Var.f.equals(I0) || !kt3Var.h.equals(I02)) {
            ul.m = I0.b;
            ul.n = I0.d;
            kt3Var.f = I0;
            kt3Var.h = I02;
            kt3Var.requestLayout();
        }
        int childCount = kt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                gpc.b(childAt, zadVar);
            }
        }
        kt3Var.invalidate();
        return zad.b;
    }

    public yv2(ik ikVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void o(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
