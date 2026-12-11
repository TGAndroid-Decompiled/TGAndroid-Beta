package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class x27 implements lg6, v22, ufb, dc9, tg8 {
    public static int e;
    public static volatile x27 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final w03 n = new w03((byte) 0);
    public static final va r = new va((byte) 29);
    public static final o23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final gg6 x = new gg6(0, -9223372036854775807L);
    public static final gg6 y = new gg6(2, -9223372036854775807L);
    public static final gg6 E = new gg6(3, -9223372036854775807L);

    public x27(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        k27 k27Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = mpb.b;
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() == 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else if (queryBroadcastReceivers.size() > 1) {
                        Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                    }
                    componentName = componentName2;
                    if (componentName == null) {
                        Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                    }
                }
                if (componentName != null && pendingIntent == null) {
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    if (Build.VERSION.SDK_INT >= 31) {
                        i = 33554432;
                    } else {
                        i = 0;
                    }
                    pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, i);
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    k27Var = new k27(context, str);
                    this.b = k27Var;
                } else if (i3 >= 28) {
                    k27Var = new k27(context, str);
                    this.b = k27Var;
                } else {
                    k27Var = new k27(context, str);
                    this.b = k27Var;
                }
                k27 k27Var2 = k27Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                n0(new j27((byte) 1), new Handler(mainLooper));
                k27Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new it4(context, k27Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            ih6.i("tag must not be null or empty");
            throw null;
        }
        ih6.i("context must not be null");
        throw null;
    }

    public static ed3 A(ey6 ey6Var) {
        String uri;
        boolean z;
        boolean z2;
        hl4 hl4Var = new hl4((byte) 5);
        byte[] bArr = null;
        hl4Var.d = null;
        Uri uri2 = ey6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = ey6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        g5f.f(z);
        obj.b = hl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        fu5 fu5Var = ey6Var.c;
        nu5 nu5Var = fu5Var.a;
        if (nu5Var == null) {
            nu5Var = fu5Var.c();
            fu5Var.a = nu5Var;
        }
        bic n2 = nu5Var.n();
        while (n2.hasNext()) {
            Map.Entry entry = (Map.Entry) n2.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) obj.d)) {
                ((HashMap) obj.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = x61.a;
        wff wffVar = new wff((byte) 17);
        UUID uuid = ey6Var.a;
        uuid.getClass();
        boolean z4 = ey6Var.d;
        boolean z5 = ey6Var.e;
        int[] e2 = aze.e(ey6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            g5f.f(z2);
        }
        ed3 ed3Var = new ed3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, wffVar);
        byte[] bArr2 = ey6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        g5f.p(ed3Var.x.isEmpty());
        ed3Var.L = bArr;
        return ed3Var;
    }

    public static Bundle B0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        E(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void E(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(x27.class.getClassLoader());
        }
    }

    public static x27 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new x27(context);
                }
            }
        }
        return f;
    }

    public static void d0(qg4 qg4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                qg4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void k0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void x() {
        if (!((Boolean) new n23(0, s, o23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void z() {
        if (!((Boolean) new n23(0, s, o23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final void A0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            tf8 tf8Var = (tf8) this.b;
            zf9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) tf8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = qpc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final void B(int i) {
        zf9 V;
        int Q = Q(i);
        ((xi2) this.c).z(Q);
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        View childAt = recyclerView.getChildAt(Q);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, Q);
    }

    public final void C(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ev5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    D((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void C0(boolean z, float f2) {
        c8[] c8VarArr = (c8[]) this.d;
        for (int i = 0; i < c8VarArr.length; i++) {
            if (z && ((i == 0 && Math.abs(f2 - 0.2f) < 0.01f) || ((i == 1 && Math.abs(f2 - 0.5f) < 0.1f) || ((i == 2 && Math.abs(f2 - 1.0f) < 0.1f) || ((i == 3 && Math.abs(f2 - 1.5f) < 0.1f) || (i == 4 && Math.abs(f2 - 2.0f) < 0.1f)))))) {
                c8VarArr[i].d(-9718023, -9718023);
            } else {
                c8VarArr[i].d(-328966, -328966);
            }
        }
        ((x7) this.c).e(true, f2);
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (qaf.b()) {
            try {
                qaf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                ev5 ev5Var = (ev5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ev5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = ev5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        akb akbVar;
        String str = (String) this.c;
        ts0 ts0Var = (ts0) this.d;
        long j3 = ts0Var.d;
        b32 b32Var = (b32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof vt6) {
                    kgb l = kgb.l((vt6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    bkb D = bkb.D(ts0Var.a.getParentActivity(), ts0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (li7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (akbVar = D.n) != null && akbVar.getParent() == null) {
                                am.v3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = am.q;
                            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
                            D.H = am.M(8.0f);
                            D.r.c();
                            ojb ojbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            ojbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            am.h2(D.b);
                            kgb kgbVar = D.L1;
                            if (kgbVar != null) {
                                D.d1.setText(kgbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new jib(D, (byte) 26));
                            D.b();
                        }
                    }
                    am.g3(new es0(b32Var, (byte) 0), 400L);
                }
            }
        }
    }

    @Override
    public final boolean E0() {
        return true;
    }

    public final void F(yu2 yu2Var) {
        pd6 pd6Var;
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (e37Var == null) {
            return;
        }
        F0();
        do {
            xu2 xu2Var = (xu2) yu2Var.c.poll();
            if (xu2Var == null) {
                yu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(yu2Var.a);
            atomicReference.set(xu2Var.run());
            pd6Var = (pd6) atomicReference.get();
        } while (pd6Var.isDone());
        pd6Var.b(new wo1(this, e37Var, yu2Var, (byte) 25), vq3.a);
    }

    public final void F0() {
        boolean z;
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (e37Var != null) {
            if (Looper.myLooper() == e37Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
    }

    public final void G(final d27 d27Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            final qn8 qn8Var = yu2Var.g;
            yu2Var.g = qn8.b;
            yu2Var.c.add(new xu2(d27Var, qn8Var) {
                public final d27 b;

                @Override
                public final pd6 run() {
                    e37 e37Var = (e37) ((WeakReference) x27.this.d).get();
                    if (e37Var != null) {
                        e37Var.n(this.b);
                    }
                    return pt5.b;
                }
            });
            if (yu2Var.f) {
                return;
            }
            yu2Var.f = true;
            F(yu2Var);
        }
    }

    public final yt3 H(my6 my6Var) {
        ed3 ed3Var;
        my6Var.b.getClass();
        ey6 ey6Var = my6Var.b.c;
        if (ey6Var == null) {
            return yt3.u;
        }
        synchronized (this.b) {
            if (!ey6Var.equals((ey6) this.c)) {
                this.c = ey6Var;
                this.d = A(ey6Var);
            }
            ed3Var = (ed3) this.d;
            ed3Var.getClass();
        }
        return ed3Var;
    }

    public final java.lang.Object I(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.I(android.graphics.Bitmap):java.lang.Object");
    }

    public bl0 J() {
        int[] iArr;
        go6 go6Var = (go6) this.b;
        int i = go6Var.a;
        int i2 = go6Var.b;
        bl0 bl0Var = new bl0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i3 >= 32) {
                break;
            }
            iArr[i3] = 0;
            i3++;
        }
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] b = go6Var.b((i2 * i4) / 5, (byte[]) this.c);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (b[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 > length / 16) {
            int i19 = i10 - 1;
            int i20 = -1;
            int i21 = i19;
            while (i19 > i13) {
                int i22 = i19 - i13;
                int i23 = (i9 - iArr[i19]) * (i10 - i19) * i22 * i22;
                if (i23 > i20) {
                    i21 = i19;
                    i20 = i23;
                }
                i19--;
            }
            int i24 = i21 << 3;
            byte[] a = go6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        bl0Var.c(i27, i25);
                    }
                }
            }
            return bl0Var;
        }
        throw bu7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((tf8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((tf8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final bu5 M() {
        F0();
        return bu5.q(((ot) this.b).values());
    }

    public final d27 N(Object obj) {
        F0();
        return (d27) ((ot) this.b).get(obj);
    }

    public final long O() {
        kd3 kd3Var = (kd3) this.d;
        if (kd3Var != null) {
            return kd3Var.d;
        }
        return -1L;
    }

    public final int Q(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((tf8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int u = i - (i2 - xi2Var.u(i2));
                if (u == 0) {
                    while (xi2Var.x(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += u;
            }
            return -1;
        }
        return -1;
    }

    public final e01 R(d27 d27Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            return yu2Var.b;
        }
        return null;
    }

    public final View S(int i) {
        return ((RecyclerView) ((tf8) this.b).b).getChildAt(i);
    }

    public final int T() {
        return ((RecyclerView) ((tf8) this.b).b).getChildCount();
    }

    public final boolean U() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void V(View view) {
        ((ArrayList) this.d).add(view);
        tf8 tf8Var = (tf8) this.b;
        zf9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) tf8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = qpc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = qpc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void W(defpackage.g93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.c49 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.W(g93, android.net.Uri, java.util.Map, long, long, c49):void");
    }

    public final boolean X(d27 d27Var) {
        F0();
        if (((ot) this.c).get(d27Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (((hg6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z(d27 d27Var, int i) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (yu2Var != null && yu2Var.e.a(i) && e37Var != null) {
            e37Var.t();
            if (e37Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() == null) {
            ((qd1) this.d).b.i();
        } else {
            vd1Var.setSegments(arrayList);
        }
    }

    @Override
    public final void b(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    public final boolean b0(d27 d27Var, int i) {
        boolean z;
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            aha ahaVar = yu2Var.d;
            ahaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            g5f.e("Use contains(Command) for custom command", z);
            for (zga zgaVar : ahaVar.a) {
                if (zgaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c() {
        qd1 qd1Var = (qd1) this.d;
        pd1 pd1Var = qd1Var.a;
        rd1 rd1Var = qd1Var.c;
        if (rd1Var != null) {
            rd1Var.e();
            qd1Var.c = null;
        }
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() != null) {
            pd1Var.S(vd1Var);
        }
        new m41(pd1Var.l(), pd1Var.o()).Q(2131624012, 36, jh6.M0(2131744282, null)).k(true);
    }

    public final boolean c0(d27 d27Var, zga zgaVar) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            nu5 nu5Var = yu2Var.d.a;
            zgaVar.getClass();
            if (nu5Var.contains(zgaVar) || bp2.i(zgaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d(Object obj, d27 d27Var, aha ahaVar, qn8 qn8Var) {
        ot otVar = (ot) this.c;
        F0();
        d27 N = N(obj);
        if (N == null) {
            ((ot) this.b).put(obj, d27Var);
            j0c j0cVar = j0c.a;
            lac lacVar = lac.b;
            e37 e37Var = (e37) ((WeakReference) this.d).get();
            if (e37Var != null) {
                e37Var.t();
                fo8 fo8Var = e37Var.t;
                j0cVar = fo8Var.T0();
                if (fo8Var.m0(30)) {
                    lacVar = fo8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new aua(0);
            otVar.put(d27Var, new yu2(obj, obj2, ahaVar, qn8Var, j0cVar, lacVar));
            return;
        }
        yu2 yu2Var = (yu2) otVar.get(N);
        yu2Var.getClass();
        yu2Var.d = ahaVar;
        yu2Var.e = qn8Var;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(jg6 jg6Var) {
        lh9 lh9Var = (lh9) this.b;
        hg6 hg6Var = (hg6) this.c;
        if (hg6Var != null) {
            hg6Var.a(true);
        }
        if (jg6Var != null) {
            lh9Var.execute(new ow3(jg6Var, (byte) 24));
        }
        pb5 pb5Var = lh9Var.b;
        lh9Var.a.shutdown();
    }

    @Override
    public final void f() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            hg6 hg6Var = (hg6) this.c;
            if (hg6Var != null) {
                int i = hg6Var.a;
                IOException iOException2 = hg6Var.e;
                if (iOException2 != null && hg6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void f0(gk gkVar) {
        zn8 zn8Var = (zn8) ((HashMap) this.b).remove(gkVar);
        zn8Var.getClass();
        le3 le3Var = (le3) ((me3) this.d).o.get(zn8Var);
        if (le3Var != null) {
            synchronized (le3Var) {
                le3Var.d--;
            }
        }
    }

    public final void g0() {
        RecyclerView recyclerView;
        int i;
        ((xi2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((tf8) this.b).b;
            if (size < 0) {
                break;
            }
            zf9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = qpc.a;
                    view.setImportantForAccessibility(i2);
                }
                V.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public final void h(d27 d27Var, int i, xu2 xu2Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            qn8 qn8Var = yu2Var.g;
            qn8Var.getClass();
            pn8 pn8Var = new pn8(qn8Var);
            pn8Var.a.b(i);
            yu2Var.g = pn8Var.b();
            yu2Var.c.add(xu2Var);
        }
    }

    public final void i(oj2 oj2Var) {
        if (((lj2) this.b) == null) {
            this.b = new lj2();
        }
        for (int i = 0; i < oj2Var.a.size(); i++) {
            lj2 lj2Var = (lj2) this.b;
            nj2 e2 = oj2Var.e(i);
            lj2Var.h.put(e2.d, e2);
            lj2Var.g();
        }
    }

    public final void i0(d27 d27Var) {
        ArrayList arrayList;
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).remove(d27Var);
        if (yu2Var != null) {
            ((ot) this.b).remove(yu2Var.a);
            e01 e01Var = yu2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((ot) e01Var.d).values());
                ((ot) e01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bga) obj).o();
            }
            e37 e37Var = (e37) ((WeakReference) this.d).get();
            if (e37Var != null && !e37Var.i()) {
                nkc.X(e37Var.l, new vu2(e37Var, d27Var, (byte) 0));
            }
        }
    }

    public final void j(int i, View view, boolean z) {
        int Q;
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        if (i < 0) {
            Q = recyclerView.getChildCount();
        } else {
            Q = Q(i);
        }
        ((xi2) this.c).y(Q, z);
        if (z) {
            V(view);
        }
        recyclerView.addView(view, Q);
        zf9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        df9 df9Var = recyclerView.x;
        if (df9Var != null && V != null) {
            df9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((mf9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void j0(oj2 oj2Var) {
        if (((lj2) this.b) != null) {
            for (int i = 0; i < oj2Var.a.size(); i++) {
                lj2 lj2Var = (lj2) this.b;
                lj2Var.h.remove(oj2Var.e(i).d);
                lj2Var.g();
            }
        }
    }

    @Override
    public final void l(android.view.View r13, defpackage.sc9 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.l(android.view.View, sc9, boolean, boolean):void");
    }

    public final void l0(boolean z) {
        ((k27) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw xz6.l(it);
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    public final void m0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            t8d.i("Null backendName");
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    public final void n0(j27 j27Var, Handler handler) {
        k27 k27Var = (k27) this.b;
        if (j27Var == null) {
            k27Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        k27Var.d(j27Var, handler);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p() {
        ((h52) this.c).f0.A();
    }

    public final void p0(ij2 ij2Var) {
        oj2 oj2Var;
        oj2 oj2Var2 = (oj2) this.c;
        if (oj2Var2 != null && ((ij2) this.d) == null && ij2Var != null) {
            i(oj2Var2);
        }
        if (((ij2) this.d) != null && (oj2Var = (oj2) this.c) != null && ij2Var == null) {
            j0(oj2Var);
        }
        ij2 ij2Var2 = (ij2) this.d;
        if (ij2Var2 != null) {
            ph9 ph9Var = ij2Var2.a;
            f5f.e("Must be called from the main thread.");
            ph9Var.i.remove(ij2Var2);
        }
        if (ij2Var != null) {
            ij2Var.a.p(ij2Var);
            oj2 oj2Var3 = (oj2) this.c;
            if (oj2Var3 != null) {
                ij2Var.d = oj2Var3;
                ij2Var.g = 0;
                ij2Var.h = 0;
                ij2Var.p();
            }
        }
        this.d = ij2Var;
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            h52 h52Var = (h52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            b32 b32Var = h52Var.d;
            if (!hashMap.isEmpty() && h52Var.f0 != null && !h52Var.W) {
                h52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof vt6) {
                        vt6 vt6Var = (vt6) obj;
                        String str2 = vt6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = vt6Var.I;
                        }
                        obj2.e = vt6Var.c;
                        obj2.f = vt6Var.g;
                        obj2.k = vt6Var.s;
                        obj2.o = vt6Var.b;
                        CharSequence charSequence = vt6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = vt6Var.n;
                        obj2.j = vt6Var.r;
                        obj2.h = vt6Var.x;
                    }
                }
                ck.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void q0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        k27 k27Var = (k27) this.b;
        k27Var.h = mediaMetadataCompat;
        MediaSession mediaSession = k27Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void r0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.r0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void s(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int Q;
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        if (i < 0) {
            Q = recyclerView.getChildCount();
        } else {
            Q = Q(i);
        }
        ((xi2) this.c).y(Q, z);
        if (z) {
            V(view);
        }
        zf9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, Q, layoutParams);
    }

    public final void s0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem != null) {
                    long j = mediaSessionCompat$QueueItem.b;
                    if (hashSet.contains(Long.valueOf(j))) {
                        Log.e("MediaSessionCompat", xz6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    ih6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        k27 k27Var = (k27) this.b;
        MediaSession mediaSession = k27Var.a;
        k27Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = t27.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void t0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.t0(int):void");
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((xi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final bc0 u() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((ju8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new bc0((String) this.b, (byte[]) this.c, (ju8) this.d);
        }
        xpb.d("Missing required properties:".concat(str));
        return null;
    }

    public final void u0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.u0(int):void");
    }

    public final void v() {
        hg6 hg6Var = (hg6) this.c;
        hg6Var.getClass();
        hg6Var.a(false);
    }

    public final void v0(ig6 ig6Var, fg6 fg6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        hg6 hg6Var = new hg6(this, myLooper, ig6Var, fg6Var, i, SystemClock.elapsedRealtime());
        if (((hg6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        this.c = hg6Var;
        hg6Var.b();
    }

    @Override
    public final boolean w() {
        return false;
    }

    public final FileOutputStream w0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            k0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (file.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Failed to create new file " + file, e2);
                }
            }
            ug.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final synchronized void x0() {
        ((me3) this.d).c.E();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void k(Editable editable) {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    public x27(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public x27(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public x27(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public x27(CastDevice castDevice, ivf ivfVar) {
        this.a = (byte) 15;
        f5f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ivfVar;
    }

    public x27(odc odcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = odcVar;
    }

    public x27(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new m23(executorService);
        this.c = new m23(executorService);
        Tasks.forResult(null);
        this.d = new m23(executorService2);
    }

    public x27(go6 go6Var) {
        this.a = (byte) 4;
        this.b = go6Var;
        this.c = w;
        this.d = new int[32];
    }

    public x27() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public x27(tf8 tf8Var) {
        this.a = (byte) 21;
        this.b = tf8Var;
        this.c = new xi2((byte) 0);
        this.d = new ArrayList();
    }

    public x27(qg4 qg4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = qg4Var;
    }

    public x27(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public x27(e37 e37Var) {
        this.a = (byte) 25;
        this.b = new aua(0);
        this.c = new aua(0);
        this.d = new WeakReference(e37Var);
    }

    public x27(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public x27(byte[] bArr, pd6 pd6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = pd6Var;
    }

    public x27(uy6 uy6Var, pd6 pd6Var) {
        this.a = (byte) 12;
        this.b = uy6Var.k;
        this.c = uy6Var.n;
        this.d = pd6Var;
    }

    public x27(w30[] w30VarArr) {
        this.a = (byte) 27;
        ?? mg0Var = new mg0();
        mg0Var.m = 0;
        mg0Var.o = 0;
        mg0Var.p = 0;
        byte[] bArr = nkc.b;
        mg0Var.n = bArr;
        mg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        s30 s30Var = s30.e;
        obj.d = s30Var;
        obj.e = s30Var;
        obj.f = s30Var;
        obj.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        w30[] w30VarArr2 = new w30[w30VarArr.length + 2];
        this.b = w30VarArr2;
        System.arraycopy(w30VarArr, 0, w30VarArr2, 0, w30VarArr.length);
        this.c = mg0Var;
        this.d = obj;
        w30VarArr2[w30VarArr.length] = mg0Var;
        w30VarArr2[w30VarArr.length + 1] = obj;
    }

    public x27(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x27.<init>(java.lang.String):void");
    }

    public x27(a55 a55Var) {
        this.a = (byte) 6;
        this.b = a55Var;
        this.c = Choreographer.getInstance();
        this.d = new no(this, (byte) 0);
    }

    public x27(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public x27(byte b) {
        this.a = b;
    }

    public x27(me3 me3Var, zn8 zn8Var) {
        this.a = (byte) 29;
        this.d = me3Var;
        this.b = new HashMap();
        this.c = zn8Var;
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
