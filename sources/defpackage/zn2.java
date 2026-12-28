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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class zn2 implements m7, b8f, ey3, bh3, ps2, Continuation, ze9, OnSuccessListener, k8, bva, we6, nv2, oaf, po4, af9, re, ti7, d6, rr8, br3 {
    public final byte a;
    public final Object b;

    public zn2(al alVar, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = rz6Var;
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
        ((bv3) obj).a((gn7) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((p50) this.b).run();
        return true;
    }

    @Override
    public final void d(laf lafVar) {
        xp7 xp7Var = (xp7) ((bf3) this.b).b;
        xp7Var.e.execute(new yj7(xp7Var, lafVar, (byte) 14));
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        d3f G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                e33 e33Var = (e33) obj2;
                HashSet hashSet = e33Var.V1;
                if (!e33Var.W1 && (G = e33Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof qzc) {
                        j = ((qzc) obj).id;
                    } else if (obj instanceof tub) {
                        j = ((tub) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof hba) {
                        ((hba) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final boolean f(int i, final View view) {
        tub tubVar;
        String str;
        vo2 vo2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        g16 g16Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final ql3 ql3Var = (ql3) this.b;
        if (ql3Var.R == 0.0f && ql3Var.r0 == 0.0f) {
            final long j = ((yj3) view).I;
            zm3 zm3Var = ql3Var.S0;
            sy6.e0(zm3.p2(zm3Var)).Q0(true);
            g16 K = g16.K(zm3Var, view);
            K.G.set(0, nm.M(8.0f), 0, 0);
            K.Z(aje.a0(nm.M(12.0f), nm.M(12.0f), zm3Var.getThemedColor(aje.X5)));
            K.d0(0.0f, nm.M(8.0f));
            zm3Var.P0 = K;
            if (n6f.C(j)) {
                oy0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == b6f.h(zm3.q2(zm3Var)).e()) {
                    if (!zm3Var.U3) {
                        ql3 ql3Var2 = zm3Var.I0;
                        if (ql3Var2 != null) {
                            ql3Var2.n();
                        }
                    } else {
                        g16 g16Var2 = zm3Var.P0;
                        String M0 = ki6.M0(2131754377, null);
                        int i3 = aje.z8;
                        int i4 = aje.y8;
                        g16Var2.a(2131232398, null, M0, null, i3, i4, new pj3(ql3Var, (byte) 1));
                        zm3Var.P0.a(2131232399, null, ki6.M0(2131754076, null), null, i3, i4, new pj3(ql3Var, (byte) 2));
                        zm3Var.P0.a(2131232406, null, ki6.M0(2131745447, null), null, i3, i4, new pj3(ql3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final qzc b2 = zm3Var.getMessagesController().b2(Long.valueOf(j));
                    tub O0 = zm3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = xx7.p(j, 0L, false);
                    boolean l0 = NotificationsCustomSettingsActivity.l0(zm3.r2(zm3Var), j);
                    boolean T3 = gj7.w1(zm3.s2(zm3Var)).T3();
                    boolean p2 = b6f.h(zm3.t2(zm3Var)).p();
                    boolean K2 = gj7.w1(zm3.u2(zm3Var)).S1().K(j);
                    boolean G = gj7.w1(zm3.v2(zm3Var)).S1().G(j);
                    if (!T3 && j > 0 && !p2 && (drawable = ql3Var.getContext().getDrawable(2131232184)) != null) {
                        Drawable drawable2 = ql3Var.getContext().getDrawable(2131232396);
                        if (drawable2 != null) {
                            tubVar = O0;
                            cke.x(ql3Var, drawable2, aje.z8, zm3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            tubVar = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        vo2Var = new vo2(drawable2, drawable);
                    } else {
                        tubVar = O0;
                        str = p;
                        vo2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && zm3Var.C3().i(j)) {
                        zm3Var.P0.a(2131232398, null, ki6.M0(2131754377, null), null, aje.z8, aje.y8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b3 = r4;
                                long j2 = j;
                                ql3 ql3Var3 = ql3Var;
                                switch (b3) {
                                    case 0:
                                        ql3Var3.S0.presentFragment(yv1.ra(j2));
                                        return;
                                    case 1:
                                        zm3 zm3Var2 = ql3Var3.S0;
                                        nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        zm3 zm3Var3 = ql3Var3.S0;
                                        nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        zm3 zm3Var4 = ql3Var3.S0;
                                        i6 = ((e) zm3Var4).currentAccount;
                                        sy6.e0(i6).S1(j2);
                                        zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        ql3Var3.S0.I0.j(j2);
                                        return;
                                    case 5:
                                        ql3Var3.S0.presentFragment(yv1.ra(j2));
                                        return;
                                    default:
                                        ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (b2 != null && !b2.contact && sy6.e0(zm3.w2(zm3Var)).J(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g16 g16Var3 = zm3Var.P0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g16Var3.l(2131232128, ki6.M0(2131745157, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    g16Var3.l(2131232281, ki6.M0(2131747351, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (pe2.V(tubVar)) {
                        i2 = 2131747376;
                    } else {
                        i2 = 2131747364;
                    }
                    g16Var3.l(2131232103, ki6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z4);
                    if (l0 && i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final String str2 = str;
                    g16Var3.l(2131232271, ki6.M0(2131747428, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b3 = r6;
                            String str3 = "";
                            qzc qzcVar = b2;
                            String str4 = str2;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    i6 = ((e) zm3Var2).currentAccount;
                                    SharedPreferences.Editor edit = gj7.w1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    zm3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (qzcVar != null) {
                                        str3 = qzcVar.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, str3)), null, null).j();
                                    return;
                                default:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    i7 = ((e) zm3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = gj7.w1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    zm3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (qzcVar != null) {
                                        str3 = qzcVar.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    g16Var3.H();
                    if (!l0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    g16Var3.l(2131232427, ki6.M0(2131747425, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b3 = r6;
                            String str3 = "";
                            qzc qzcVar = b2;
                            String str4 = str2;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    i6 = ((e) zm3Var2).currentAccount;
                                    SharedPreferences.Editor edit = gj7.w1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    zm3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (qzcVar != null) {
                                        str3 = qzcVar.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, str3)), null, null).j();
                                    return;
                                default:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    i7 = ((e) zm3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = gj7.w1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    zm3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (qzcVar != null) {
                                        str3 = qzcVar.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    g16Var3.H();
                    if (!T3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    g16Var3.l(2131232408, ki6.M0(2131743008, null), new Runnable() {
                        @Override
                        public final void run() {
                            wie wieVar;
                            int i6;
                            wie wieVar2;
                            byte b3 = r3;
                            View view2 = view;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                    if (wrcVar != null) {
                                        i6 = ((e) zm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < wrcVar.active_until_date) {
                                            if (view2 instanceof yj3) {
                                                zm3Var2.I0.i((yj3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = ql3Var3.getContext();
                                    wieVar = ((e) zm3Var2).resourceProvider;
                                    gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                    gabVar.n1 = new pl3(ql3Var3, view2, (byte) 1);
                                    zm3Var2.showDialog(gabVar);
                                    return;
                                default:
                                    Context context2 = ql3Var3.getContext();
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    wieVar2 = ((e) zm3Var3).resourceProvider;
                                    gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                    gabVar2.n1 = new pl3(ql3Var3, view2, (byte) 0);
                                    zm3Var3.showDialog(gabVar2);
                                    return;
                            }
                        }
                    }, z7);
                    g16Var3.H();
                    if (!T3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M02 = ki6.M0(2131743008, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            wie wieVar;
                            int i6;
                            wie wieVar2;
                            byte b3 = r3;
                            View view2 = view;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                    if (wrcVar != null) {
                                        i6 = ((e) zm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < wrcVar.active_until_date) {
                                            if (view2 instanceof yj3) {
                                                zm3Var2.I0.i((yj3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = ql3Var3.getContext();
                                    wieVar = ((e) zm3Var2).resourceProvider;
                                    gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                    gabVar.n1 = new pl3(ql3Var3, view2, (byte) 1);
                                    zm3Var2.showDialog(gabVar);
                                    return;
                                default:
                                    Context context2 = ql3Var3.getContext();
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    wieVar2 = ((e) zm3Var3).resourceProvider;
                                    gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                    gabVar2.n1 = new pl3(ql3Var3, view2, (byte) 0);
                                    zm3Var3.showDialog(gabVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        g16Var = g16Var3;
                    } else {
                        g16Var3.a(2131232408, vo2Var, M02, null, aje.z8, aje.y8, runnable);
                        g16Var = g16Var3;
                    }
                    g16Var.H();
                    if (!z && !zm3Var.N3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    g16Var.l(2131232066, ki6.M0(2131754106, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z9);
                    g16Var.H();
                    g16Var.l(2131232424, ki6.M0(2131743363, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, (z || !zm3Var.N3()) ? false : false);
                    g16Var.H();
                    b = 3;
                    g16Var.l(2131232123, ki6.M0(2131744201, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            ql3 ql3Var3 = ql3Var;
                            switch (b3) {
                                case 0:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                case 1:
                                    zm3 zm3Var2 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var2, j, !zm3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zm3 zm3Var3 = ql3Var3.S0;
                                    nm.i3(new rk3(zm3Var3, j, !zm3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zm3 zm3Var4 = ql3Var3.S0;
                                    i6 = ((e) zm3Var4).currentAccount;
                                    sy6.e0(i6).S1(j2);
                                    zm3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    ql3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    ql3Var3.S0.presentFragment(yv1.ra(j2));
                                    return;
                                default:
                                    ql3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                g16 g16Var4 = zm3Var.P0;
                g16Var4.i = b;
                g16Var4.d0(nm.M(-8.0f), nm.M(-10.0f));
                g16Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void g(n59 n59Var) {
        v03 v03Var = (v03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        v03Var.b.set((v03) n59Var.get());
    }

    @Override
    public final void h(int i) {
        do2 do2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                do2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        do2Var.a(z);
    }

    @Override
    public final void i(float f) {
        abf abfVar = ((vaf) this.b).b;
        if (abfVar.f == f) {
            return;
        }
        abfVar.f = f;
        abfVar.c(false);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((bl) obj).s((n94) obj2);
                return;
            case 17:
                ((bl) obj).onSeekStarted((al) obj2);
                return;
            case 18:
                ((bl) obj).b((tb3) obj2);
                return;
            default:
                ((bl) obj).a((rz6) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bw2 bw2Var = (bw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((d3f) obj).d;
        if (i == 1) {
            qzc b2 = bw2Var.getMessagesController().b2(Long.valueOf(bw2Var.L));
            if (b2 != null && bw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw2Var.r, bw2Var.getParentActivity());
                String M0 = ki6.M0(2131751475, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131754056, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new e92(bw2Var, b2, (byte) 10));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !bw2Var.b0;
            bw2Var.b0 = z;
            ((xfe) view).setChecked(z);
        }
    }

    @Override
    public final void k() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((sm3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void m(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((m82) this.b).e;
        zt3 zt3Var = (zt3) dataAutoDownloadActivity.c.get(i);
        if (zt3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (zt3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (zt3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            au3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            au3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            au3.q(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = gj7.w1(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        au3.q(DataAutoDownloadActivity.u0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            kg9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((h33) obj2).invoke(obj);
                return;
            case 9:
                ((i43) obj2).invoke(obj);
                return;
            case 10:
                ((i43) obj2).invoke(obj);
                return;
            case 11:
                ((i43) obj2).invoke(obj);
                return;
            default:
                ((z43) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object r0(un2 un2Var) {
        String str;
        String str2;
        String str3;
        w37 w37Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        gn4 gn4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nja b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        dn4 dn4Var = (dn4) un2Var.b(dn4.class);
        mn4 mn4Var = (mn4) un2Var.b(mn4.class);
        v28 q = un2Var.q(v03.class);
        v28 q2 = un2Var.q(xk.class);
        v28 q3 = un2Var.q(yn4.class);
        ExecutorService executorService = (ExecutorService) un2Var.i(crashlyticsRegistrar.c);
        dn4Var.a();
        Context context = dn4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        w37 w37Var2 = new w37((ExecutorService) un2Var.i(crashlyticsRegistrar.a), (ExecutorService) un2Var.i(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((fb0) zw8.a.b(context)).a;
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
                replaceAll = ep2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ai4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        ai4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        ai4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        ai4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        ai4.c(file5);
        obj.h = file5;
        p83 p83Var = new p83(dn4Var);
        ms5 ms5Var = new ms5(context, packageName, mn4Var, p83Var);
        v03 v03Var = new v03(q);
        zk zkVar = new zk(q2);
        o03 o03Var = new o03(p83Var, obj);
        go4 go4Var = go4.a;
        oia oiaVar = oia.a;
        go4 go4Var2 = go4.a;
        eo4 a = go4.a(oiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + oiaVar + " already registered.");
        } else {
            a.b = o03Var;
            Log.d("FirebaseSessions", "Subscriber " + oiaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        pe1 pe1Var = new pe1(dn4Var, ms5Var, v03Var, p83Var, new yk(zkVar), new yk(zkVar), obj, o03Var, new ph8(q3, (byte) 8), w37Var2);
        w37 w37Var3 = (w37) pe1Var.n;
        dn4Var.a();
        String str9 = dn4Var.c.b;
        int e = ep2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = ep2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new w21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    w37Var3 = w37Var3;
                }
                w37Var = w37Var3;
                str4 = str9;
            } else {
                w37Var = w37Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            w37Var = w37Var3;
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
        String i8 = h50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            w21 w21Var = (w21) obj2;
            String str10 = w21Var.a;
            String str11 = w21Var.b;
            String str12 = w21Var.c;
            int i10 = size;
            StringBuilder n = emb.n("Build id for ", str10, " on ", str11, ": ");
            n.append(str12);
            String sb2 = n.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            ps a2 = ps.a(context, ms5Var, str13, str3, arrayList, new fj2(context, (byte) 28));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            kl2 kl2Var = new kl2((byte) 22);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = ms5Var.d();
            q7i q7iVar = new q7i((byte) 28);
            p77 p77Var = new p77(q7iVar, (byte) 25);
            yu9 yu9Var = new yu9((ai4) obj);
            Locale locale = Locale.US;
            yd3 yd3Var = new yd3(ss6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), kl2Var);
            String str17 = Build.MANUFACTURER;
            String str18 = ms5.h;
            String r = rh4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = ep2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = ep2.e(context, "com.crashlytics.android.build_id", "string");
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
                Object obj3 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj3);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = ep2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            wd1 wd1Var = new wd1(context, new hka(str13, r, replaceAll2, replaceAll3, ms5Var, str6, str16, str15, du2.h(i4)), q7iVar, p77Var, yu9Var, yd3Var, p83Var);
            AtomicReference atomicReference = (AtomicReference) wd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) wd1Var.g;
            if (((Context) wd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((hka) wd1Var.c).f) && (b = wd1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                nja b2 = wd1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                p83 p83Var2 = (p83) wd1Var.f;
                Task task2 = p83Var2.h.getTask();
                synchronized (p83Var2.c) {
                    task = p83Var2.d.getTask();
                }
                onSuccessTask = or6.b(task2, task).onSuccessTask((d23) w37Var2.b, new ck9(wd1Var, w37Var2, (byte) 5));
            }
            onSuccessTask.addOnFailureListener(executorService, new fn4((byte) 5));
            ai4 ai4Var = (ai4) pe1Var.h;
            Context context2 = (Context) pe1Var.a;
            boolean c = ep2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", ep2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                vce.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new k71().a;
            try {
                pe1Var.e = new fj2("crash_marker", ai4Var, (byte) 21);
                pe1Var.d = new fj2("initialization_marker", ai4Var, (byte) 21);
                w37 w37Var4 = w37Var;
                ai4 ai4Var2 = new ai4(str21, ai4Var, w37Var4);
                fj2 fj2Var = new fj2(ai4Var);
                jf4 jf4Var = new jf4(new oya[]{new kl2((byte) 26)});
                ((v28) ((ph8) pe1Var.m).b).a(new q78((byte) 26));
                pe1Var.f = new s03((Context) pe1Var.a, (ms5) pe1Var.g, (p83) pe1Var.b, (ai4) pe1Var.h, (fj2) pe1Var.e, a2, ai4Var2, fj2Var, lia.d((Context) pe1Var.a, (ms5) pe1Var.g, (ai4) pe1Var.h, a2, fj2Var, ai4Var2, jf4Var, wd1Var, (dy3) pe1Var.c, (o03) pe1Var.k, (w37) pe1Var.n), (v03) pe1Var.l, (yk) pe1Var.j, (o03) pe1Var.k, (w37) pe1Var.n);
                fj2 fj2Var2 = (fj2) pe1Var.d;
                boolean exists = new File((File) ((ai4) fj2Var2.c).c, (String) fj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((d23) w37Var4.b).a.submit(new sl(pe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                s03 s03Var = (s03) pe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((d23) s03Var.e.b).a(new yw2(s03Var, str21, (byte) 5));
                c23 c23Var = new c23(new yu9(s03Var, (byte) 25), wd1Var, defaultUncaughtExceptionHandler, s03Var.j);
                s03Var.n = c23Var;
                Thread.setDefaultUncaughtExceptionHandler(c23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((s03) pe1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    pe1Var.b(wd1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((d23) w37Var4.b).a(new t03(pe1Var, wd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                pe1Var.f = null;
            }
            gn4Var = new gn4(pe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            gn4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n2 = vs8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n2, null);
            }
        }
        return gn4Var;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((q03) this.b).call();
    }

    @Override
    public final void u(ze zeVar, int i) {
        ((ng2) this.b).run();
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public zn2(al alVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
