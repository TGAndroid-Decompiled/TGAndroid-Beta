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
public final class xg8 implements rfa, y0d, qn8, cs9, p6a, nd9, md9, bi5, fi5, mqb, kxb, OnCompleteListener, iq9 {
    public static xg8 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public xg8(ArrayList arrayList) {
        this.a = (byte) 24;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            gmd gmdVar = (gmd) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = gmdVar.b;
            jArr[i2 + 1] = gmdVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static xg8 C(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        xg8 xg8Var = new xg8(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) xg8Var.c)) {
            ((ArrayDeque) xg8Var.c).clear();
            String string = ((SharedPreferences) xg8Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) xg8Var.c).add(str);
                    }
                }
                return xg8Var;
            }
            return xg8Var;
        }
    }

    public static int P(qh7 qh7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qh7 qh7Var2 = (qh7) arrayList.get(i);
            if (qh7Var2 == qh7Var || (qh7Var2.i1() == qh7Var.i1() && qh7.E0(qh7Var2.k) == qh7.E0(qh7Var.k))) {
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

    public static xg8 R(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new xg8(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static xg8 n(View view) {
        return new xg8(view);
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
        q1c q1cVar = e2c.a0;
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
        c1d c1dVar = (c1d) this.d;
        if (c1dVar.b != ((rqb) this.c)) {
            return;
        }
        c1dVar.i();
        c1dVar.a.a();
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
    public final void D0(Canvas canvas, View view, long j) {
        ((hya) this.b).h.drawChild(canvas, view, j);
    }

    @Override
    public final void E() {
        a1b a1bVar = (a1b) this.d;
        hya hyaVar = (hya) this.b;
        a1bVar.H1(hyaVar, true);
        int i = wza.T;
        hyaVar.g();
        hyaVar.h.invalidate();
        ia5 ia5Var = a1bVar.W1;
        if (ia5Var != null) {
            ia5Var.g();
        }
    }

    @Override
    public final void F() {
        ((hya) this.b).h.P0(true);
    }

    public final Drawable G(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return fee.a((Context) this.b, resourceId);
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
        nob nobVar;
        p0b[] p0bVarArr = ((a1b) this.d).i1;
        zn9 adapter = ((hya) this.b).h.getAdapter();
        if (adapter instanceof x0b) {
            x0b x0bVar = (x0b) adapter;
            ArrayList arrayList = x0bVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof qh7) && (nobVar = x0bVar.s) != null) {
                int P = P((qh7) obj, nobVar.i);
                if (P >= 0) {
                    return arrayList.size() + P;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof qh7) {
            int P2 = P((qh7) obj, p0bVarArr[0].a);
            if (P2 >= 0) {
                return p0bVarArr[0].m + P2;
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
            ThreadLocal threadLocal = ku9.a;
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
                    tv6 tv6Var = orc.b;
                    Typeface typeface = (Typeface) tv6Var.a(orc.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new jg9(jsVar, typeface, (byte) 24));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            xw4 a = haf.a(resources.getXml(resourceId), resources);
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
                                return orc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, jsVar);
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
                            Typeface d = orc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                tv6Var.b(orc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new jg9(jsVar2, d, (byte) 24));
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
    public final void K(ei5 ei5Var) {
        int i;
        int[] iArr;
        int i2;
        u42 u42Var = (u42) this.c;
        hya hyaVar = (hya) this.b;
        zn9 adapter = hyaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = hyaVar.h.getPaddingBottom();
        ei5Var.j = false;
        ei5Var.k = false;
        ei5Var.l = i;
        ei5Var.m = 0;
        ei5Var.n = paddingBottom;
        int width = hyaVar.h.getWidth();
        for (int i3 : (int[]) ei5Var.c.clone()) {
            int e0 = a1b.e0(i3);
            u42Var.b(width, e0, i3, e0);
            int i4 = u42Var.c;
            if (hyaVar.h.getAdapter() instanceof x0b) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = u42Var.b;
            int i6 = u42Var.d;
            int i7 = u42Var.c;
            int i8 = u42Var.a;
            ei5Var.p(i3, i4, i2, i5, i6, bs1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override
    public final float M() {
        return ((hya) this.b).h.getPaddingTop();
    }

    public final void N(rc5 rc5Var) {
        try {
            onf onfVar = (onf) this.c;
            hwd hwdVar = new hwd(rc5Var);
            Parcel R = onfVar.R();
            a8e.c(R, hwdVar);
            onfVar.V(R, 9);
        } catch (RemoteException e2) {
            pod.k(e2);
        }
    }

    public final g3d O(ym2 ym2Var, String str) {
        boolean isInstance;
        g3d t;
        j3d j3dVar = (j3d) this.c;
        l3d l3dVar = (l3d) this.b;
        l3dVar.getClass();
        LinkedHashMap linkedHashMap = l3dVar.a;
        g3d g3dVar = (g3d) linkedHashMap.get(str);
        Class cls = ym2Var.a;
        cls.getClass();
        Map map = ym2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = nrc.b(num.intValue(), g3dVar);
        } else {
            if (cls.isPrimitive()) {
                cls = qef.a(ip9.a(cls));
            }
            isInstance = cls.isInstance(g3dVar);
        }
        if (isInstance) {
            if (j3dVar instanceof zaa) {
                zaa zaaVar = (zaa) j3dVar;
                g3dVar.getClass();
                cg6 cg6Var = zaaVar.d;
                if (cg6Var != null) {
                    pq pqVar = zaaVar.e;
                    pqVar.getClass();
                    nff.a(g3dVar, pqVar, cg6Var);
                }
            }
            g3dVar.getClass();
            return g3dVar;
        }
        zw7 zw7Var = new zw7((d73) this.d);
        ((LinkedHashMap) zw7Var.a).put(twf.e, str);
        try {
            t = j3dVar.t(ym2Var, zw7Var);
        } catch (Error unused) {
            t = j3dVar.t(ym2Var, b73.b);
        }
        t.getClass();
        g3d g3dVar2 = (g3d) linkedHashMap.put(str, t);
        if (g3dVar2 != null) {
            g3dVar2.a();
        }
        return t;
    }

    @Override
    public final int S() {
        return ((hya) this.b).s.J;
    }

    @Override
    public final void T(int i, boolean z) {
        a1b a1bVar = (a1b) this.d;
        hya hyaVar = (hya) this.b;
        if (z) {
            boolean m0 = a1b.m0(hyaVar.y);
            a1bVar.f1[m0 ? 1 : 0] = i;
            if (!m0) {
                xwa.C(i);
            } else if (a1bVar.X(hyaVar.y) >= 5 || a1b.z0(hyaVar.y)) {
                xwa.G(i);
            }
        }
        hyaVar.h.K1();
        cn.Z3(hyaVar.h);
        hyaVar.g();
        a1bVar.H1(hyaVar, true);
        hyaVar.h.invalidate();
        ia5 ia5Var = a1bVar.W1;
        if (ia5Var != null) {
            ia5Var.g();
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
        fr4 fr4Var = (fr4) this.c;
        if (str2 != null && str3 != null) {
            fr4Var.a();
            ur4 ur4Var = fr4Var.c;
            String str5 = ur4Var.h;
            fr4Var.a();
            String str6 = ur4Var.a;
            if (str5 != null) {
                URL url = new URL(jz6.p(str, ":", str4, bxb.m("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (Q()) {
                    StringBuilder m = bxb.m("Topic ", str4, " for: ", str, " with url: ");
                    m.append(url);
                    Log.d("FirebaseMessaging", m.toString());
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
                                fv3.e("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (Q()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            fv3.e(jz6.o("Topic ", str4, " failed: ", responseMessage));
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
            fv3.e("Project ID or API Key is missing");
            return;
        }
        fv3.e("FIS auth token or FIS ID is empty");
    }

    public final void W(wu9 wu9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(wu9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) wu9Var, (wu9) serializable);
    }

    public final void X() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean Y(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new kia(this, (byte) 25));
            }
        }
        return remove;
    }

    @Override
    public final void a(yd8 yd8Var) {
        long d;
        long j;
        ((kcc) this.c).getClass();
        String str = swc.a;
        kcc kccVar = (kcc) this.c;
        synchronized (kccVar) {
            long j2 = kccVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + kccVar.b;
            } else {
                d = kccVar.d();
            }
            j = d;
        }
        long e2 = ((kcc) this.c).e();
        if (j != -9223372036854775807L && e2 != -9223372036854775807L) {
            gx4 gx4Var = (gx4) this.b;
            if (e2 != gx4Var.y) {
                fx4 a = gx4Var.a();
                a.x = e2;
                gx4 gx4Var2 = new gx4(a);
                this.b = gx4Var2;
                ((llc) this.d).g(gx4Var2);
            }
            int a2 = yd8Var.a();
            ((llc) this.d).e(a2, yd8Var);
            ((llc) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        i6e i6eVar = (i6e) this.b;
        String str = (String) this.c;
        hf6 hf6Var = (hf6) this.d;
        o8g o8gVar = (o8g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (i6eVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        rjf.j("Not connected to device", z);
        jyd jydVar = (jyd) o8gVar.k();
        Parcel R = jydVar.R();
        R.writeString(str);
        r7e.c(R, hf6Var);
        jydVar.W(R, 13);
        synchronized (i6eVar.s) {
            if (i6eVar.p != null) {
                i6eVar.i(2477);
            }
            i6eVar.p = taskCompletionSource;
        }
    }

    @Override
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
        this.c = kccVar;
        iqcVar.a();
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 5);
        this.d = m1;
        m1.g((gx4) this.b);
    }

    @Override
    public final int c(View view) {
        if ((view instanceof d1b) && (view.getLayoutParams() instanceof ho9)) {
            ((hya) this.b).h.getClass();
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
        int b = swc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final void e() {
        cxc cxcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (cxcVar = (cxc) this.c) != null) {
            zArr[0] = true;
            cxcVar.a(Boolean.TRUE);
        }
        cn.h3(new h((b61) this.d, (byte) 1), 200L);
    }

    @Override
    public final int e0() {
        return cn.M(18.0f);
    }

    @Override
    public final boolean g() {
        return !((a1b) this.d).a;
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 9:
                return new z63((Context) ((v9) this.b).a, (d9a) ((nd9) this.c).mo24get(), (fd0) ((mqf) this.d).mo24get(), (byte) 18);
            case 10:
                return new vta((i23) ((sp4) this.b).b, (cbc) ((md9) this.c).mo24get(), (rc3) ((md9) this.d).mo24get());
            default:
                return new fpc(new Object(), new mqf((byte) 29), (li3) ((pq2) this.b).mo24get(), (vc0) ((ov2) this.c).mo24get(), (fld) ((qqa) this.d).mo24get());
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        c1d c1dVar = (c1d) this.d;
        if (c1dVar.b == ((rqb) this.c)) {
            c1dVar.g = arrayList;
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
        tjf.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        tjf.f(z2);
        return jArr[i];
    }

    @Override
    public final void k(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((dpa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new r59(str, (dxc) this.b, (e) this.c, (cxc) this.d));
    }

    @Override
    public final Object o(int i) {
        if (i >= 0) {
            zn9 adapter = ((hya) this.b).h.getAdapter();
            if (adapter instanceof x0b) {
                x0b x0bVar = (x0b) adapter;
                ArrayList arrayList = x0bVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                nob nobVar = x0bVar.s;
                if (nobVar != null && size < nobVar.i.size()) {
                    return x0bVar.s.i.get(size);
                }
                return null;
            }
            p0b p0bVar = ((a1b) this.d).i1[0];
            ArrayList arrayList2 = p0bVar.a;
            int i2 = i - p0bVar.m;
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
        f4b f4bVar = ((w6a) this.b).a;
        synchronized (f4bVar) {
            f4bVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
        dtb dtbVar = ((s29) this.d).R;
        if (dtbVar != null) {
            dtbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        crb crbVar = (crb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        s29 s29Var = (s29) this.d;
        g30 g30Var = s29Var.L;
        if (g30Var != null && g30Var.g) {
            int i = s29Var.f;
            int i2 = s29Var.h;
            g30Var.d = true;
            g30Var.e = i;
            g30Var.f = i2;
            m35 m35Var = (m35) g30Var.c;
            if (m35Var != null) {
                m35Var.a(Integer.valueOf(i), Integer.valueOf(g30Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            s29Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = s29Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (crbVar.M0 == s29Var.a) {
                    crbVar.M0 = null;
                }
                s29Var.a = null;
                s29Var.invalidate();
                return;
            }
            return;
        }
        xyc xycVar = s29Var.n;
        if (xycVar != null) {
            if (g30Var == null || !g30Var.g) {
                xycVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new vk8(this, crbVar, (byte) 24)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        s29 s29Var = (s29) this.d;
        a1d a1dVar = s29Var.e;
        if (a1dVar == null) {
            return;
        }
        boolean c0 = a1dVar.c0();
        q29 q29Var = s29Var.O;
        if (c0) {
            cn.g3(q29Var);
        } else {
            cn.r(q29Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((s29) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        s29 s29Var = (s29) this.d;
        crb crbVar = (crb) this.b;
        if (crbVar != null) {
            brb V = s29Var.e.V(crbVar.d1);
            crbVar.d1 = V;
            xyc xycVar = s29Var.n;
            if (xycVar != null) {
                xycVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        s29Var.f = i4;
        int i5 = (int) (i2 * f);
        s29Var.h = i5;
        if (crbVar != null && (crbVar.k0 != i4 || crbVar.l0 != i5)) {
            crbVar.k0 = i4;
            crbVar.l0 = i5;
            crbVar.z();
        }
        s29Var.a();
        xyc xycVar2 = s29Var.n;
        if (xycVar2 != null) {
            int i6 = s29Var.f;
            int i7 = s29Var.h;
            xycVar2.d = i6;
            xycVar2.e = i7;
            io4 io4Var = xycVar2.b;
            if (io4Var != null) {
                io4Var.postRunnable(new fo4(io4Var, i6, i7, (byte) 0));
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
                gmd gmdVar = (gmd) list.get(i);
                m93 m93Var = gmdVar.a;
                if (m93Var.e == -3.4028235E38f) {
                    arrayList2.add(gmdVar);
                } else {
                    arrayList.add(m93Var);
                }
            }
        }
        Collections.sort(arrayList2, new zea((byte) 26));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            m93 m93Var2 = ((gmd) arrayList2.get(i3)).a;
            arrayList.add(new m93(m93Var2.a, m93Var2.b, m93Var2.c, m93Var2.d, (-1) - i3, 1, m93Var2.g, m93Var2.h, m93Var2.i, m93Var2.n, m93Var2.o, m93Var2.j, m93Var2.k, m93Var2.l, m93Var2.m, m93Var2.p, m93Var2.q, m93Var2.r));
        }
        return arrayList;
    }

    @Override
    public final int q() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void t() {
        ((hya) this.b).h.K1();
        a1b a1bVar = (a1b) this.d;
        a1bVar.C();
        ia5 ia5Var = a1bVar.W1;
        if (ia5Var != null) {
            ia5Var.g();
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
                f5b f5bVar = (f5b) this.c;
                String str = "";
                while (true) {
                    f5bVar = (f5b) f5bVar.c;
                    if (f5bVar != null) {
                        Object obj = f5bVar.b;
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
        hya hyaVar = (hya) this.b;
        hyaVar.s.x1(i);
        a1b.K1(hyaVar, hyaVar.h.getWidth());
        hyaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        hyaVar.s.g1(i2, Math.round(f) - hyaVar.h.getPaddingTop());
    }

    @Override
    public final void w(long j, long j2, boolean z) {
        ((jf1) this.b).h(j, j2, z);
    }

    @Override
    public final boolean x(float f) {
        int i;
        int i2;
        hya hyaVar = (hya) this.b;
        a1b a1bVar = (a1b) this.d;
        if (hyaVar != a1bVar.b0[0] || !a1b.r0(hyaVar) || ((i = hyaVar.y) != 0 && !a1b.m0(i))) {
            return false;
        }
        if ((!a1bVar.d1 || !a1b.m0(hyaVar.y)) && !a1bVar.Z0 && !a1bVar.q0() && !a1bVar.t0() && !hyaVar.h.getFastScroll().n && f >= hyaVar.h.getPaddingTop() - a1b.e0(hyaVar.s.J)) {
            zn9 adapter = hyaVar.h.getAdapter();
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

    public xg8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xg8(xfa xfaVar, onf onfVar) {
        this.a = (byte) 26;
        this.c = onfVar;
        rjf.h(xfaVar);
        this.b = xfaVar;
    }

    public xg8(l3d l3dVar, j3d j3dVar, d73 d73Var) {
        this.a = (byte) 22;
        l3dVar.getClass();
        j3dVar.getClass();
        d73Var.getClass();
        this.b = l3dVar;
        this.c = j3dVar;
        this.d = d73Var;
    }

    public xg8(String str, Boolean bool, cg1 cg1Var, String str2) {
        this.a = (byte) 15;
        this.b = str;
        this.c = str2;
        this.d = cg1Var;
    }

    public xg8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public xg8(View view) {
        this.a = (byte) 20;
        this.d = view;
        oyc oycVar = new oyc(this, view);
        this.b = oycVar;
        view.addOnLayoutChangeListener(oycVar);
    }

    public xg8(String str, xu9[] xu9VarArr) {
        this.a = (byte) 5;
        System.currentTimeMillis();
        this.b = str;
        this.c = xu9VarArr;
        this.d = null;
    }

    public xg8(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                f5b f5bVar = new f5b((byte) 16, false);
                this.c = f5bVar;
                this.d = f5bVar;
                this.b = str;
                return;
            default:
                fx4 fx4Var = new fx4();
                fx4Var.r = lt7.n("video/mp2t");
                fx4Var.s = lt7.n(str);
                this.b = new gx4(fx4Var);
                return;
        }
    }

    public xg8(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 12;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public xg8(Context context, TypedArray typedArray) {
        this.a = (byte) 14;
        this.b = context;
        this.c = typedArray;
    }

    public xg8(Context context, LocationManager locationManager) {
        this.a = (byte) 18;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public xg8(fr4 fr4Var, FirebaseMessaging firebaseMessaging, or4 or4Var) {
        this.a = (byte) 16;
        this.b = or4Var;
        this.c = fr4Var;
        this.d = firebaseMessaging;
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    public xg8() {
        this.a = (byte) 8;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public xg8(View view, r4d r4dVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 23;
        ke keVar = new ke(this, (byte) 21);
        this.b = view;
        this.c = r4dVar;
        view.addOnAttachStateChangeListener(keVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(r4dVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(r4dVar);
        }
    }

    public xg8(Object[] objArr, Object[] objArr2) {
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

    public xg8(a1b a1bVar, hya hyaVar) {
        this.a = (byte) 11;
        this.d = a1bVar;
        this.c = new u42();
        this.b = hyaVar;
    }

    @Override
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
