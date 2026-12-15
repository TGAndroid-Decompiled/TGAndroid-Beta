package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;
public class xi9 implements vz7, qr, nd6, yb1, r7a, d87, sf9, eua, jx5, hh9, pb4, o4a, v63, jh6, y3a, f6a, ml2 {
    public static xi9 c;
    public Object a;
    public static final Object b = new Object();
    public static final g3f d = new g3f((byte) 1);

    public xi9(byte b2) {
        u9f u9fVar;
        switch (b2) {
            case 3:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.a = new w4(this);
                    return;
                } else {
                    this.a = new w4(this);
                    return;
                }
            case 22:
                this.a = new zz8(bz4.l, (byte) 5);
                return;
            default:
                try {
                    u9fVar = (u9f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    u9fVar = d;
                }
                u9f[] u9fVarArr = {g3f.b, u9fVar};
                ?? obj = new Object();
                obj.a = u9fVarArr;
                Charset charset = w3f.a;
                this.a = obj;
                return;
        }
    }

    public static xi9 O() {
        xi9 xi9Var;
        synchronized (b) {
            xi9Var = c;
            if (xi9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                ?? obj = new Object();
                Handler handler = new Handler(looper);
                Looper.getMainLooper();
                obj.a = handler;
                c = obj;
                xi9Var = obj;
            }
        }
        return xi9Var;
    }

    public static float[] P(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d2;
        double d3;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i3;
        float f5;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d4 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c2 = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d5 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d6 = d4;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c3 = c2;
                float f6 = pointF3.x;
                double d7 = d5;
                int i9 = i4;
                int i10 = i6;
                double d8 = f6 - pointF2.x;
                dArr5[i9] = d8 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d9 = f7 - f6;
                dArr5[c3] = d9 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d9) - ((f10 - pointF2.y) / d8);
                i7 = i8;
                c2 = c3;
                d4 = d6;
                d5 = d7;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d2 = d4;
            char c4 = c2;
            double d10 = d5;
            d3 = 6.0d;
            dArr3[i] = d10;
            dArr3[i3] = d10;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d2;
            dArr6[i] = d10;
            dArr6[c4] = d10;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d11 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d12 = d11 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c4] * d12);
                dArr7[i] = d10;
                dArr3[i11] = dArr3[i11] - (d12 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d13 = dArr9[c4];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d14 = d13 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d14);
                dArr9[c4] = d10;
                dArr3[i13] = dArr3[i13] - (d14 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d2 = 1.0d;
            d3 = 6.0d;
            dArr = null;
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f11 = pointF6.x;
                    if (i18 < ((int) f11)) {
                        float f12 = i18;
                        PointF pointF7 = pointF5;
                        double d15 = f11 - pointF5.x;
                        double d16 = (f12 - f4) / d15;
                        double d17 = d2 - d16;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d16 * d16) * d16) - d16) * dArr11[i17]) + ((((d17 * d17) * d17) - d17) * dArr11[i16])) * ((d15 * d15) / d3)) + (pointF6.y * d16) + (pointF7.y * d17));
                        if (f13 > f2) {
                            f13 = f2;
                        } else if (f13 < 0.0f) {
                            f13 = 0.0f;
                        }
                        arrayList2.add(new PointF(f12, f13));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) o40.h(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) o40.h(1, arrayList2)).x;
        if (f15 < f2) {
            for (int i22 = ((int) f15) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    public static Task T(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j4c.c(1, new l1e(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final float B() {
        return o40.d(9.66f, oh0.h(((vk1) this.a).U0), 0);
    }

    @Override
    public final void C() {
        ((ud0) this.a).a.invalidate();
    }

    @Override
    public final int D() {
        vk1 vk1Var = (vk1) this.a;
        return vk1Var.V0 + vk1Var.W0;
    }

    @Override
    public final void E(float f, int i) {
        ra2 ra2Var = (ra2) this.a;
        ra2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ra2Var.P) {
            ra2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ra2Var.F.setFocusableInTouchMode(false);
            }
        }
        rv7.e().k(rv7.m1, 512);
    }

    public v4 H(int i) {
        return null;
    }

    @Override
    public final void I(String str) {
        zw0 zw0Var = (zw0) this.a;
        try {
            zw0Var.Q = System.currentTimeMillis();
            zw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        xc1 xc1Var = ((dd1) this.a).f;
        if (xc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                qy3.l(spannableStringBuilder, xc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            xc1Var.setText(spannableStringBuilder);
            xc1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final defpackage.qc3 K(defpackage.vl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi9.K(vl4):qc3");
    }

    @Override
    public final boolean K0(float f, float f2) {
        return ((hm3) this.a).f0.isInPreviewMode();
    }

    @Override
    public final void M(float f, float f2) {
        fr5 fr5Var;
        fr5Var = ((e) ((hm3) this.a).f0).parentLayout;
        ((ActionBarLayout) fr5Var).o();
    }

    public v4 N(int i) {
        return null;
    }

    @Override
    public final void O0() {
        ((g63) this.a).d.invalidate();
    }

    public boolean Q(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject R() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(up2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        up2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    up2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            up2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            up2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void S(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).W && (view instanceof tg8)) {
            tg8 tg8Var = (tg8) view;
            tg8Var.y.d(tg8Var);
        }
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    public final void U(int i, Object obj, c3a c3aVar) {
        jn2 jn2Var = (jn2) this.a;
        jn2Var.A(i, 3);
        c3aVar.i((p3) obj, jn2Var.a);
        jn2Var.A(i, 4);
    }

    @Override
    public final void a(float f) {
        xi3 xi3Var = (xi3) this.a;
        wi3[] wi3VarArr = xi3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || wi3VarArr[1].getVisibility() == 0) {
            if (xi3Var.r) {
                wi3 wi3Var = wi3VarArr[0];
                wi3Var.setTranslationX((-f) * wi3Var.getMeasuredWidth());
                wi3VarArr[1].setTranslationX(wi3VarArr[0].getMeasuredWidth() - (f * wi3VarArr[0].getMeasuredWidth()));
            } else {
                wi3 wi3Var2 = wi3VarArr[0];
                wi3Var2.setTranslationX(wi3Var2.getMeasuredWidth() * f);
                wi3VarArr[1].setTranslationX((f * wi3VarArr[0].getMeasuredWidth()) - wi3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                wi3 wi3Var3 = wi3VarArr[0];
                wi3VarArr[0] = wi3VarArr[1];
                wi3VarArr[1] = wi3Var3;
                wi3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b() {
        d93 d93Var = (d93) this.a;
        d93Var.F.b();
        IOException iOException = d93Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        xi3 xi3Var = (xi3) this.a;
        wi3[] wi3VarArr = xi3Var.f;
        if (wi3VarArr[0].f == i) {
            return;
        }
        if (i == xi3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        xi3Var.x = z2;
        wi3 wi3Var = wi3VarArr[1];
        wi3Var.f = i;
        wi3Var.setVisibility(0);
        xi3Var.s0(true);
        xi3Var.r = z;
    }

    @Override
    public final boolean c0(int i) {
        tu6 N = ((ChatAttachAlertPhotoLayout) this.a).S.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.Y1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final String c1() {
        return ((zw0) this.a).j0;
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ab7 messageObject;
        ih1 ih1Var = (ih1) this.a;
        HashSet hashSet = ih1Var.r0;
        if ((view instanceof lm1) && (messageObject = ((lm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                ih1Var.b1(true);
                ih1Var.P0();
                ih1Var.F.f();
                return;
            }
        }
        ih1Var.N0(view, f, f2);
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override
    public final boolean i0() {
        return true;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        pyb pybVar = (pyb) ((l01) this.a);
        int i = (int) (cyb.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        cyb.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = pybVar.f.e;
            nf9 nf9Var = (nf9) themeActivity.b.M(themeActivity.g0);
            if (nf9Var != null) {
                ((mvb) nf9Var.a).setText(hi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (cyb.q * 100.0f))));
            }
            cyb.B(true);
        }
    }

    @Override
    public final void m(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override
    public final boolean m2() {
        return false;
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onDismiss() {
        zw0 zw0Var = (zw0) this.a;
        zw0Var.v("scan_qr_popup_closed", null);
        zw0Var.i0 = false;
    }

    @Override
    public final boolean p(float f) {
        return false;
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final void q(boolean z) {
        Runnable runnable = ((vk1) this.a).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        boolean z;
        ndd nddVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = nddVar.d();
        bq bqVar = (bq) this.a;
        Context context = bqVar.e;
        int d3 = nddVar.d();
        ActionBarContextView actionBarContextView = bqVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bqVar.E.getLayoutParams();
            boolean z3 = true;
            if (bqVar.E.isShown()) {
                if (bqVar.m0 == null) {
                    bqVar.m0 = new Rect();
                    bqVar.n0 = new Rect();
                }
                Rect rect = bqVar.m0;
                Rect rect2 = bqVar.n0;
                rect.set(nddVar.b(), nddVar.d(), nddVar.c(), nddVar.a());
                ViewGroup viewGroup = bqVar.K;
                Method method = ntc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = bqVar.K;
                WeakHashMap weakHashMap = rrc.a;
                ndd a = krc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && bqVar.M == null) {
                    View view2 = new View(context);
                    bqVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    bqVar.K.addView(bqVar.M, -1, layoutParams);
                } else {
                    View view3 = bqVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            bqVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = bqVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = bqVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!bqVar.R && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                bqVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = bqVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            nddVar2 = nddVar.f(nddVar.b(), d3, nddVar.c(), nddVar.a());
        } else {
            nddVar2 = nddVar;
        }
        return rrc.i(view, nddVar2);
    }

    @Override
    public final void s(int i) {
        bm.f3(new pe2(this, (byte) 5));
    }

    @Override
    public final boolean t(int i) {
        if (((ChatAttachAlertPhotoLayout) this.a).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        ((ra2) this.a).k0(f);
    }

    @Override
    public final to6 u1() {
        return null;
    }

    @Override
    public final void w(ki3 ki3Var) {
        ((om3) this.a).d5(ki3Var);
    }

    @Override
    public final Paint.FontMetricsInt x() {
        return ((dd1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void r2() {
    }

    public void G(int i) {
    }

    @Override
    public final void L(String str) {
    }

    @Override
    public final void P1(ro7 ro7Var) {
    }

    @Override
    public final void g2(boolean z) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void q1(boolean z) {
    }

    public void y(int i) {
    }

    @Override
    public final void o(float f, float f2) {
    }

    @Override
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void v1(View view, float f, float f2) {
    }

    public xi9(Object obj) {
        this.a = obj;
    }
}
