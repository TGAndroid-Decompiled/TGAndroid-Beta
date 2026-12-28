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
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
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
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class w37 implements mh6, p22, ufb, im2, j55, k55, uc9, wi7, qh8 {
    public static int e;
    public static volatile w37 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final n03 n = new n03((byte) 0);
    public static final ua r = new ua((byte) 29);
    public static final f23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final hh6 x = new hh6(0, -9223372036854775807L);
    public static final hh6 y = new hh6(2, -9223372036854775807L);
    public static final hh6 H = new hh6(3, -9223372036854775807L);

    public w37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        j37 j37Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = jpb.b;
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
                    j37Var = new j37(context, str);
                    this.b = j37Var;
                } else if (i3 >= 28) {
                    j37Var = new j37(context, str);
                    this.b = j37Var;
                } else {
                    j37Var = new j37(context, str);
                    this.b = j37Var;
                }
                j37 j37Var2 = j37Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                h0(new i37((byte) 1), new Handler(mainLooper));
                j37Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new jf4(context, j37Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            ji6.l("tag must not be null or empty");
            throw null;
        }
        ji6.l("context must not be null");
        throw null;
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(w37.class.getClassLoader());
        }
    }

    public static w37 M(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new w37(context);
                }
            }
        }
        return f;
    }

    public static int V(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void X(ai4 ai4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                ai4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void e0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static Bundle t0(Bundle bundle) {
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

    public static final void w() {
        if (!((Boolean) new e23(0, s, f23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void x() {
        if (!((Boolean) new e23(0, s, f23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (s0i.b()) {
            try {
                s0i.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                iw5 iw5Var = (iw5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = iw5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = iw5Var.b((Context) this.d);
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
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        jd9 jd9Var;
        float f2;
        float f3;
        boolean z3;
        yv1 yv1Var = (yv1) this.d;
        hh0 U6 = yv1Var.U6(((xa7) this.b).j1(), true);
        gd9 gd9Var = null;
        if (U6 instanceof od2) {
            jd9Var = ((od2) U6).R;
        } else if (U6 instanceof om1) {
            jd9Var = ((om1) U6).d0;
        } else {
            jd9Var = null;
        }
        if (jd9Var != null) {
            gd9Var = jd9Var.k(id9Var);
        }
        if (gd9Var != null) {
            f3 = (gd9Var.A / 2.0f) + jd9Var.c + gd9Var.x;
            f2 = (gd9Var.z / 2.0f) + jd9Var.b + gd9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (id9Var != null && id9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        yv1Var.Hb(U6, (xa7) this.b, (vc9) this.c, view, f2, f3, id9Var, false, z3, z2, false);
    }

    @Override
    public final synchronized void C() {
        ((gxe) this.c).C();
    }

    public final java.lang.Object E(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.E(android.graphics.Bitmap):java.lang.Object");
    }

    @Override
    public final synchronized void E0() {
        ((gxe) this.c).E0();
        l55 l55Var = (l55) this.b;
        Objects.requireNonNull(l55Var);
        ((qaf) this.d).f(new wf1(l55Var, (byte) 0), true);
    }

    public ol0 F() {
        int[] iArr;
        ip6 ip6Var = (ip6) this.b;
        int i = ip6Var.a;
        int i2 = ip6Var.b;
        ol0 ol0Var = new ol0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] b = ip6Var.b((i2 * i5) / 5, (byte[]) this.c);
            int i6 = (i << 2) / 5;
            for (int i7 = i / 5; i7 < i6; i7++) {
                int i8 = (b[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i9) {
                i11 = i12;
                i9 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 > length / 16) {
            int i20 = i11 - 1;
            int i21 = -1;
            int i22 = i20;
            while (i20 > i14) {
                int i23 = i20 - i14;
                int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                if (i24 > i21) {
                    i22 = i20;
                    i21 = i24;
                }
                i20--;
            }
            int i25 = i22 << 3;
            byte[] a = ip6Var.a();
            int[] iArr2 = ol0Var.d;
            int i26 = ol0Var.c;
            int i27 = i >>> 5;
            int i28 = i & 31;
            int i29 = 0;
            while (i29 < i2) {
                int i30 = i29 * i;
                int i31 = i29 * i26;
                int i32 = i3;
                while (i32 < i27) {
                    iArr2[i31 + i32] = V(i30, i25, a) | (V(i30 + 8, i25, a) << 8) | (V(i30 + 16, i25, a) << 16) | (V(i30 + 24, i25, a) << 24);
                    i32++;
                    i30 += 32;
                }
                if (i28 != 0) {
                    int i33 = 0;
                    for (int i34 = 0; i34 < i28; i34++) {
                        i33 |= (((a[i30 + i34] & 255) - i25) >>> 31) << i34;
                    }
                    iArr2[i31 + i27] = i33;
                }
                i29++;
                i3 = 0;
            }
            return ol0Var;
        }
        throw hv7.a();
    }

    public final View G(int i) {
        return ((RecyclerView) ((f98) this.b).b).getChildAt(N(i));
    }

    public final int H() {
        return ((RecyclerView) ((f98) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override
    public final void I(m55 m55Var) {
        ((qaf) this.d).f(new vf1(this, m55Var, (byte) 0), true);
    }

    @Override
    public final boolean J() {
        return true;
    }

    public final long K() {
        sd3 sd3Var = (sd3) this.d;
        if (sd3Var != null) {
            return sd3Var.d;
        }
        return -1L;
    }

    @Override
    public final boolean K1() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final int N(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((f98) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int A = i - (i2 - ti2Var.A(i2));
                if (A == 0) {
                    while (ti2Var.G(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += A;
            }
            return -1;
        }
        return -1;
    }

    public final View O(int i) {
        return ((RecyclerView) ((f98) this.b).b).getChildAt(i);
    }

    public final int P() {
        return ((RecyclerView) ((f98) this.b).b).getChildCount();
    }

    public final boolean Q() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void R(View view) {
        ((ArrayList) this.d).add(view);
        f98 f98Var = (f98) this.b;
        kg9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) f98Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = fef.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = fef.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void S(defpackage.z83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.t49 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.S(z83, android.net.Uri, java.util.Map, long, long, t49):void");
    }

    public final boolean T() {
        if (((ih6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void Y(kh6 kh6Var) {
        wh9 wh9Var = (wh9) this.b;
        ih6 ih6Var = (ih6) this.c;
        if (ih6Var != null) {
            ih6Var.a(true);
        }
        if (kh6Var != null) {
            wh9Var.execute(new qu3(kh6Var, (byte) 27));
        }
        ua5 ua5Var = wh9Var.b;
        wh9Var.a.shutdown();
    }

    @Override
    public final void a() {
        ((lr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final uc3 b(dt4 dt4Var, LogSessionId logSessionId) {
        uc3 b = ((od3) this.b).b(dt4Var, logSessionId);
        this.c = b.c();
        return b;
    }

    @Override
    public final boolean c() {
        return ((od3) this.b).c();
    }

    public final void c0() {
        RecyclerView recyclerView;
        int i;
        ((ti2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((f98) this.b).b;
            if (size < 0) {
                break;
            }
            kg9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = fef.a;
                    view.setImportantForAccessibility(i2);
                }
                X.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(kj2 kj2Var) {
        if (((hj2) this.b) != null) {
            for (int i = 0; i < kj2Var.a.size(); i++) {
                hj2 hj2Var = (hj2) this.b;
                hj2Var.h.remove(kj2Var.b(i).d);
                hj2Var.g();
            }
        }
    }

    @Override
    public final void e() {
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

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(boolean z) {
        ((j37) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw ss6.l(it);
    }

    public final void g0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            i1g.h("Null backendName");
        }
    }

    public final void h0(i37 i37Var, Handler handler) {
        j37 j37Var = (j37) this.b;
        if (i37Var == null) {
            j37Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        j37Var.d(i37Var, handler);
    }

    @Override
    public final uc3 i(dt4 dt4Var, LogSessionId logSessionId) {
        uc3 i = ((od3) this.b).i(dt4Var, logSessionId);
        this.d = i.c();
        return i;
    }

    public final void i0(ej2 ej2Var) {
        kj2 kj2Var;
        kj2 kj2Var2 = (kj2) this.c;
        if (kj2Var2 != null && ((ej2) this.d) == null && ej2Var != null) {
            l(kj2Var2);
        }
        if (((ej2) this.d) != null && (kj2Var = (kj2) this.c) != null && ej2Var == null) {
            d0(kj2Var);
        }
        ej2 ej2Var2 = (ej2) this.d;
        if (ej2Var2 != null) {
            ai9 ai9Var = ej2Var2.a;
            dvh.e("Must be called from the main thread.");
            ai9Var.i.remove(ej2Var2);
        }
        if (ej2Var != null) {
            ej2Var.a.p(ej2Var);
            kj2 kj2Var3 = (kj2) this.c;
            if (kj2Var3 != null) {
                ej2Var.d = kj2Var3;
                ej2Var.g = 0;
                ej2Var.h = 0;
                ej2Var.p();
            }
        }
        this.d = ej2Var;
    }

    @Override
    public final synchronized void i1(m55 m55Var, long j) {
        ((gxe) this.c).t(m55Var, j);
    }

    @Override
    public final void j() {
        ((b52) this.c).i0.E();
    }

    public final void j0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        j37 j37Var = (j37) this.b;
        j37Var.h = mediaMetadataCompat;
        MediaSession mediaSession = j37Var.a;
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
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    public final void k0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.k0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void l(kj2 kj2Var) {
        if (((hj2) this.b) == null) {
            this.b = new hj2();
        }
        for (int i = 0; i < kj2Var.a.size(); i++) {
            hj2 hj2Var = (hj2) this.b;
            jj2 b = kj2Var.b(i);
            hj2Var.h.put(b.d, b);
            hj2Var.g();
        }
    }

    public final void l0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", ss6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    ji6.l("queue shouldn't have null items");
                    return;
                }
            }
        }
        j37 j37Var = (j37) this.b;
        MediaSession mediaSession = j37Var.a;
        j37Var.g = arrayList;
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
                queueItem = s37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    @Override
    public final void m(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            b52 b52Var = (b52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            v22 v22Var = b52Var.d;
            if (!hashMap.isEmpty() && b52Var.i0 != null && !b52Var.c0) {
                b52Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        String str2 = uu6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = uu6Var.I;
                        }
                        obj2.e = uu6Var.c;
                        obj2.f = uu6Var.g;
                        obj2.k = uu6Var.s;
                        obj2.o = uu6Var.b;
                        CharSequence charSequence = uu6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = uu6Var.n;
                        obj2.j = uu6Var.r;
                        obj2.h = uu6Var.x;
                    }
                }
                qk.X(v22Var.Q2, v22Var.k0(), arrayList2.size() + v22Var.f0(), new n42(b52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void m0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.m0(int):void");
    }

    @Override
    public final void n(ArrayList arrayList) {
        switch (this.a) {
            case 15:
                ae1 ae1Var = (ae1) this.c;
                if (ae1Var.getParent() == null) {
                    ((vd1) this.d).b.u();
                    return;
                } else {
                    ae1Var.setSegments(arrayList);
                    return;
                }
            default:
                l92 l92Var = (l92) this.b;
                View view = l92Var.a;
                if (l92Var.c == ((zfb[]) this.c)[0]) {
                    l92Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void o(long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                ((wd1) this.b).h(j, j2, z);
                return;
            default:
                return;
        }
    }

    public final void o0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.o0(int):void");
    }

    @Override
    public final void p(boolean z) {
        ((lr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    public final void q(int i, View view, boolean z) {
        int N;
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        if (i < 0) {
            N = recyclerView.getChildCount();
        } else {
            N = N(i);
        }
        ((ti2) this.c).H(N, z);
        if (z) {
            R(view);
        }
        recyclerView.addView(view, N);
        kg9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        of9 of9Var = recyclerView.x;
        if (of9Var != null && X != null) {
            of9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((xf9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void q0(jh6 jh6Var, gh6 gh6Var, int i) {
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
        evh.q(z);
        this.c = ih6Var;
        ih6Var.b();
    }

    @Override
    public final void r() {
        switch (this.a) {
            case 15:
                vd1 vd1Var = (vd1) this.d;
                ud1 ud1Var = vd1Var.a;
                wd1 wd1Var = vd1Var.c;
                if (wd1Var != null) {
                    wd1Var.e();
                    vd1Var.c = null;
                }
                ae1 ae1Var = (ae1) this.c;
                if (ae1Var.getParent() != null) {
                    ud1Var.M0(ae1Var);
                }
                new u41(ud1Var.o(), ud1Var.x()).Q(2131624012, 36, ki6.M0(2131744159, null)).k(true);
                return;
            default:
                if (((l92) this.b).c == ((zfb[]) this.c)[0]) {
                    m92.e((View) this.d);
                    return;
                }
                return;
        }
    }

    public final FileOutputStream r0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            e0(file2, (File) this.b);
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
            jz.c(file, "Failed to create directory for ");
            return null;
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        wjb wjbVar;
        String str = (String) this.c;
        ft0 ft0Var = (ft0) this.d;
        long j3 = ft0Var.d;
        v22 v22Var = (v22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof uu6) {
                    kgb l = kgb.l((uu6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    xjb D = xjb.D(ft0Var.a.getParentActivity(), ft0Var.b);
                    RectF rectF = D.L;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (gj7.w1(i5).B2()) {
                            jog.b(i5);
                        } else {
                            D.z0 = j3;
                            D.A0 = str;
                            D.y0 = false;
                            D.e = false;
                            D.G2 = false;
                            if (windowManager != null && (wjbVar = D.n) != null && wjbVar.getParent() == null) {
                                nm.x3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.O1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.S1 = l.K ? 1 : 0;
                            D.w0.g = false;
                            D.N = false;
                            Point point = nm.q;
                            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
                            D.K = nm.M(8.0f);
                            D.r.c();
                            kjb kjbVar = D.l0;
                            boolean z5 = D.N;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            kjbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.O = 0.0f;
                            nm.i2(D.b);
                            kgb kgbVar = D.O1;
                            if (kgbVar != null) {
                                D.g1.setText(kgbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.f1.b(false, false);
                            D.f1.b(true, true);
                            D.e(1.0f, true, new gib(D, (byte) 27));
                            D.b();
                        }
                    }
                    nm.i3(new rs0(v22Var, (byte) 0), 400L);
                }
            }
        }
    }

    @Override
    public final synchronized void s() {
        ((gxe) this.c).v();
    }

    public final void s0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            f98 f98Var = (f98) this.b;
            kg9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) f98Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = fef.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int N;
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        if (i < 0) {
            N = recyclerView.getChildCount();
        } else {
            N = N(i);
        }
        ((ti2) this.c).H(N, z);
        if (z) {
            R(view);
        }
        kg9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, N, layoutParams);
    }

    public final String toString() {
        switch (this.a) {
            case 27:
                return ((ti2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final vc0 u() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((dv8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new vc0((String) this.b, (byte[]) this.c, (dv8) this.d);
        }
        vce.b("Missing required properties:".concat(str));
        return null;
    }

    public final void u0(boolean z, float f2) {
        a8[] a8VarArr = (a8[]) this.d;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (z && ((i == 0 && Math.abs(f2 - 0.2f) < 0.01f) || ((i == 1 && Math.abs(f2 - 0.5f) < 0.1f) || ((i == 2 && Math.abs(f2 - 1.0f) < 0.1f) || ((i == 3 && Math.abs(f2 - 1.5f) < 0.1f) || (i == 4 && Math.abs(f2 - 2.0f) < 0.1f)))))) {
                a8VarArr[i].d(-9718023, -9718023);
            } else {
                a8VarArr[i].d(-328966, -328966);
            }
        }
        ((v7) this.c).e(true, f2);
    }

    public final void v() {
        ih6 ih6Var = (ih6) this.c;
        ih6Var.getClass();
        ih6Var.a(false);
    }

    public final void y(int i) {
        kg9 X;
        int N = N(i);
        ((ti2) this.c).I(N);
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        View childAt = recyclerView.getChildAt(N);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, N);
    }

    public final void z(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (iw5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    A((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    @Override
    public final void h(Editable editable) {
    }

    private final void U(long j, long j2, boolean z) {
    }

    public w37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public w37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public w37(CastDevice castDevice, uji ujiVar) {
        this.a = (byte) 18;
        dvh.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ujiVar;
    }

    public w37(wte wteVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = wteVar;
    }

    public w37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new d23(executorService);
        this.c = new d23(executorService);
        Tasks.forResult(null);
        this.d = new d23(executorService2);
    }

    public w37(ip6 ip6Var) {
        this.a = (byte) 4;
        this.b = ip6Var;
        this.c = w;
        this.d = new int[32];
    }

    public w37(f98 f98Var) {
        this.a = (byte) 27;
        this.b = f98Var;
        this.c = new ti2((byte) 0);
        this.d = new ArrayList();
    }

    public w37(ai4 ai4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ai4Var;
    }

    public w37(f55 f55Var, l55 l55Var, l55 l55Var2, qaf qafVar) {
        this.a = (byte) 20;
        evh.h(l55Var != l55Var2, "Creating a self loop in the chain: %s", l55Var);
        this.b = l55Var;
        this.c = new gxe(f55Var, l55Var2, qafVar);
        this.d = qafVar;
    }

    public w37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public w37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public w37(byte[] bArr, se6 se6Var) {
        this.a = (byte) 13;
        this.b = bArr;
        this.c = null;
        this.d = se6Var;
    }

    public w37(vz6 vz6Var, se6 se6Var) {
        this.a = (byte) 13;
        this.b = vz6Var.k;
        this.c = vz6Var.n;
        this.d = se6Var;
    }

    public w37(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.<init>(java.lang.String):void");
    }

    public w37(i75 i75Var) {
        this.a = (byte) 6;
        this.b = i75Var;
        this.c = Choreographer.getInstance();
        this.d = new ap(this, (byte) 0);
    }

    public w37(b52 b52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 24;
        this.c = b52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public w37(byte b) {
        this.a = b;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
