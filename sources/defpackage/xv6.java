package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;
public class xv6 implements s78, ps, xj6, id1, uga, bf7, do9, h3b, o36, sp9, xje, np4, SuccessContinuation, cv4, w68, u1b, u9 {
    public static xv6 c;
    public Object a;
    public static final Object b = new Object();
    public static final kzg d = new kzg((byte) 1);

    public xv6(byte b2) {
        y5h y5hVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.a = new w4(this);
                    return;
                } else {
                    this.a = new w4(this);
                    return;
                }
            case 26:
                this.a = new fv6();
                return;
            default:
                try {
                    y5hVar = (y5h) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    y5hVar = d;
                }
                y5h[] y5hVarArr = {kzg.b, y5hVar};
                ?? obj = new Object();
                obj.a = y5hVarArr;
                Charset charset = a0h.a;
                this.a = obj;
                return;
        }
    }

    public static xv6 G() {
        xv6 xv6Var;
        synchronized (b) {
            xv6Var = c;
            if (xv6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                ?? obj = new Object();
                Handler handler = new Handler(looper);
                Looper.getMainLooper();
                obj.a = handler;
                c = obj;
                xv6Var = obj;
            }
        }
        return xv6Var;
    }

    public static Task K(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        kuf.a(1, new z15(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A() {
        ((df0) this.a).a.invalidate();
    }

    @Override
    public final boolean B(int i) {
        t17 N = ((ChatAttachAlertPhotoLayout) this.a).V.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    public v4 D(int i) {
        return null;
    }

    @Override
    public final void D0(int i, int i2, CharSequence charSequence, boolean z) {
        he1 he1Var = ((ne1) this.a).f;
        if (he1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(he1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                p24.l(spannableStringBuilder, he1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            he1Var.setText(spannableStringBuilder);
            he1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        boolean z;
        w9f w9fVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = w9fVar.d();
        ar arVar = (ar) this.a;
        Context context = arVar.e;
        int d3 = w9fVar.d();
        ActionBarContextView actionBarContextView = arVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) arVar.H.getLayoutParams();
            boolean z3 = true;
            if (arVar.H.isShown()) {
                if (arVar.p0 == null) {
                    arVar.p0 = new Rect();
                    arVar.q0 = new Rect();
                }
                Rect rect = arVar.p0;
                Rect rect2 = arVar.q0;
                rect.set(w9fVar.b(), w9fVar.d(), w9fVar.c(), w9fVar.a());
                ViewGroup viewGroup = arVar.N;
                Method method = ppe.a;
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
                ViewGroup viewGroup2 = arVar.N;
                WeakHashMap weakHashMap = sne.a;
                w9f a = lne.a(viewGroup2);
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
                if (i2 > 0 && arVar.P == null) {
                    View view2 = new View(context);
                    arVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    arVar.N.addView(arVar.P, -1, layoutParams);
                } else {
                    View view3 = arVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            arVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = arVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = arVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!arVar.U && z3) {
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
                arVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = arVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            w9fVar2 = w9fVar.f(w9fVar.b(), d3, w9fVar.c(), w9fVar.a());
        } else {
            w9fVar2 = w9fVar;
        }
        return sne.i(view, w9fVar2);
    }

    public v4 E(int i) {
        return null;
    }

    public final SparseIntArray F(long j) {
        return (SparseIntArray) ((fv6) this.a).f(j);
    }

    public final StringBuilder H() {
        x1 x1Var = (x1) this.a;
        if (x1Var instanceof qe8) {
            StringBuilder sb = ((qe8) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public boolean I(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject J() {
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
                        jSONObject = new JSONObject(tr2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        tr2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    tr2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            tr2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            tr2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void V0(Object obj) {
        fg6 fg6Var = (fg6) obj;
        am3 am3Var = (am3) this.a;
        if (fg6Var != null && am3Var.v0) {
            ar4.f(am3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final Paint.FontMetricsInt W() {
        return ((ne1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final String Y() {
        return ((hy0) this.a).m0;
    }

    @Override
    public final boolean b(gp4 gp4Var) {
        return false;
    }

    @Override
    public final float b0() {
        return w50.d(9.66f, wi0.h(((jm1) this.a).X0), 0);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        vh7 messageObject;
        ui1 ui1Var = (ui1) this.a;
        HashSet hashSet = ui1Var.u0;
        if ((view instanceof zn1) && (messageObject = ((zn1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                ui1Var.i1(true);
                ui1Var.W0();
                ui1Var.I.f();
                return;
            }
        }
        ui1Var.U0(view, f, f2);
    }

    @Override
    public final void e(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override
    public final Object f(dv4 dv4Var, p13 p13Var) {
        Object f = ((ti4) this.a).f(new wc3(dv4Var, (byte) 0), p13Var);
        if (f == l23.a) {
            return f;
        }
        return rde.a;
    }

    @Override
    public final int f0() {
        jm1 jm1Var = (jm1) this.a;
        return jm1Var.Y0 + jm1Var.Z0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final boolean i(float f) {
        return false;
    }

    @Override
    public final void invalidate() {
        ((wf2) ((nf2) this.a).b).invalidate();
    }

    @Override
    public final void j(Object obj) {
        int i;
        Map map = (Map) obj;
        bz4 bz4Var = (bz4) this.a;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        xy4 xy4Var = (xy4) bz4Var.F.pollFirst();
        if (xy4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = xy4Var.a;
        if (bz4Var.c.q(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final boolean m(int i) {
        if (((ChatAttachAlertPhotoLayout) this.a).V.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(boolean z, float f) {
        bsd bsdVar = (bsd) ((v11) this.a);
        int i = (int) (ord.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        ord.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = bsdVar.f.e;
            yn9 yn9Var = (yn9) themeActivity.b.N(themeActivity.j0);
            if (yn9Var != null) {
                ((xod) yn9Var.a).setText(qo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ord.q * 100.0f))));
            }
            ord.B(true);
        }
    }

    @Override
    public final void onDismiss() {
        hy0 hy0Var = (hy0) this.a;
        hy0Var.v("scan_qr_popup_closed", null);
        hy0Var.l0 = false;
    }

    @Override
    public final void p(vh7 vh7Var) {
        it2 it2Var = (it2) this.a;
        it2Var.s1.presentFragment(kfa.M(it2Var.a, vh7Var));
        it2Var.dismiss();
    }

    @Override
    public final void r(boolean z) {
        Runnable runnable = ((jm1) this.a).V0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void t(String str) {
        hy0 hy0Var = (hy0) this.a;
        try {
            hy0Var.T = System.currentTimeMillis();
            hy0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        xta xtaVar = (xta) obj;
        n33 n33Var = ((l33) this.a).e;
        if (xtaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        i33 i33Var = n33.r;
        return Tasks.whenAll(n33Var.h(), n33Var.m.h((y43) n33Var.e.b, null));
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).c0 && (view instanceof uo8)) {
            uo8 uo8Var = (uo8) view;
            uo8Var.y.c(uo8Var);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void C0(xv7 xv7Var) {
    }

    @Override
    public final void L0(String str) {
    }

    @Override
    public final void g(boolean z) {
    }

    public void s(int i) {
    }

    public void y(int i) {
    }

    @Override
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void l(vh7 vh7Var, View view, int i) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public xv6(Object obj) {
        this.a = obj;
    }
}
