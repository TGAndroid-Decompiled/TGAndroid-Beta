package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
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
public class wz6 implements zc6, q12, ibb, v79, oc8 {
    public static int e;
    public static volatile wz6 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final dz2 n = new dz2((byte) 0);
    public static final ta r = new ta((byte) 29);
    public static final u03 s = new Object();
    public static final byte[] w = new byte[0];
    public static final uc6 x = new uc6(0, -9223372036854775807L);
    public static final uc6 y = new uc6(2, -9223372036854775807L);
    public static final uc6 E = new uc6(3, -9223372036854775807L);

    public wz6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        jz6 jz6Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = alb.b;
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
                    jz6Var = new jz6(context, str);
                    this.b = jz6Var;
                } else if (i3 >= 28) {
                    jz6Var = new jz6(context, str);
                    this.b = jz6Var;
                } else {
                    jz6Var = new jz6(context, str);
                    this.b = jz6Var;
                }
                jz6 jz6Var2 = jz6Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                l0(new iz6((byte) 1), new Handler(mainLooper));
                jz6Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new wn4(context, jz6Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            wd6.i("tag must not be null or empty");
            throw null;
        }
        wd6.i("context must not be null");
        throw null;
    }

    public static void C(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(wz6.class.getClassLoader());
        }
    }

    public static wz6 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new wz6(context);
                }
            }
        }
        return f;
    }

    public static void b0(ie4 ie4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                ie4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void w() {
        if (!((Boolean) new t03(0, s, u03.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void x() {
        if (!((Boolean) new t03(0, s, u03.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static ib3 y(dv6 dv6Var) {
        String uri;
        boolean z;
        boolean z2;
        zi4 zi4Var = new zi4((byte) 5);
        byte[] bArr = null;
        zi4Var.d = null;
        Uri uri2 = dv6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = dv6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        u0f.f(z);
        obj.b = zi4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        wq5 wq5Var = dv6Var.c;
        er5 er5Var = wq5Var.a;
        if (er5Var == null) {
            er5Var = wq5Var.c();
            wq5Var.a = er5Var;
        }
        tdc n2 = er5Var.n();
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
        int i = p51.a;
        obf obfVar = new obf((byte) 17);
        UUID uuid = dv6Var.a;
        uuid.getClass();
        boolean z4 = dv6Var.d;
        boolean z5 = dv6Var.e;
        int[] e2 = que.e(dv6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            u0f.f(z2);
        }
        ib3 ib3Var = new ib3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, obfVar);
        byte[] bArr2 = dv6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        u0f.p(ib3Var.x.isEmpty());
        ib3Var.L = bArr;
        return ib3Var;
    }

    public static Bundle y0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public final void A(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (vr5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    B((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void A0(boolean z, float f2) {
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

    public final Object B(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (h5f.b()) {
            try {
                h5f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                vr5 vr5Var = (vr5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = vr5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            B(cls2, hashSet);
                        }
                    }
                }
                obj = vr5Var.b((Context) this.d);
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

    public final void B0() {
        boolean z;
        d07 d07Var = (d07) ((WeakReference) this.d).get();
        if (d07Var != null) {
            if (Looper.myLooper() == d07Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
        }
    }

    public final void D(et2 et2Var) {
        da6 da6Var;
        d07 d07Var = (d07) ((WeakReference) this.d).get();
        if (d07Var == null) {
            return;
        }
        B0();
        do {
            dt2 dt2Var = (dt2) et2Var.c.poll();
            if (dt2Var == null) {
                et2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(et2Var.a);
            atomicReference.set(dt2Var.run());
            da6Var = (da6) atomicReference.get();
        } while (da6Var.isDone());
        da6Var.b(new qn1(this, d07Var, et2Var, (byte) 27), zo3.a);
    }

    public final void E(final cz6 cz6Var) {
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        if (et2Var != null) {
            final jj8 jj8Var = et2Var.g;
            et2Var.g = jj8.b;
            et2Var.c.add(new dt2(cz6Var, jj8Var) {
                public final cz6 b;

                @Override
                public final da6 run() {
                    d07 d07Var = (d07) ((WeakReference) wz6.this.d).get();
                    if (d07Var != null) {
                        d07Var.n(this.b);
                    }
                    return gq5.b;
                }
            });
            if (et2Var.f) {
                return;
            }
            et2Var.f = true;
            D(et2Var);
        }
    }

    public final cs3 F(lv6 lv6Var) {
        ib3 ib3Var;
        lv6Var.b.getClass();
        dv6 dv6Var = lv6Var.b.c;
        if (dv6Var == null) {
            return cs3.u;
        }
        synchronized (this.b) {
            if (!dv6Var.equals((dv6) this.c)) {
                this.c = dv6Var;
                this.d = y(dv6Var);
            }
            ib3Var = (ib3) this.d;
            ib3Var.getClass();
        }
        return ib3Var;
    }

    public final Object G(Bitmap bitmap) {
        tj0 tj0Var = (tj0) this.b;
        if (tj0Var.a(bitmap)) {
            this.d = ((yj0) this.c).a(bitmap);
            tj0Var.b(bitmap);
        }
        return this.d;
    }

    public rj0 H() {
        int[] iArr;
        tk6 tk6Var = (tk6) this.b;
        int i = tk6Var.a;
        int i2 = tk6Var.b;
        rj0 rj0Var = new rj0(i, i2);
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
            byte[] b = tk6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = tk6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        rj0Var.c(i27, i25);
                    }
                }
            }
            return rj0Var;
        }
        throw vp7.a();
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        pfb pfbVar;
        String str = (String) this.c;
        kr0 kr0Var = (kr0) this.d;
        long j3 = kr0Var.d;
        s12 s12Var = (s12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof uq6) {
                    zbb l = zbb.l((uq6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    qfb D = qfb.D(kr0Var.a.getParentActivity(), kr0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (ef7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (pfbVar = D.n) != null && pfbVar.getParent() == null) {
                                hl.t3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = hl.q;
                            rectF.set(0.0f, hl.M(100.0f), point.x, hl.M(100.0f) + point.y);
                            D.H = hl.M(8.0f);
                            D.r.c();
                            dfb dfbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            dfbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            hl.f2(D.b);
                            zbb zbbVar = D.L1;
                            if (zbbVar != null) {
                                D.d1.setText(zbbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new zdb(D, (byte) 26));
                            D.b();
                        }
                    }
                    hl.e3(new vq0(s12Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final View I(int i) {
        return ((RecyclerView) ((h44) this.b).b).getChildAt(P(i));
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((RecyclerView) ((h44) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final sq5 L() {
        B0();
        return sq5.q(((ps) this.b).values());
    }

    public final cz6 M(Object obj) {
        B0();
        return (cz6) ((ps) this.b).get(obj);
    }

    public final long N() {
        ob3 ob3Var = (ob3) this.d;
        if (ob3Var != null) {
            return ob3Var.d;
        }
        return -1L;
    }

    @Override
    public final boolean O0() {
        return true;
    }

    public final int P(int i) {
        ih2 ih2Var = (ih2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((h44) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int t = i - (i2 - ih2Var.t(i2));
                if (t == 0) {
                    while (ih2Var.x(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += t;
            }
            return -1;
        }
        return -1;
    }

    public final wy0 Q(cz6 cz6Var) {
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        if (et2Var != null) {
            return et2Var.b;
        }
        return null;
    }

    public final View R(int i) {
        return ((RecyclerView) ((h44) this.b).b).getChildAt(i);
    }

    public final int S() {
        return ((RecyclerView) ((h44) this.b).b).getChildCount();
    }

    public final boolean T() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void U(View view) {
        ((ArrayList) this.d).add(view);
        h44 h44Var = (h44) this.b;
        ub9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) h44Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = hlc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = hlc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void V(defpackage.l73 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.rz8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.V(l73, android.net.Uri, java.util.Map, long, long, rz8):void");
    }

    public final boolean W(cz6 cz6Var) {
        B0();
        if (((ps) this.c).get(cz6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean X() {
        if (((vc6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final boolean Y(cz6 cz6Var, int i) {
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        d07 d07Var = (d07) ((WeakReference) this.d).get();
        if (et2Var != null && et2Var.e.a(i) && d07Var != null) {
            d07Var.t();
            if (d07Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(cz6 cz6Var, int i) {
        boolean z;
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        if (et2Var != null) {
            bda bdaVar = et2Var.d;
            bdaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.e("Use contains(Command) for custom command", z);
            for (ada adaVar : bdaVar.a) {
                if (adaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(android.view.View r13, defpackage.k89 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.a(android.view.View, k89, boolean, boolean):void");
    }

    public final boolean a0(cz6 cz6Var, ada adaVar) {
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        if (et2Var != null) {
            er5 er5Var = et2Var.d.a;
            adaVar.getClass();
            if (er5Var.contains(adaVar) || ln2.i(adaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final void c0(xc6 xc6Var) {
        gd9 gd9Var = (gd9) this.b;
        vc6 vc6Var = (vc6) this.c;
        if (vc6Var != null) {
            vc6Var.a(true);
        }
        if (xc6Var != null) {
            gd9Var.execute(new l04(xc6Var, (byte) 22));
        }
        d85 d85Var = gd9Var.b;
        gd9Var.a.shutdown();
    }

    @Override
    public final void d(ArrayList arrayList) {
        nc1 nc1Var = (nc1) this.c;
        if (nc1Var.getParent() == null) {
            ((ic1) this.d).b.i();
        } else {
            nc1Var.setSegments(arrayList);
        }
    }

    public final void d0(nj njVar) {
        sj8 sj8Var = (sj8) ((HashMap) this.b).remove(njVar);
        sj8Var.getClass();
        pc3 pc3Var = (pc3) ((qc3) this.d).o.get(sj8Var);
        if (pc3Var != null) {
            synchronized (pc3Var) {
                pc3Var.d--;
            }
        }
    }

    @Override
    public final void e(long j, long j2, boolean z) {
        ((jc1) this.b).h(j, j2, z);
    }

    public final void e0() {
        RecyclerView recyclerView;
        int i;
        ((ih2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((h44) this.b).b;
            if (size < 0) {
                break;
            }
            ub9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = hlc.a;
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

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            vc6 vc6Var = (vc6) this.c;
            if (vc6Var != null) {
                int i = vc6Var.a;
                IOException iOException2 = vc6Var.e;
                if (iOException2 != null && vc6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void g0(cz6 cz6Var) {
        ArrayList arrayList;
        B0();
        et2 et2Var = (et2) ((ps) this.c).remove(cz6Var);
        if (et2Var != null) {
            ((ps) this.b).remove(et2Var.a);
            wy0 wy0Var = et2Var.b;
            synchronized (wy0Var.c) {
                wy0Var.b = true;
                arrayList = new ArrayList(((ps) wy0Var.d).values());
                ((ps) wy0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((cca) obj).o();
            }
            d07 d07Var = (d07) ((WeakReference) this.d).get();
            if (d07Var != null && !d07Var.i()) {
                egc.X(d07Var.l, new bt2(d07Var, cz6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void h() {
        ic1 ic1Var = (ic1) this.d;
        hc1 hc1Var = ic1Var.a;
        jc1 jc1Var = ic1Var.c;
        if (jc1Var != null) {
            jc1Var.e();
            ic1Var.c = null;
        }
        nc1 nc1Var = (nc1) this.c;
        if (nc1Var.getParent() != null) {
            hc1Var.M(nc1Var);
        }
        new e31(hc1Var.m(), hc1Var.n()).Q(2131624012, 36, xd6.M0(2131744355, null)).k(true);
    }

    public final void h0(zh2 zh2Var) {
        if (((wh2) this.b) != null) {
            for (int i = 0; i < zh2Var.a.size(); i++) {
                wh2 wh2Var = (wh2) this.b;
                wh2Var.h.remove(zh2Var.c(i).d);
                wh2Var.g();
            }
        }
    }

    public final void i(Object obj, cz6 cz6Var, bda bdaVar, jj8 jj8Var) {
        ps psVar = (ps) this.c;
        B0();
        cz6 M = M(obj);
        if (M == null) {
            ((ps) this.b).put(obj, cz6Var);
            xvb xvbVar = xvb.a;
            d6c d6cVar = d6c.b;
            d07 d07Var = (d07) ((WeakReference) this.d).get();
            if (d07Var != null) {
                d07Var.t();
                yj8 yj8Var = d07Var.t;
                xvbVar = yj8Var.T0();
                if (yj8Var.m0(30)) {
                    d6cVar = yj8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new npa(0);
            psVar.put(cz6Var, new et2(obj, obj2, bdaVar, jj8Var, xvbVar, d6cVar));
            return;
        }
        et2 et2Var = (et2) psVar.get(M);
        et2Var.getClass();
        et2Var.d = bdaVar;
        et2Var.e = jj8Var;
    }

    public final void j0(boolean z) {
        ((jz6) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw uv6.l(it);
    }

    public final void k0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            p4d.j("Null backendName");
        }
    }

    public final void l0(iz6 iz6Var, Handler handler) {
        jz6 jz6Var = (jz6) this.b;
        if (iz6Var == null) {
            jz6Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        jz6Var.d(iz6Var, handler);
    }

    public final void m(cz6 cz6Var, int i, dt2 dt2Var) {
        B0();
        et2 et2Var = (et2) ((ps) this.c).get(cz6Var);
        if (et2Var != null) {
            jj8 jj8Var = et2Var.g;
            jj8Var.getClass();
            ij8 ij8Var = new ij8(jj8Var);
            ij8Var.a.b(i);
            et2Var.g = ij8Var.b();
            et2Var.c.add(dt2Var);
        }
    }

    public final void n0(th2 th2Var) {
        zh2 zh2Var;
        zh2 zh2Var2 = (zh2) this.c;
        if (zh2Var2 != null && ((th2) this.d) == null && th2Var != null) {
            o(zh2Var2);
        }
        if (((th2) this.d) != null && (zh2Var = (zh2) this.c) != null && th2Var == null) {
            h0(zh2Var);
        }
        th2 th2Var2 = (th2) this.d;
        if (th2Var2 != null) {
            kd9 kd9Var = th2Var2.a;
            r0f.e("Must be called from the main thread.");
            kd9Var.i.remove(th2Var2);
        }
        if (th2Var != null) {
            th2Var.a.p(th2Var);
            zh2 zh2Var3 = (zh2) this.c;
            if (zh2Var3 != null) {
                th2Var.d = zh2Var3;
                th2Var.g = 0;
                th2Var.h = 0;
                th2Var.p();
            }
        }
        this.d = th2Var;
    }

    public final void o(zh2 zh2Var) {
        if (((wh2) this.b) == null) {
            this.b = new wh2();
        }
        for (int i = 0; i < zh2Var.a.size(); i++) {
            wh2 wh2Var = (wh2) this.b;
            yh2 c = zh2Var.c(i);
            wh2Var.h.put(c.d, c);
            wh2Var.g();
        }
    }

    public final void o0(MediaMetadataCompat mediaMetadataCompat) {
        jz6 jz6Var = (jz6) this.b;
        jz6Var.h = mediaMetadataCompat;
        MediaSession mediaSession = jz6Var.a;
        if (mediaMetadataCompat.b == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.b);
    }

    @Override
    public final void p() {
        ((z32) this.c).R.y();
    }

    public final void p0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.p0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override
    public final boolean q() {
        return false;
    }

    public final void q0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", uv6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    wd6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        jz6 jz6Var = (jz6) this.b;
        MediaSession mediaSession = jz6Var.a;
        jz6Var.g = arrayList;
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
                queueItem = sz6.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void r(int i, View view, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((h44) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((ih2) this.c).y(P, z);
        if (z) {
            U(view);
        }
        recyclerView.addView(view, P);
        ub9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        xa9 xa9Var = recyclerView.x;
        if (xa9Var != null && V != null) {
            xa9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hb9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void r0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.r0(int):void");
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            z32 z32Var = (z32) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            s12 s12Var = z32Var.b;
            if (!hashMap.isEmpty() && z32Var.R != null && !z32Var.L) {
                z32Var.L = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof uq6) {
                        uq6 uq6Var = (uq6) obj;
                        String str2 = uq6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = uq6Var.I;
                        }
                        obj2.e = uq6Var.c;
                        obj2.f = uq6Var.g;
                        obj2.k = uq6Var.s;
                        obj2.o = uq6Var.b;
                        CharSequence charSequence = uq6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = uq6Var.n;
                        obj2.j = uq6Var.r;
                        obj2.h = uq6Var.x;
                    }
                }
                jj.X(s12Var.G3, s12Var.W0(), arrayList2.size() + s12Var.S0(), new l32(z32Var, i, arrayList2, z2, (byte) 0));
            }
        }
    }

    public final void s0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.s0(int):void");
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((h44) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((ih2) this.c).y(P, z);
        if (z) {
            U(view);
        }
        ub9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, P, layoutParams);
    }

    public final void t0(wc6 wc6Var, tc6 tc6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        vc6 vc6Var = new vc6(this, myLooper, wc6Var, tc6Var, i, SystemClock.elapsedRealtime());
        if (((vc6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        this.c = vc6Var;
        vc6Var.b();
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((ih2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final ta0 u() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((cq8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new ta0((String) this.b, (byte[]) this.c, (cq8) this.d);
        }
        llb.g("Missing required properties:".concat(str));
        return null;
    }

    public final FileOutputStream u0() {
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
            bg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void v() {
        vc6 vc6Var = (vc6) this.c;
        vc6Var.getClass();
        vc6Var.a(false);
    }

    public final synchronized void w0() {
        ((qc3) this.d).c.E();
    }

    public final void x0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            h44 h44Var = (h44) this.b;
            ub9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) h44Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = hlc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final void z(int i) {
        ub9 V;
        int P = P(i);
        ((ih2) this.c).z(P);
        RecyclerView recyclerView = (RecyclerView) ((h44) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, P);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void l(Editable editable) {
    }

    @Override
    public final void v0(Object obj) {
    }

    public wz6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public wz6(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wz6(CastDevice castDevice, zqf zqfVar) {
        this.a = (byte) 15;
        r0f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = zqfVar;
    }

    public wz6(yj0 yj0Var) {
        this.a = (byte) 9;
        this.b = new tj0();
        this.c = yj0Var;
    }

    public wz6(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new s03(executorService);
        this.c = new s03(executorService);
        Tasks.forResult(null);
        this.d = new s03(executorService2);
    }

    public wz6(tk6 tk6Var) {
        this.a = (byte) 4;
        this.b = tk6Var;
        this.c = w;
        this.d = new int[32];
    }

    public wz6() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public wz6(h44 h44Var) {
        this.a = (byte) 21;
        this.b = h44Var;
        this.c = new ih2((byte) 0);
        this.d = new ArrayList();
    }

    public wz6(ie4 ie4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ie4Var;
    }

    public wz6(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public wz6(d07 d07Var) {
        this.a = (byte) 25;
        this.b = new npa(0);
        this.c = new npa(0);
        this.d = new WeakReference(d07Var);
    }

    public wz6(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public wz6(byte[] bArr, da6 da6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = da6Var;
    }

    public wz6(tv6 tv6Var, da6 da6Var) {
        this.a = (byte) 12;
        this.b = tv6Var.k;
        this.c = tv6Var.n;
        this.d = da6Var;
    }

    public wz6(p20[] p20VarArr) {
        this.a = (byte) 27;
        ?? ef0Var = new ef0();
        ef0Var.m = 0;
        ef0Var.o = 0;
        ef0Var.p = 0;
        byte[] bArr = egc.b;
        ef0Var.n = bArr;
        ef0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        l20 l20Var = l20.e;
        obj.d = l20Var;
        obj.e = l20Var;
        obj.f = l20Var;
        obj.g = l20Var;
        ByteBuffer byteBuffer = p20.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        p20[] p20VarArr2 = new p20[p20VarArr.length + 2];
        this.b = p20VarArr2;
        System.arraycopy(p20VarArr, 0, p20VarArr2, 0, p20VarArr.length);
        this.c = ef0Var;
        this.d = obj;
        p20VarArr2[p20VarArr.length] = ef0Var;
        p20VarArr2[p20VarArr.length + 1] = obj;
    }

    public wz6(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.<init>(java.lang.String):void");
    }

    public wz6(o15 o15Var) {
        this.a = (byte) 6;
        this.b = o15Var;
        this.c = Choreographer.getInstance();
        this.d = new nn(this, (byte) 0);
    }

    public wz6(z32 z32Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = z32Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public wz6(byte b) {
        this.a = b;
    }

    public wz6(qc3 qc3Var, sj8 sj8Var) {
        this.a = (byte) 29;
        this.d = qc3Var;
        this.b = new HashMap();
        this.c = sj8Var;
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
