package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;
public final class xh8 implements qga, k2d, qo8, ct9, p7a, me9, le9, fi5, ji5, lrb, pyb, OnCompleteListener, ir9 {
    public static xh8 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public xh8(ArrayList arrayList) {
        this.a = (byte) 24;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            ond ondVar = (ond) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = ondVar.b;
            jArr[i2 + 1] = ondVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static xh8 C(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        xh8 xh8Var = new xh8(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) xh8Var.c)) {
            ((ArrayDeque) xh8Var.c).clear();
            String string = ((SharedPreferences) xh8Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) xh8Var.c).add(str);
                    }
                }
                return xh8Var;
            }
            return xh8Var;
        }
    }

    public static int P(fi7 fi7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fi7 fi7Var2 = (fi7) arrayList.get(i);
            if (fi7Var2 == fi7Var || (fi7Var2.i1() == fi7Var.i1() && fi7.E0(fi7Var2.k) == fi7.E0(fi7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean Q() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static xh8 R(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new xh8(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static xh8 n(View view) {
        return new xh8(view);
    }

    public static Object s(Task task) {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e3);
            }
            throw ((IOException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static Object[] z(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        w2c w2cVar = k3c.a0;
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, i + 1);
        for (int i3 = 0; i3 < length; i3++) {
            objArr2[iArr[i3]] = objArr[i3];
        }
        return objArr2;
    }

    @Override
    public final void A(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override
    public final void B() {
        o2d o2dVar = (o2d) this.d;
        if (o2dVar.b != ((qrb) this.c)) {
            return;
        }
        o2dVar.i();
        o2dVar.a.a();
    }

    public final ColorStateList D(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (g = ue.g((Context) this.b, resourceId)) != null) {
            return g;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final void E() {
        a2b a2bVar = (a2b) this.d;
        hza hzaVar = (hza) this.b;
        a2bVar.H1(hzaVar, true);
        int i = w0b.T;
        hzaVar.g();
        hzaVar.h.invalidate();
        ka5 ka5Var = a2bVar.W1;
        if (ka5Var != null) {
            ka5Var.g();
        }
    }

    @Override
    public final void E0(Canvas canvas, View view, long j) {
        ((hza) this.b).h.drawChild(canvas, view, j);
    }

    @Override
    public final void F() {
        ((hza) this.b).h.P0(true);
    }

    public final Drawable G(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return kfe.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    public final Drawable H(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            gr a = gr.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    @Override
    public final int I(Object obj) {
        mpb mpbVar;
        p1b[] p1bVarArr = ((a2b) this.d).i1;
        zo9 adapter = ((hza) this.b).h.getAdapter();
        if (adapter instanceof x1b) {
            x1b x1bVar = (x1b) adapter;
            ArrayList arrayList = x1bVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof fi7) && (mpbVar = x1bVar.s) != null) {
                int P = P((fi7) obj, mpbVar.i);
                if (P >= 0) {
                    return arrayList.size() + P;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof fi7) {
            int P2 = P((fi7) obj, p1bVarArr[0].a);
            if (P2 >= 0) {
                return p1bVarArr[0].m + P2;
            }
            return Integer.MIN_VALUE;
        } else {
            return Integer.MIN_VALUE;
        }
    }

    public final Typeface J(int i, int i2, js jsVar) {
        js jsVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = kv9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        jsVar.f();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    wv6 wv6Var = xsc.b;
                    Typeface typeface = (Typeface) wv6Var.a(xsc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new bh9(jsVar, typeface, (byte) 28));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            zw4 a = pbf.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    jsVar.f();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    jsVar2 = jsVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    jsVar2.f();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    jsVar2 = jsVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    jsVar2.f();
                                    return null;
                                }
                            }
                            try {
                                return xsc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, jsVar);
                            } catch (IOException e4) {
                                e = e4;
                                jsVar2 = jsVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                jsVar2.f();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                jsVar2 = jsVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                jsVar2.f();
                                return null;
                            }
                        }
                        jsVar2 = jsVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = xsc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                wv6Var.b(xsc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new bh9(jsVar2, d, (byte) 28));
                            } else {
                                jsVar2.f();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            jsVar2.f();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            jsVar2.f();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        jsVar2 = jsVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        jsVar2 = jsVar;
                    }
                } else {
                    String resourceName = resources.getResourceName(resourceId);
                    String hexString = Integer.toHexString(resourceId);
                    throw new Resources.NotFoundException("Resource \"" + resourceName + "\" (" + hexString + ") is not a Font: " + typedValue);
                }
            }
        }
        return null;
    }

    @Override
    public final void K(ii5 ii5Var) {
        int i;
        int[] iArr;
        int i2;
        w42 w42Var = (w42) this.c;
        hza hzaVar = (hza) this.b;
        zo9 adapter = hzaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = hzaVar.h.getPaddingBottom();
        ii5Var.j = false;
        ii5Var.k = false;
        ii5Var.l = i;
        ii5Var.m = 0;
        ii5Var.n = paddingBottom;
        int width = hzaVar.h.getWidth();
        for (int i3 : (int[]) ii5Var.c.clone()) {
            int e0 = a2b.e0(i3);
            w42Var.b(width, e0, i3, e0);
            int i4 = w42Var.c;
            if (hzaVar.h.getAdapter() instanceof x1b) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = w42Var.b;
            int i6 = w42Var.d;
            int i7 = w42Var.c;
            int i8 = w42Var.a;
            ii5Var.p(i3, i4, i2, i5, i6, ds1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override
    public final float M() {
        return ((hza) this.b).h.getPaddingTop();
    }

    public final void N(uc5 uc5Var) {
        try {
            xof xofVar = (xof) this.c;
            qxd qxdVar = new qxd(uc5Var);
            Parcel R = xofVar.R();
            j9e.c(R, qxdVar);
            xofVar.V(R, 9);
        } catch (RemoteException e2) {
            uod.k(e2);
        }
    }

    public final r4d O(an2 an2Var, String str) {
        boolean isInstance;
        r4d t;
        u4d u4dVar = (u4d) this.c;
        w4d w4dVar = (w4d) this.b;
        w4dVar.getClass();
        LinkedHashMap linkedHashMap = w4dVar.a;
        r4d r4dVar = (r4d) linkedHashMap.get(str);
        Class cls = an2Var.a;
        cls.getClass();
        Map map = an2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = wsc.g(num.intValue(), r4dVar);
        } else {
            if (cls.isPrimitive()) {
                cls = yff.a(iq9.a(cls));
            }
            isInstance = cls.isInstance(r4dVar);
        }
        if (isInstance) {
            if (u4dVar instanceof zba) {
                zba zbaVar = (zba) u4dVar;
                r4dVar.getClass();
                fg6 fg6Var = zbaVar.d;
                if (fg6Var != null) {
                    pq pqVar = zbaVar.e;
                    pqVar.getClass();
                    rgf.a(r4dVar, pqVar, fg6Var);
                }
            }
            r4dVar.getClass();
            return r4dVar;
        }
        nx7 nx7Var = new nx7((f73) this.d);
        ((LinkedHashMap) nx7Var.a).put(cyf.e, str);
        try {
            t = u4dVar.t(an2Var, nx7Var);
        } catch (Error unused) {
            t = u4dVar.t(an2Var, d73.b);
        }
        t.getClass();
        r4d r4dVar2 = (r4d) linkedHashMap.put(str, t);
        if (r4dVar2 != null) {
            r4dVar2.a();
        }
        return t;
    }

    @Override
    public final int S() {
        return ((hza) this.b).s.J;
    }

    @Override
    public final void T(int i, boolean z) {
        a2b a2bVar = (a2b) this.d;
        hza hzaVar = (hza) this.b;
        if (z) {
            boolean m0 = a2b.m0(hzaVar.y);
            a2bVar.f1[m0 ? 1 : 0] = i;
            if (!m0) {
                yxa.C(i);
            } else if (a2bVar.X(hzaVar.y) >= 5 || a2b.z0(hzaVar.y)) {
                yxa.G(i);
            }
        }
        hzaVar.h.J1();
        cn.Z3(hzaVar.h);
        hzaVar.g();
        a2bVar.H1(hzaVar, true);
        hzaVar.h.invalidate();
        ka5 ka5Var = a2bVar.W1;
        if (ka5Var != null) {
            ka5Var.g();
        }
    }

    public final String U() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void V(String str, String str2, String str3, String str4) {
        hr4 hr4Var = (hr4) this.c;
        if (str2 != null && str3 != null) {
            hr4Var.a();
            wr4 wr4Var = hr4Var.c;
            String str5 = wr4Var.h;
            hr4Var.a();
            String str6 = wr4Var.a;
            if (str5 != null) {
                URL url = new URL(yz6.o(str, ":", str4, xyb.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (Q()) {
                    StringBuilder l = xyb.l("Topic ", str4, " for: ", str, " with url: ");
                    l.append(url);
                    Log.d("FirebaseMessaging", l.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("x-goog-api-key", str6);
                httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
                httpURLConnection.setDoOutput(false);
                try {
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        String responseMessage = httpURLConnection.getResponseMessage();
                        try {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException unused) {
                        }
                        try {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } catch (IOException unused2) {
                        }
                        httpURLConnection.disconnect();
                        if (responseCode >= 200 && responseCode < 300) {
                            if (Q()) {
                                Log.d("FirebaseMessaging", y50.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                wo6.o("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (Q()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            wo6.o(yz6.n("Topic ", str4, " failed: ", responseMessage));
                            return;
                        }
                    } catch (IOException e2) {
                        throw new IOException("SERVICE_NOT_AVAILABLE", e2);
                    }
                } catch (Throwable th) {
                    try {
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    } catch (IOException unused3) {
                    }
                    try {
                        InputStream errorStream2 = httpURLConnection.getErrorStream();
                        if (errorStream2 != null) {
                            errorStream2.close();
                        }
                    } catch (IOException unused4) {
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            }
            wo6.o("Project ID or API Key is missing");
            return;
        }
        wo6.o("FIS auth token or FIS ID is empty");
    }

    public final void W(wv9 wv9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(wv9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) wv9Var, (wv9) serializable);
    }

    public final void X() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean Y(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new fka(this, (byte) 23));
            }
        }
        return remove;
    }

    @Override
    public final void a(ye8 ye8Var) {
        long d;
        long j;
        ((udc) this.c).getClass();
        String str = ayc.a;
        udc udcVar = (udc) this.c;
        synchronized (udcVar) {
            long j2 = udcVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + udcVar.b;
            } else {
                d = udcVar.d();
            }
            j = d;
        }
        long e2 = ((udc) this.c).e();
        if (j != -9223372036854775807L && e2 != -9223372036854775807L) {
            ix4 ix4Var = (ix4) this.b;
            if (e2 != ix4Var.y) {
                hx4 a = ix4Var.a();
                a.x = e2;
                ix4 ix4Var2 = new ix4(a);
                this.b = ix4Var2;
                ((vmc) this.d).g(ix4Var2);
            }
            int a2 = ye8Var.a();
            ((vmc) this.d).e(a2, ye8Var);
            ((vmc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        r7e r7eVar = (r7e) this.b;
        String str = (String) this.c;
        kf6 kf6Var = (kf6) this.d;
        x9g x9gVar = (x9g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (r7eVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        zkf.j("Not connected to device", z);
        szd szdVar = (szd) x9gVar.k();
        Parcel R = szdVar.R();
        R.writeString(str);
        a9e.c(R, kf6Var);
        szdVar.W(R, 13);
        synchronized (r7eVar.s) {
            if (r7eVar.p != null) {
                r7eVar.i(2477);
            }
            r7eVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
        this.c = udcVar;
        rrcVar.a();
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 5);
        this.d = n1;
        n1.g((ix4) this.b);
    }

    @Override
    public final int c(View view) {
        if ((view instanceof d2b) && (view.getLayoutParams() instanceof hp9)) {
            ((hza) this.b).h.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int d(long j) {
        long[] jArr = (long[]) this.d;
        int b = ayc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void e() {
        kyc kycVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (kycVar = (kyc) this.c) != null) {
            zArr[0] = true;
            kycVar.a(Boolean.TRUE);
        }
        cn.h3(new h((d61) this.d, (byte) 1), 200L);
    }

    @Override
    public final int f0() {
        return cn.M(18.0f);
    }

    @Override
    public final boolean g() {
        return !((a2b) this.d).a;
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 9:
                return new b73((Context) ((v9) this.b).a, (daa) ((me9) this.c).mo24get(), (fd0) ((vrf) this.d).mo24get(), (byte) 18);
            case 10:
                return new vua((k23) ((up4) this.b).b, (ncc) ((le9) this.c).mo24get(), (tc3) ((le9) this.d).mo24get());
            default:
                return new oqc(new Object(), new vrf((byte) 29), (ni3) ((rq2) this.b).mo24get(), (vc0) ((qv2) this.c).mo24get(), (omd) ((qra) this.d).mo24get());
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        o2d o2dVar = (o2d) this.d;
        if (o2dVar.b == ((qrb) this.c)) {
            o2dVar.g = arrayList;
        }
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final long j(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        alf.f(z2);
        return jArr[i];
    }

    @Override
    public final void k(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((dqa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new q69(str, (lyc) this.b, (e) this.c, (kyc) this.d));
    }

    @Override
    public final Object o(int i) {
        if (i >= 0) {
            zo9 adapter = ((hza) this.b).h.getAdapter();
            if (adapter instanceof x1b) {
                x1b x1bVar = (x1b) adapter;
                ArrayList arrayList = x1bVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                mpb mpbVar = x1bVar.s;
                if (mpbVar != null && size < mpbVar.i.size()) {
                    return x1bVar.s.i.get(size);
                }
                return null;
            }
            p1b p1bVar = ((a2b) this.d).i1[0];
            ArrayList arrayList2 = p1bVar.a;
            int i2 = i - p1bVar.m;
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        f5b f5bVar = ((w7a) this.b).a;
        synchronized (f5bVar) {
            f5bVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
        bub bubVar = ((s39) this.d).R;
        if (bubVar != null) {
            bubVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        bsb bsbVar = (bsb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        s39 s39Var = (s39) this.d;
        g30 g30Var = s39Var.L;
        if (g30Var != null && g30Var.g) {
            int i = s39Var.f;
            int i2 = s39Var.h;
            g30Var.d = true;
            g30Var.e = i;
            g30Var.f = i2;
            o35 o35Var = (o35) g30Var.c;
            if (o35Var != null) {
                o35Var.a(Integer.valueOf(i), Integer.valueOf(g30Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            s39Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = s39Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (bsbVar.M0 == s39Var.a) {
                    bsbVar.M0 = null;
                }
                s39Var.a = null;
                s39Var.invalidate();
                return;
            }
            return;
        }
        j0d j0dVar = s39Var.n;
        if (j0dVar != null) {
            if (g30Var == null || !g30Var.g) {
                j0dVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new bj8(this, bsbVar, (byte) 27)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        s39 s39Var = (s39) this.d;
        m2d m2dVar = s39Var.e;
        if (m2dVar == null) {
            return;
        }
        boolean c0 = m2dVar.c0();
        q39 q39Var = s39Var.O;
        if (c0) {
            cn.g3(q39Var);
        } else {
            cn.r(q39Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((s39) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        s39 s39Var = (s39) this.d;
        bsb bsbVar = (bsb) this.b;
        if (bsbVar != null) {
            asb V = s39Var.e.V(bsbVar.d1);
            bsbVar.d1 = V;
            j0d j0dVar = s39Var.n;
            if (j0dVar != null) {
                j0dVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        s39Var.f = i4;
        int i5 = (int) (i2 * f);
        s39Var.h = i5;
        if (bsbVar != null && (bsbVar.k0 != i4 || bsbVar.l0 != i5)) {
            bsbVar.k0 = i4;
            bsbVar.l0 = i5;
            bsbVar.z();
        }
        s39Var.a();
        j0d j0dVar2 = s39Var.n;
        if (j0dVar2 != null) {
            int i6 = s39Var.f;
            int i7 = s39Var.h;
            j0dVar2.d = i6;
            j0dVar2.e = i7;
            ko4 ko4Var = j0dVar2.b;
            if (ko4Var != null) {
                ko4Var.postRunnable(new ho4(ko4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override
    public final List p(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                ond ondVar = (ond) list.get(i);
                o93 o93Var = ondVar.a;
                if (o93Var.e == -3.4028235E38f) {
                    arrayList2.add(ondVar);
                } else {
                    arrayList.add(o93Var);
                }
            }
        }
        Collections.sort(arrayList2, new zfa((byte) 28));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            o93 o93Var2 = ((ond) arrayList2.get(i3)).a;
            arrayList.add(new o93(o93Var2.a, o93Var2.b, o93Var2.c, o93Var2.d, (-1) - i3, 1, o93Var2.g, o93Var2.h, o93Var2.i, o93Var2.n, o93Var2.o, o93Var2.j, o93Var2.k, o93Var2.l, o93Var2.m, o93Var2.p, o93Var2.q, o93Var2.r));
        }
        return arrayList;
    }

    @Override
    public final int q() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void t() {
        ((hza) this.b).h.J1();
        a2b a2bVar = (a2b) this.d;
        a2bVar.C();
        ka5 ka5Var = a2bVar.W1;
        if (ka5Var != null) {
            ka5Var.g();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                return (String) this.b;
            case 29:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                e6b e6bVar = (e6b) this.c;
                String str = "";
                while (true) {
                    e6bVar = (e6b) e6bVar.c;
                    if (e6bVar != null) {
                        Object obj = e6bVar.b;
                        sb.append(str);
                        if (obj != null && obj.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
            default:
                return super.toString();
        }
    }

    public final String u(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
            if (i2 < size) {
                sb.append((String) arrayList3.get(i2));
                if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                    sb.append(str);
                } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
        }
    }

    @Override
    public final void v(float f, float f2, int i, int i2) {
        hza hzaVar = (hza) this.b;
        hzaVar.s.x1(i);
        a2b.K1(hzaVar, hzaVar.h.getWidth());
        hzaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        hzaVar.s.g1(i2, Math.round(f) - hzaVar.h.getPaddingTop());
    }

    @Override
    public final void w(long j, long j2, boolean z) {
        ((lf1) this.b).h(j, j2, z);
    }

    @Override
    public final boolean x(float f) {
        int i;
        int i2;
        hza hzaVar = (hza) this.b;
        a2b a2bVar = (a2b) this.d;
        if (hzaVar != a2bVar.b0[0] || !a2b.r0(hzaVar) || ((i = hzaVar.y) != 0 && !a2b.m0(i))) {
            return false;
        }
        if ((!a2bVar.d1 || !a2b.m0(hzaVar.y)) && !a2bVar.Z0 && !a2bVar.q0() && !a2bVar.t0() && !hzaVar.h.getFastScroll().n && f >= hzaVar.h.getPaddingTop() - a2b.e0(hzaVar.s.J)) {
            zo9 adapter = hzaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.r0().W0()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void y(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    public xh8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xh8(wga wgaVar, xof xofVar) {
        this.a = (byte) 26;
        this.c = xofVar;
        zkf.h(wgaVar);
        this.b = wgaVar;
    }

    public xh8(w4d w4dVar, u4d u4dVar, f73 f73Var) {
        this.a = (byte) 22;
        w4dVar.getClass();
        u4dVar.getClass();
        f73Var.getClass();
        this.b = w4dVar;
        this.c = u4dVar;
        this.d = f73Var;
    }

    public xh8(String str, Boolean bool, eg1 eg1Var, String str2) {
        this.a = (byte) 15;
        this.b = str;
        this.c = str2;
        this.d = eg1Var;
    }

    public xh8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public xh8(View view) {
        this.a = (byte) 20;
        this.d = view;
        zzc zzcVar = new zzc(this, view);
        this.b = zzcVar;
        view.addOnLayoutChangeListener(zzcVar);
    }

    public xh8(String str, xv9[] xv9VarArr) {
        this.a = (byte) 5;
        System.currentTimeMillis();
        this.b = str;
        this.c = xv9VarArr;
        this.d = null;
    }

    public xh8(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                e6b e6bVar = new e6b((byte) 16, false);
                this.c = e6bVar;
                this.d = e6bVar;
                this.b = str;
                return;
            default:
                hx4 hx4Var = new hx4();
                hx4Var.r = zt7.n("video/mp2t");
                hx4Var.s = zt7.n(str);
                this.b = new ix4(hx4Var);
                return;
        }
    }

    public xh8(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 12;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public xh8(Context context, TypedArray typedArray) {
        this.a = (byte) 14;
        this.b = context;
        this.c = typedArray;
    }

    public xh8(Context context, LocationManager locationManager) {
        this.a = (byte) 18;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public xh8(hr4 hr4Var, FirebaseMessaging firebaseMessaging, qr4 qr4Var) {
        this.a = (byte) 16;
        this.b = qr4Var;
        this.c = hr4Var;
        this.d = firebaseMessaging;
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    public xh8() {
        this.a = (byte) 8;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public xh8(View view, c6d c6dVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 23;
        ke keVar = new ke(this, (byte) 21);
        this.b = view;
        this.c = c6dVar;
        view.addOnAttachStateChangeListener(keVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(c6dVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(c6dVar);
        }
    }

    public xh8(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 13;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap hashMap = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                num = Integer.valueOf(hashMap.size());
                hashMap.put(obj, num);
            }
            iArr[i] = num.intValue();
        }
        this.b = iArr;
        this.c = z(objArr, iArr);
        this.d = z(objArr2, iArr);
    }

    public xh8(a2b a2bVar, hza hzaVar) {
        this.a = (byte) 11;
        this.d = a2bVar;
        this.c = new w42();
        this.b = hzaVar;
    }

    @Override
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
