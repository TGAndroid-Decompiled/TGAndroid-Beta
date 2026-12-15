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
public class y37 implements mh6, v22, shb, ld9, ai8 {
    public static int e;
    public static volatile y37 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final j13 n = new j13((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final a33 s = new Object();
    public static final byte[] w = new byte[0];
    public static final hh6 x = new hh6(0, -9223372036854775807L);
    public static final hh6 y = new hh6(2, -9223372036854775807L);
    public static final hh6 E = new hh6(3, -9223372036854775807L);

    public y37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        l37 l37Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = krb.b;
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
                    l37Var = new l37(context, str);
                    this.b = l37Var;
                } else if (i3 >= 28) {
                    l37Var = new l37(context, str);
                    this.b = l37Var;
                } else {
                    l37Var = new l37(context, str);
                    this.b = l37Var;
                }
                l37 l37Var2 = l37Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                l0(new k37((byte) 1), new Handler(mainLooper));
                l37Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new yt4(context, l37Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            ji6.j("tag must not be null or empty");
            throw null;
        }
        ji6.j("context must not be null");
        throw null;
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(y37.class.getClassLoader());
        }
    }

    public static y37 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new y37(context);
                }
            }
        }
        return f;
    }

    public static void c0(hh4 hh4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                hh4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void i0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void v() {
        if (!((Boolean) new z23(0, s, a33.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void w() {
        if (!((Boolean) new z23(0, s, a33.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static Bundle w0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        D(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static sd3 x(fz6 fz6Var) {
        String uri;
        boolean z;
        boolean z2;
        wl4 wl4Var = new wl4((byte) 5);
        byte[] bArr = null;
        wl4Var.d = null;
        Uri uri2 = fz6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = fz6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        o7f.f(z);
        obj.b = wl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        fv5 fv5Var = fz6Var.c;
        nv5 nv5Var = fv5Var.a;
        if (nv5Var == null) {
            nv5Var = fv5Var.c();
            fv5Var.a = nv5Var;
        }
        fkc n2 = nv5Var.n();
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
        int i = a71.a;
        cif cifVar = new cif((byte) 17);
        UUID uuid = fz6Var.a;
        uuid.getClass();
        boolean z4 = fz6Var.d;
        boolean z5 = fz6Var.e;
        int[] e2 = j1f.e(fz6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            o7f.f(z2);
        }
        sd3 sd3Var = new sd3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, cifVar);
        byte[] bArr2 = fz6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        o7f.p(sd3Var.x.isEmpty());
        sd3Var.L = bArr;
        return sd3Var;
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    public final void B(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ew5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final Object C(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (adf.b()) {
            try {
                adf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                ew5 ew5Var = (ew5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ew5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            C(cls2, hashSet);
                        }
                    }
                }
                obj = ew5Var.b((Context) this.d);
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
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        ylb ylbVar;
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
                if (next instanceof wu6) {
                    iib l = iib.l((wu6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    zlb D = zlb.D(ts0Var.a.getParentActivity(), ts0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (oj7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (ylbVar = D.n) != null && ylbVar.getParent() == null) {
                                bm.v3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = bm.q;
                            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                            D.r.c();
                            mlb mlbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            mlbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            bm.h2(D.b);
                            iib iibVar = D.L1;
                            if (iibVar != null) {
                                D.d1.setText(iibVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new ikb(D, (byte) 26));
                            D.b();
                        }
                    }
                    bm.g3(new es0(b32Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final void E(kv2 kv2Var) {
        qe6 qe6Var;
        g47 g47Var = (g47) ((WeakReference) this.d).get();
        if (g47Var == null) {
            return;
        }
        y0();
        do {
            jv2 jv2Var = (jv2) kv2Var.c.poll();
            if (jv2Var == null) {
                kv2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(kv2Var.a);
            atomicReference.set(jv2Var.run());
            qe6Var = (qe6) atomicReference.get();
        } while (qe6Var.isDone());
        qe6Var.b(new ip1(this, g47Var, kv2Var, (byte) 24), mr3.a);
    }

    public final void F(final d37 d37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        if (kv2Var != null) {
            final wo8 wo8Var = kv2Var.g;
            kv2Var.g = wo8.b;
            kv2Var.c.add(new jv2(d37Var, wo8Var) {
                public final d37 b;

                @Override
                public final qe6 run() {
                    g47 g47Var = (g47) ((WeakReference) y37.this.d).get();
                    if (g47Var != null) {
                        g47Var.n(this.b);
                    }
                    return pu5.b;
                }
            });
            if (kv2Var.f) {
                return;
            }
            kv2Var.f = true;
            E(kv2Var);
        }
    }

    public final pu3 G(nz6 nz6Var) {
        sd3 sd3Var;
        nz6Var.b.getClass();
        fz6 fz6Var = nz6Var.b.c;
        if (fz6Var == null) {
            return pu3.u;
        }
        synchronized (this.b) {
            if (!fz6Var.equals((fz6) this.c)) {
                this.c = fz6Var;
                this.d = x(fz6Var);
            }
            sd3Var = (sd3) this.d;
            sd3Var.getClass();
        }
        return sd3Var;
    }

    public final java.lang.Object H(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.H(android.graphics.Bitmap):java.lang.Object");
    }

    public bl0 I() {
        int[] iArr;
        hp6 hp6Var = (hp6) this.b;
        int i = hp6Var.a;
        int i2 = hp6Var.b;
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
            byte[] b = hp6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = hp6Var.a();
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
        throw dv7.a();
    }

    public final View J(int i) {
        return ((RecyclerView) ((nx8) this.b).b).getChildAt(P(i));
    }

    public final int K() {
        return ((RecyclerView) ((nx8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final bv5 L() {
        y0();
        return bv5.q(((pt) this.b).values());
    }

    public final d37 M(Object obj) {
        y0();
        return (d37) ((pt) this.b).get(obj);
    }

    public final long N() {
        yd3 yd3Var = (yd3) this.d;
        if (yd3Var != null) {
            return yd3Var.d;
        }
        return -1L;
    }

    public final int P(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((nx8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int r2 = i - (i2 - jj2Var.r(i2));
                if (r2 == 0) {
                    while (jj2Var.v(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += r2;
            }
            return -1;
        }
        return -1;
    }

    public final e01 Q(d37 d37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        if (kv2Var != null) {
            return kv2Var.b;
        }
        return null;
    }

    public final View R(int i) {
        return ((RecyclerView) ((nx8) this.b).b).getChildAt(i);
    }

    public final int S() {
        return ((RecyclerView) ((nx8) this.b).b).getChildCount();
    }

    public final boolean T() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void U(View view) {
        ((ArrayList) this.d).add(view);
        nx8 nx8Var = (nx8) this.b;
        hh9 W = RecyclerView.W(view);
        if (W != null) {
            View view2 = W.a;
            RecyclerView recyclerView = (RecyclerView) nx8Var.b;
            int i = W.s;
            if (i != -1) {
                W.r = i;
            } else {
                WeakHashMap weakHashMap = vrc.a;
                W.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.f0()) {
                W.s = 4;
                recyclerView.L0.add(W);
                return;
            }
            WeakHashMap weakHashMap2 = vrc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    @Override
    public final boolean U1() {
        return true;
    }

    @Override
    public final boolean V() {
        return false;
    }

    public final void W(defpackage.u93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.k59 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.W(u93, android.net.Uri, java.util.Map, long, long, k59):void");
    }

    public final boolean X(d37 d37Var) {
        y0();
        if (((pt) this.c).get(d37Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (((ih6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z(d37 d37Var, int i) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        g47 g47Var = (g47) ((WeakReference) this.d).get();
        if (kv2Var != null && kv2Var.e.a(i) && g47Var != null) {
            g47Var.t();
            if (g47Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() == null) {
            ((td1) this.d).b.r();
        } else {
            yd1Var.setSegments(arrayList);
        }
    }

    public final boolean a0(d37 d37Var, int i) {
        boolean z;
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        if (kv2Var != null) {
            qia qiaVar = kv2Var.d;
            qiaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            o7f.e("Use contains(Command) for custom command", z);
            for (pia piaVar : qiaVar.a) {
                if (piaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            ih6 ih6Var = (ih6) this.c;
            if (ih6Var != null) {
                int i = ih6Var.a;
                IOException iOException2 = ih6Var.e;
                if (iOException2 != null && ih6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final boolean b0(d37 d37Var, pia piaVar) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        if (kv2Var != null) {
            nv5 nv5Var = kv2Var.d.a;
            piaVar.getClass();
            if (nv5Var.contains(piaVar) || np2.i(piaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((ud1) this.b).i(j, j2, z);
    }

    public final void d(Object obj, d37 d37Var, qia qiaVar, wo8 wo8Var) {
        pt ptVar = (pt) this.c;
        y0();
        d37 M = M(obj);
        if (M == null) {
            ((pt) this.b).put(obj, d37Var);
            l2c l2cVar = l2c.a;
            pcc pccVar = pcc.b;
            g47 g47Var = (g47) ((WeakReference) this.d).get();
            if (g47Var != null) {
                g47Var.t();
                lp8 lp8Var = g47Var.t;
                l2cVar = lp8Var.T0();
                if (lp8Var.m0(30)) {
                    pccVar = lp8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new ova(0);
            ptVar.put(d37Var, new kv2(obj, obj2, qiaVar, wo8Var, l2cVar, pccVar));
            return;
        }
        kv2 kv2Var = (kv2) ptVar.get(M);
        kv2Var.getClass();
        kv2Var.d = qiaVar;
        kv2Var.e = wo8Var;
    }

    public final void d0(kh6 kh6Var) {
        ti9 ti9Var = (ti9) this.b;
        ih6 ih6Var = (ih6) this.c;
        if (ih6Var != null) {
            ih6Var.a(true);
        }
        if (kh6Var != null) {
            ti9Var.execute(new ex3(kh6Var, (byte) 24));
        }
        j95 j95Var = ti9Var.b;
        ti9Var.a.shutdown();
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(hk hkVar) {
        fp8 fp8Var = (fp8) ((HashMap) this.b).remove(hkVar);
        fp8Var.getClass();
        ze3 ze3Var = (ze3) ((af3) this.d).o.get(fp8Var);
        if (ze3Var != null) {
            synchronized (ze3Var) {
                ze3Var.d--;
            }
        }
    }

    @Override
    public final void f() {
        td1 td1Var = (td1) this.d;
        sd1 sd1Var = td1Var.a;
        ud1 ud1Var = td1Var.c;
        if (ud1Var != null) {
            ud1Var.e();
            td1Var.c = null;
        }
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() != null) {
            sd1Var.g0(yd1Var);
        }
        new m41(sd1Var.o(), sd1Var.q()).Q(2131624012, 36, ki6.M0(2131744266, null)).k(true);
    }

    public final void f0() {
        RecyclerView recyclerView;
        int i;
        ((jj2) this.c).z();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((nx8) this.b).b;
            if (size < 0) {
                break;
            }
            hh9 W = RecyclerView.W((View) arrayList.get(size));
            if (W != null) {
                int i2 = W.r;
                if (recyclerView.f0()) {
                    W.s = i2;
                    recyclerView.L0.add(W);
                } else {
                    View view = W.a;
                    WeakHashMap weakHashMap = vrc.a;
                    view.setImportantForAccessibility(i2);
                }
                W.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.t(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public final void g(d37 d37Var, int i, jv2 jv2Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(d37Var);
        if (kv2Var != null) {
            wo8 wo8Var = kv2Var.g;
            wo8Var.getClass();
            vo8 vo8Var = new vo8(wo8Var);
            vo8Var.a.b(i);
            kv2Var.g = vo8Var.b();
            kv2Var.c.add(jv2Var);
        }
    }

    public final void g0(d37 d37Var) {
        ArrayList arrayList;
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).remove(d37Var);
        if (kv2Var != null) {
            ((pt) this.b).remove(kv2Var.a);
            e01 e01Var = kv2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((pt) e01Var.d).values());
                ((pt) e01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((mha) obj).o();
            }
            g47 g47Var = (g47) ((WeakReference) this.d).get();
            if (g47Var != null && !g47Var.i()) {
                smc.X(g47Var.l, new hv2(g47Var, d37Var, (byte) 0));
            }
        }
    }

    public final void h0(ak2 ak2Var) {
        if (((xj2) this.b) != null) {
            for (int i = 0; i < ak2Var.a.size(); i++) {
                xj2 xj2Var = (xj2) this.b;
                xj2Var.h.remove(ak2Var.e(i).d);
                xj2Var.g();
            }
        }
    }

    @Override
    public final void j() {
        ((h52) this.c).f0.A();
    }

    public final void j0(boolean z) {
        ((l37) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw g37.l(it);
    }

    public final void k(ak2 ak2Var) {
        if (((xj2) this.b) == null) {
            this.b = new xj2();
        }
        for (int i = 0; i < ak2Var.a.size(); i++) {
            xj2 xj2Var = (xj2) this.b;
            zj2 e2 = ak2Var.e(i);
            xj2Var.h.put(e2.d, e2);
            xj2Var.g();
        }
    }

    public final void k0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            bbd.f("Null backendName");
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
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
                    if (obj instanceof wu6) {
                        wu6 wu6Var = (wu6) obj;
                        String str2 = wu6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = wu6Var.I;
                        }
                        obj2.e = wu6Var.c;
                        obj2.f = wu6Var.g;
                        obj2.k = wu6Var.s;
                        obj2.o = wu6Var.b;
                        CharSequence charSequence = wu6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = wu6Var.n;
                        obj2.j = wu6Var.r;
                        obj2.h = wu6Var.x;
                    }
                }
                dk.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void l0(k37 k37Var, Handler handler) {
        l37 l37Var = (l37) this.b;
        if (k37Var == null) {
            l37Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        l37Var.d(k37Var, handler);
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        be9 be9Var;
        float f2;
        float f3;
        boolean z3;
        gw1 gw1Var = (gw1) this.d;
        rg0 K6 = gw1Var.K6(((db7) this.b).f1(), true);
        yd9 yd9Var = null;
        if (K6 instanceof yd2) {
            be9Var = ((yd2) K6).O;
        } else if (K6 instanceof lm1) {
            be9Var = ((lm1) K6).a0;
        } else {
            be9Var = null;
        }
        if (be9Var != null) {
            yd9Var = be9Var.k(ae9Var);
        }
        if (yd9Var != null) {
            f3 = (yd9Var.A / 2.0f) + be9Var.c + yd9Var.x;
            f2 = (yd9Var.z / 2.0f) + be9Var.b + yd9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (ae9Var != null && ae9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        gw1Var.tb(K6, (db7) this.b, (md9) this.c, view, f2, f3, ae9Var, false, z3, z2, false);
    }

    public final void m0(uj2 uj2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = (ak2) this.c;
        if (ak2Var2 != null && ((uj2) this.d) == null && uj2Var != null) {
            k(ak2Var2);
        }
        if (((uj2) this.d) != null && (ak2Var = (ak2) this.c) != null && uj2Var == null) {
            h0(ak2Var);
        }
        uj2 uj2Var2 = (uj2) this.d;
        if (uj2Var2 != null) {
            xi9 xi9Var = uj2Var2.a;
            n7f.e("Must be called from the main thread.");
            xi9Var.i.remove(uj2Var2);
        }
        if (uj2Var != null) {
            uj2Var.a.p(uj2Var);
            ak2 ak2Var3 = (ak2) this.c;
            if (ak2Var3 != null) {
                uj2Var.d = ak2Var3;
                uj2Var.g = 0;
                uj2Var.h = 0;
                uj2Var.p();
            }
        }
        this.d = uj2Var;
    }

    @Override
    public final boolean n() {
        return true;
    }

    public final void n0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        l37 l37Var = (l37) this.b;
        l37Var.h = mediaMetadataCompat;
        MediaSession mediaSession = l37Var.a;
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

    @Override
    public final boolean o() {
        return false;
    }

    public final void o0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.o0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void p(int i, View view, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((nx8) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((jj2) this.c).w(P, z);
        if (z) {
            U(view);
        }
        recyclerView.addView(view, P);
        hh9 W = RecyclerView.W(view);
        recyclerView.j0(view);
        lg9 lg9Var = recyclerView.x;
        if (lg9Var != null && W != null) {
            lg9Var.y(W);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ug9) recyclerView.Q.get(size)).c(view);
            }
        }
    }

    public final void p0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", g37.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    ji6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        l37 l37Var = (l37) this.b;
        MediaSession mediaSession = l37Var.a;
        l37Var.g = arrayList;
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
                queueItem = u37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void q(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((nx8) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((jj2) this.c).w(P, z);
        if (z) {
            U(view);
        }
        hh9 W = RecyclerView.W(view);
        if (W != null) {
            if (!W.l() && !W.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + W + recyclerView.E());
            }
            W.l &= -257;
        }
        RecyclerView.c(recyclerView, view, P, layoutParams);
    }

    public final void q0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.q0(int):void");
    }

    public final cc0 r() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((pv8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new cc0((String) this.b, (byte[]) this.c, (pv8) this.d);
        }
        vrb.b("Missing required properties:".concat(str));
        return null;
    }

    public final void r0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.r0(int):void");
    }

    public final void s() {
        ih6 ih6Var = (ih6) this.c;
        ih6Var.getClass();
        ih6Var.a(false);
    }

    public final void s0(jh6 jh6Var, gh6 gh6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ih6 ih6Var = new ih6(this, myLooper, jh6Var, gh6Var, i, SystemClock.elapsedRealtime());
        if (((ih6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        this.c = ih6Var;
        ih6Var.b();
    }

    public final FileOutputStream t0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            i0(file2, (File) this.b);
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
            vg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((jj2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final synchronized void u0() {
        ((af3) this.d).c.E();
    }

    public final void v0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            nx8 nx8Var = (nx8) this.b;
            hh9 W = RecyclerView.W(view);
            if (W != null) {
                RecyclerView recyclerView = (RecyclerView) nx8Var.b;
                int i = W.r;
                if (recyclerView.f0()) {
                    W.s = i;
                    recyclerView.L0.add(W);
                } else {
                    View view2 = W.a;
                    WeakHashMap weakHashMap = vrc.a;
                    view2.setImportantForAccessibility(i);
                }
                W.r = 0;
            }
        }
    }

    public final void x0(boolean z, float f2) {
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

    @Override
    public final boolean y() {
        return false;
    }

    public final void y0() {
        boolean z;
        g47 g47Var = (g47) ((WeakReference) this.d).get();
        if (g47Var != null) {
            if (Looper.myLooper() == g47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        }
    }

    public final void z(int i) {
        hh9 W;
        int P = P(i);
        ((jj2) this.c).x(P);
        RecyclerView recyclerView = (RecyclerView) ((nx8) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (W = RecyclerView.W(childAt)) != null) {
            if (W.l() && !W.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + W + recyclerView.E());
            }
            W.a(256);
        }
        RecyclerView.d(recyclerView, P);
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i(Editable editable) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    public y37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public y37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public y37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public y37(CastDevice castDevice, oxf oxfVar) {
        this.a = (byte) 15;
        n7f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = oxfVar;
    }

    public y37(rfc rfcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = rfcVar;
    }

    public y37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new y23(executorService);
        this.c = new y23(executorService);
        Tasks.forResult(null);
        this.d = new y23(executorService2);
    }

    public y37(hp6 hp6Var) {
        this.a = (byte) 4;
        this.b = hp6Var;
        this.c = w;
        this.d = new int[32];
    }

    public y37() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public y37(nx8 nx8Var) {
        this.a = (byte) 21;
        this.b = nx8Var;
        this.c = new jj2((byte) 0);
        this.d = new ArrayList();
    }

    public y37(hh4 hh4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = hh4Var;
    }

    public y37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public y37(g47 g47Var) {
        this.a = (byte) 25;
        this.b = new ova(0);
        this.c = new ova(0);
        this.d = new WeakReference(g47Var);
    }

    public y37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public y37(byte[] bArr, qe6 qe6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = qe6Var;
    }

    public y37(vz6 vz6Var, qe6 qe6Var) {
        this.a = (byte) 12;
        this.b = vz6Var.k;
        this.c = vz6Var.n;
        this.d = qe6Var;
    }

    public y37(w30[] w30VarArr) {
        this.a = (byte) 27;
        ?? ng0Var = new ng0();
        ng0Var.m = 0;
        ng0Var.o = 0;
        ng0Var.p = 0;
        byte[] bArr = smc.b;
        ng0Var.n = bArr;
        ng0Var.q = bArr;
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
        this.c = ng0Var;
        this.d = obj;
        w30VarArr2[w30VarArr.length] = ng0Var;
        w30VarArr2[w30VarArr.length + 1] = obj;
    }

    public y37(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.<init>(java.lang.String):void");
    }

    public y37(pv2 pv2Var) {
        this.a = (byte) 6;
        this.b = pv2Var;
        this.c = Choreographer.getInstance();
        this.d = new oo(this, (byte) 0);
    }

    public y37(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public y37(byte b) {
        this.a = b;
    }

    public y37(af3 af3Var, fp8 fp8Var) {
        this.a = (byte) 29;
        this.d = af3Var;
        this.b = new HashMap();
        this.c = fp8Var;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
