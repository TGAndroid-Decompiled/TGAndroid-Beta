package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ThemeActivity;
public class wj6 implements it7, qq, xs7, e1a, ma1, c37, a99, fna, as5, gj, p69, SuccessContinuation, w3a, pb6, qg4 {
    public static wj6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final eve e = new eve((byte) 1);

    public wj6(byte b) {
        r1f r1fVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 24:
                this.b = new y2b(fbc.b);
                return;
            default:
                try {
                    r1fVar = (r1f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    r1fVar = e;
                }
                r1f[] r1fVarArr = {eve.b, r1fVar};
                ?? obj = new Object();
                obj.a = r1fVarArr;
                Charset charset = uve.a;
                this.b = obj;
                return;
        }
    }

    public static wj6 A(int i) {
        boolean z;
        Point point = gl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new wj6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new wj6(i2, i3, new int[]{i3, i2});
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new wj6(i2, i3, new int[0]);
        }
        return new wj6(i3, i2, new int[0]);
    }

    public static Task G(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        mqb.c(1, new ftd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    public static wj6 v() {
        wj6 wj6Var;
        synchronized (c) {
            wj6Var = d;
            if (wj6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                wj6 wj6Var2 = new wj6(handlerThread.getLooper());
                d = wj6Var2;
                wj6Var = wj6Var2;
            }
        }
        return wj6Var;
    }

    @Override
    public final boolean B(String str, fa1 fa1Var) {
        return false;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    public boolean E(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject F() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(sn2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        sn2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    sn2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            sn2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            sn2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public final void H(defpackage.w2b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj6.H(w2b):void");
    }

    @Override
    public final void H0(int i, int i2, CharSequence charSequence, boolean z) {
        mb1 mb1Var = ((sb1) this.b).f;
        if (mb1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mb1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yv3.l(spannableStringBuilder, mb1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            mb1Var.setText(spannableStringBuilder);
            mb1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final String I() {
        return ((rv0) this.b).j0;
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        g08 g08Var = (g08) sb6Var;
        r63 r63Var = (r63) this.b;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        if (i != 0) {
            p4b p4bVar = g08Var.d;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        r63Var.r.v(new nb6(mb6Var), g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        boolean z;
        i5d i5dVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = i5dVar.d();
        bp bpVar = (bp) this.b;
        Context context = bpVar.e;
        int d3 = i5dVar.d();
        ActionBarContextView actionBarContextView = bpVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bpVar.E.getLayoutParams();
            boolean z3 = true;
            if (bpVar.E.isShown()) {
                if (bpVar.m0 == null) {
                    bpVar.m0 = new Rect();
                    bpVar.n0 = new Rect();
                }
                Rect rect = bpVar.m0;
                Rect rect2 = bpVar.n0;
                rect.set(i5dVar.b(), i5dVar.d(), i5dVar.c(), i5dVar.a());
                ViewGroup viewGroup = bpVar.K;
                Method method = wlc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = bpVar.K;
                WeakHashMap weakHashMap = zjc.a;
                i5d a = sjc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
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
                if (i2 > 0 && bpVar.M == null) {
                    View view2 = new View(context);
                    bpVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    bpVar.K.addView(bpVar.M, -1, layoutParams);
                } else {
                    View view3 = bpVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            bpVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = bpVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = bpVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!bpVar.R && z3) {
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
                bpVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = bpVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            i5dVar2 = i5dVar.f(i5dVar.b(), d3, i5dVar.c(), i5dVar.a());
        } else {
            i5dVar2 = i5dVar;
        }
        return zjc.i(view, i5dVar2);
    }

    @Override
    public final void S0(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                CharSequence charSequence = (CharSequence) obj;
                bj0 bj0Var = (bj0) obj2;
                if (charSequence != null) {
                    if (bj0Var.S()) {
                        bj0Var.X(charSequence);
                    }
                    mj0 mj0Var = bj0Var.m0;
                    al7 al7Var = mj0Var.q;
                    if (al7Var == null) {
                        al7Var = new al7();
                        mj0Var.q = al7Var;
                    }
                    mj0.f(al7Var, null);
                    return;
                }
                return;
            default:
                cg3 cg3Var = (cg3) obj2;
                if (((k46) obj) != null && cg3Var.s0) {
                    uj4.i(cg3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        fe2 fe2Var = (fe2) this.b;
        fe2Var.a.vb(null, fe2Var.e, fe2Var.b, view, 0.0f, 0.0f, e79Var, false, z, z2, false);
        gl.d3(new ee2(this, (byte) 0));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        qb6 qb6Var;
        ad6 ad6Var;
        g08 g08Var = (g08) sb6Var;
        r63 r63Var = (r63) this.b;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        dd ddVar = new dd(iOException, i, (byte) 8);
        synchronized (r63Var.u) {
            size = r63Var.B.size();
            mp5 listIterator = r63Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) r63Var.A.get(((ad6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        kb6 kb6Var = new kb6(false, size, i2, 1, 0);
        r63Var.n.getClass();
        lb6 u3 = w9f.u3(kb6Var, ddVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = g08Var.b.a;
            synchronized (r63Var.u) {
                mp5 listIterator2 = r63Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        ad6Var = (ad6) listIterator2.next();
                        if (uri.equals(ad6Var.a)) {
                            break;
                        }
                    } else {
                        ad6Var = null;
                        break;
                    }
                }
                if (ad6Var != null) {
                    r63Var.A.put(ad6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (ad6Var != null) {
                r63Var.I.postDelayed(r63Var.w, 0L);
                r63Var.r.s(nb6Var, g08Var.c, iOException, true);
                r63Var.n.getClass();
                return vy6.y;
            }
        }
        r63Var.n.getClass();
        long w3 = w9f.w3(ddVar);
        if (w3 == -9223372036854775807L) {
            qb6Var = vy6.E;
        } else {
            qb6Var = new qb6(0, w3);
        }
        boolean a = qb6Var.a();
        r63Var.r.s(nb6Var, g08Var.c, iOException, !a);
        if (!a) {
            r63Var.n.getClass();
        }
        return qb6Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        y57 messageObject;
        yf1 yf1Var = (yf1) this.b;
        HashSet hashSet = yf1Var.r0;
        if ((view instanceof fl1) && (messageObject = ((fl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                yf1Var.Z0(true);
                yf1Var.N0();
                yf1Var.F.f();
                return;
            }
        }
        yf1Var.L0(view, f, f2);
    }

    @Override
    public final ByteBuffer e() {
        tp6 tp6Var = (tp6) this.b;
        tp6Var.p.c();
        return (ByteBuffer) tp6Var.p.f;
    }

    @Override
    public final float e0() {
        return b00.d(9.66f, eg0.f(((kj1) this.b).U0), 0);
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        ((r63) this.b).x((g08) sb6Var, j, j2);
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        int size;
        long j3;
        g08 g08Var = (g08) sb6Var;
        r63 r63Var = (r63) this.b;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        r63Var.n.getClass();
        r63Var.r.p(nb6Var, g08Var.c);
        i63 i63Var = (i63) g08Var.f;
        i63 i63Var2 = r63Var.J;
        if (i63Var2 == null) {
            size = 0;
        } else {
            size = i63Var2.l.size();
        }
        long j4 = i63Var.b(0).b;
        int i = 0;
        while (i < size && r63Var.J.b(i).b < j4) {
            i++;
        }
        if (i63Var.d) {
            if (size - i > i63Var.l.size()) {
                bid.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = r63Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && i63Var.h * 1000 <= j5) {
                    bid.f("DashMediaSource", "Loaded stale dynamic manifest: " + i63Var.h + ", " + r63Var.P);
                } else {
                    r63Var.O = 0;
                }
            }
            int i2 = r63Var.O;
            r63Var.O = i2 + 1;
            if (i2 < r63Var.n.v3(g08Var.c)) {
                r63Var.I.postDelayed(r63Var.w, Math.min((r63Var.O - 1) * 1000, 5000));
                return;
            }
            r63Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        r63Var.J = i63Var;
        r63Var.K &= i63Var.d;
        r63Var.L = j - j2;
        r63Var.M = j;
        r63Var.Q += i;
        Uri uri = g08Var.b.a;
        synchronized (r63Var.u) {
            mp5 listIterator = r63Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((ad6) listIterator.next()).a)) {
                    if (!i63Var.m.isEmpty()) {
                        r63Var.B = i63Var.m;
                    } else {
                        r63Var.B = op5.u(new ad6(wyd.a(g08Var.d.c)));
                    }
                }
            }
        }
        i63 i63Var3 = r63Var.J;
        if (i63Var3.d && r63Var.N == j3) {
            j5 j5Var = i63Var3.i;
            if (j5Var != null) {
                String str = j5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                r63Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                r63Var.w();
                                return;
                            }
                        }
                        r63Var.A(j5Var, new rlf((byte) 16));
                        return;
                    }
                    r63Var.A(j5Var, new Object());
                    return;
                }
                try {
                    r63Var.N = xec.W(j5Var.c) - r63Var.M;
                    r63Var.z(true);
                    return;
                } catch (e08 e2) {
                    r63Var.y(e2);
                    return;
                }
            }
            r63Var.w();
            return;
        }
        r63Var.z(true);
    }

    @Override
    public final float getBlurAngle() {
        return ((tp6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((tp6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((tp6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((tp6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((tp6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                return null;
            default:
                return " ";
        }
    }

    @Override
    public final float getContrastValue() {
        return b00.B(((tp6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((tp6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((tp6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((tp6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((tp6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return b00.z(((tp6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((tp6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return b00.z(((tp6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return b00.B(((tp6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((tp6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((tp6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((tp6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((tp6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((tp6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((tp6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((tp6) this.b).e / 100.0f;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final int j0() {
        kj1 kj1Var = (kj1) this.b;
        return kj1Var.V0 + kj1Var.W0;
    }

    @Override
    public final boolean l() {
        return !((tp6) this.b).p.o();
    }

    public v4 m(int i) {
        return null;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yk0.n1 = f;
                jpa jpaVar = ((yk0) obj).l1;
                jpaVar.L();
                jpaVar.M();
                return;
            default:
                crb crbVar = (crb) ((dz0) obj);
                int i = (int) (pqb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                pqb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = crbVar.f.e;
                    v89 v89Var = (v89) themeActivity.b.L(themeActivity.g0);
                    if (v89Var != null) {
                        ((xnb) v89Var.a).setText(sc6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (pqb.q * 100.0f))));
                    }
                    pqb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDismiss() {
        rv0 rv0Var = (rv0) this.b;
        rv0Var.v("scan_qr_popup_closed", null);
        rv0Var.i0 = false;
    }

    public v4 p(int i) {
        return null;
    }

    @Override
    public final void q(String str) {
        rv0 rv0Var = (rv0) this.b;
        try {
            rv0Var.Q = System.currentTimeMillis();
            rv0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            yc4.g(e2, true);
        }
    }

    public final w2b r() {
        Object objectVolatile = ex.a.getObjectVolatile((y2b) this.b, y2b.e);
        if (objectVolatile == pid.a) {
            objectVolatile = null;
        }
        return (w2b) objectVolatile;
    }

    @Override
    public final void t(boolean z) {
        Runnable runnable = ((kj1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final Task then(Object obj) {
        uda udaVar = (uda) obj;
        uy6 uy6Var = (uy6) this.b;
        if (udaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        hz2 hz2Var = (hz2) uy6Var.c;
        bz2 bz2Var = hz2.r;
        hz2Var.h();
        hz2Var.m.h((r03) hz2Var.e.b, null);
        hz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final Paint.FontMetricsInt w() {
        return ((sb1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 10:
                ((yk0) this.b).l1.M();
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        b82 b82Var = (b82) this.b;
        b82Var.L(z, i, i2, 0L, false);
        x77 x77Var = b82Var.P;
        if (x77Var != null) {
            x77Var.g();
            b82Var.P = null;
        }
    }

    public final StringBuilder z() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof yz7) {
            StringBuilder sb = ((yz7) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    private final void D() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void T0(String str) {
    }

    public void g(int i) {
    }

    public void h(int i) {
    }

    @Override
    public final void p0(oj7 oj7Var) {
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }

    public wj6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public wj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wj6(ce4 ce4Var) {
        this.a = (byte) 13;
        this.b = new File((File) ce4Var.c, "com.crashlytics.settings.json");
    }

    public wj6(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public wj6(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        ls5[] ls5VarArr = new ls5[(iArr.length / 2) + 1];
        this.b = ls5VarArr;
        ls5 ls5Var = new ls5(i, i2);
        int i3 = 0;
        ls5VarArr[0] = ls5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ls5[]) this.b)[i4] = new ls5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public wj6(EditText editText) {
        this.a = (byte) 28;
        this.b = new th2(editText);
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
