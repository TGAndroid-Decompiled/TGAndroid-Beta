package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x72 extends ViewGroup {
    public long E;
    public w72 F;
    public v72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final u72 O;
    public int P;
    public final y72 Q;
    public final pm1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    public x72(y72 y72Var, Context context) {
        super(context);
        this.Q = y72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = bm.M(16.0f);
        this.r = bm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new u72(this);
        this.P = 0;
        setWillNotDraw(false);
        pm1 pm1Var = new pm1(y72Var.J, context, true);
        this.a = pm1Var;
        pm1Var.setCustomText(kh6.M0(2131753945, null));
        addView(pm1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.e0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((w72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    hu6 hu6Var = (hu6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(hu6Var)) {
                        Object obj = hashMap.get(hu6Var);
                        this.f.put(obj, hu6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == hu6Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof hu6) && (str = ((hu6) value2).I) != null && hu6Var != null && str.equals(hu6Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        y72 y72Var = this.Q;
        v72 v72Var = y72Var.V;
        PointF pointF = this.L;
        if (v72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!y72Var.W) {
            RectF e = v72Var.e(v72Var.c());
            RectF e2 = y72Var.V.e(1.0f);
            pointF.x = bm.U1((e.width() / 2.0f) + e2.left, y72Var.P - ((y72Var.S - 0.5f) * y72Var.T), this.H);
            pointF.y = bm.U1((e.height() / 2.0f) + y72Var.V.a.a + e2.top, (y72Var.Q - ((y72Var.R - 0.5f) * y72Var.U)) + y72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = v72Var.e(v72Var.c());
            RectF e4 = y72Var.V.e(1.0f);
            pointF.x = bm.U1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = bm.U1((e3.height() / 2.0f) + y72Var.V.a.a + e4.top, this.J, this.H / this.K);
            return pointF;
        }
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((w72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                v72 v72Var = (v72) arrayList2.get(i2);
                vxa vxaVar = v72Var.s;
                if (vxaVar != null) {
                    vxaVar.b(v72Var.O.z);
                    v72Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((hu6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                w72 w72Var = new w72(this);
                w72Var.b(new s72(this.Q, arrayList3), false);
                arrayList.add(w72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        y72 y72Var;
        cv cvVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y72Var.getListTopPadding());
        this.x = (cvVar.getMeasuredHeight() - y72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((w72) arrayList.get(i)).a() + f;
            float f2 = this.w;
            if ((f >= f2 && f <= this.x) || ((a >= f2 && a <= this.x) || (f <= f2 && a >= this.x))) {
                z = true;
            } else {
                z = false;
            }
            zArr[i] = z;
            i++;
            f = a;
        }
        return zArr;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((w72) arrayList.get(i2)).a() + i);
        }
        pm1 pm1Var = this.a;
        if (pm1Var.getMeasuredHeight() <= 0) {
            pm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return pm1Var.getMeasuredHeight() + i;
    }

    public final void f(w72 w72Var, hu6 hu6Var, int i) {
        w72 w72Var2;
        ArrayList arrayList = (ArrayList) w72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), hu6Var);
        if (((ArrayList) w72Var.k.f).size() == 11) {
            hu6 hu6Var2 = (hu6) ((ArrayList) w72Var.k.f).get(10);
            ((ArrayList) w72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(w72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    w72Var2 = null;
                } else {
                    w72Var2 = (w72) arrayList2.get(i2);
                }
                if (w72Var2 == null) {
                    w72 w72Var3 = new w72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(hu6Var2);
                    w72Var3.b(new s72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(w72Var2, hu6Var2, 0);
                }
            }
        }
        w72Var.b(w72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w72 w72Var = (w72) arrayList.get(i2);
            float a = w72Var.a();
            w72Var.a = f;
            w72Var.b = i;
            f += a;
            i += ((ArrayList) w72Var.k.f).size();
        }
    }

    public final void h() {
        y72 y72Var = this.Q;
        ValueAnimator valueAnimator = y72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        y72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        y72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new t72(this, (byte) 0));
        y72Var.a0.addListener(new l91(this, (byte) 19));
        y72Var.a0.setDuration(200L);
        y72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        b72 b72Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = b72Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = q72Var.f;
                    boolean z6 = q72Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    xf8 xf8Var = (xf8) childAt;
                    if (f32Var.Z1 != 0 || f32Var.I0) {
                        xf8Var.getCheckBox().setVisibility(8);
                    }
                    hu6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        if (hashMap2.size() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (S == q72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        xf8Var.e(t0, z2, z3, z4, f32Var.o1);
                        if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
                            xf8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            xf8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.d.m1(1);
        }
    }

    @Override
    public final void invalidate() {
        int e = e();
        f32 f32Var = this.Q.d;
        int d = k10.d(45.0f, f32Var.h0 - f32Var.N0(), e);
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w72 w72Var = (w72) arrayList.get(i);
            if (((ArrayList) w72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) w72Var.k.f).size();
                w72 w72Var2 = (w72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) w72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((hu6) ((ArrayList) w72Var2.k.f).remove(0));
                }
                ((ArrayList) w72Var.k.f).addAll(arrayList2);
                w72Var.b(w72Var.k, true);
                w72Var2.b(w72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cv cvVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        v72 v72Var;
        float f3;
        float f4 = this.n;
        y72 y72Var = this.Q;
        int computeVerticalScrollOffset = y72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y72Var.getListTopPadding());
        this.x = (cvVar.getMeasuredHeight() - y72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            w72 w72Var = (w72) arrayList2.get(i4);
            float a = w72Var.a();
            w72Var.a = f5;
            w72Var.b = i5;
            float f6 = this.w;
            if (f5 < f6 || f5 > this.x) {
                float f7 = f5 + a;
                if ((f7 < f6 || f7 > this.x) && (f5 > f6 || f7 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f5 += f;
                    i5 = ((ArrayList) w72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = w72Var.h;
            int i6 = w72Var.l;
            n97 n97Var = w72Var.x;
            x72 x72Var = w72Var.z;
            arrayList = arrayList2;
            float interpolation = w72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - w72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            y72 y72Var2 = x72Var.Q;
            groupHeightUnit = y72Var2.getGroupHeightUnit();
            float previewScale = y72Var2.getPreviewScale() * bm.U1(w72Var.f, w72Var.d, interpolation) * x72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = y72Var2.getPreviewScale() * bm.U1(w72Var.g, w72Var.e, interpolation) * groupHeightUnit;
            if (n97Var != null) {
                f2 = 2.0f;
                w72Var.p = 0.0f;
                float width = x72Var.getWidth();
                float f8 = i6;
                w72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                w72Var.o = (Math.max(f8, previewScale) + x72Var.getWidth()) / 2.0f;
                w72Var.q = Math.max(i6 << 1, previewScale2);
                w72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                n97Var.setBounds((int) w72Var.n, (int) w72Var.p, (int) w72Var.o, (int) w72Var.q);
                if (w72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (w72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                n97Var.setAlpha((int) (f3 * 255.0f));
                n97Var.d(canvas, w72Var.y, null);
                w72Var.p += f8;
                w72Var.n += f8;
                w72Var.q -= f8;
                w72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            w72Var.r = w72Var.o - w72Var.n;
            w72Var.s = w72Var.q - w72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                v72 v72Var2 = (v72) arrayList3.get(i7);
                if (v72Var2 != null && (((v72Var = y72Var2.V) == null || v72Var.b != v72Var2.b) && v72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = w72Var.w;
            RectF rectF = w72Var.t;
            long j = w72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (w72Var.u == null || w72Var.v != j) {
                    w72Var.v = j;
                    w72Var.u = new dtb(y7b.b1(false, kh6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
                }
                float M = bm.M(28.0f) + w72Var.u.c;
                float M2 = bm.M(32.0f);
                float f9 = w72Var.n;
                float f10 = w72Var.r;
                float f11 = f2;
                float y = nq1.y(f10, M, f11, f9);
                i = size;
                float f12 = w72Var.p;
                i2 = i4;
                float f13 = w72Var.s;
                i3 = i5;
                rectF.set(y, nq1.y(f13, M2, f11, f12), bh4.e(f10, M, f11, f9), bh4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                w72Var.u.c(bm.M(14.0f) + (((w72Var.r / f11) + w72Var.n) - (M / f11)), w72Var.p + (w72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) w72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        pm1 pm1Var = this.a;
        pm1Var.i0(f5, pm1Var.getMeasuredHeight());
        if (pm1Var.Q()) {
            pm1Var.F(canvas, true);
            pm1Var.I(canvas, true);
        }
        pm1Var.draw(canvas);
        canvas.restore();
        if (y72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (y72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pm1 pm1Var = this.a;
        pm1Var.layout(0, 0, pm1Var.getMeasuredWidth(), pm1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            f32 f32Var = this.Q.d;
            this.s = k10.d(45.0f, f32Var.h0 - f32Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
