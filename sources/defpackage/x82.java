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
public final class x82 extends ViewGroup {
    public long H;
    public w82 I;
    public v82 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final u82 R;
    public int S;
    public final y82 T;
    public final hn1 a;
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

    public x82(y82 y82Var, Context context) {
        super(context);
        this.T = y82Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = cm.M(16.0f);
        this.r = cm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new u82(this);
        this.S = 0;
        setWillNotDraw(false);
        hn1 hn1Var = new hn1(y82Var.M, context, true);
        this.a = hn1Var;
        hn1Var.setCustomText(on6.M0(2131753945, null));
        addView(hn1Var);
    }

    public final void a() {
        String str;
        this.d = this.T.h0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((w82) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    p07 p07Var = (p07) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(p07Var)) {
                        Object obj = hashMap.get(p07Var);
                        this.f.put(obj, p07Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == p07Var) {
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
                                        if ((value2 instanceof p07) && (str = ((p07) value2).I) != null && p07Var != null && str.equals(p07Var.I)) {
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
        y82 y82Var = this.T;
        v82 v82Var = y82Var.b0;
        PointF pointF = this.O;
        if (v82Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!y82Var.c0) {
            RectF e = v82Var.e(v82Var.c());
            RectF e2 = y82Var.b0.e(1.0f);
            pointF.x = cm.U1((e.width() / 2.0f) + e2.left, y82Var.S - ((y82Var.V - 0.5f) * y82Var.W), this.K);
            pointF.y = cm.U1((e.height() / 2.0f) + y82Var.b0.a.a + e2.top, (y82Var.T - ((y82Var.U - 0.5f) * y82Var.a0)) + y82Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = v82Var.e(v82Var.c());
            RectF e4 = y82Var.b0.e(1.0f);
            pointF.x = cm.U1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = cm.U1((e3.height() / 2.0f) + y82Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
            ArrayList arrayList2 = ((w82) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                v82 v82Var = (v82) arrayList2.get(i2);
                a7b a7bVar = v82Var.s;
                if (a7bVar != null) {
                    a7bVar.b(v82Var.O.z);
                    v82Var.s = null;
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
            arrayList3.add((p07) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                w82 w82Var = new w82(this);
                w82Var.b(new s82(this.T, arrayList3), false);
                arrayList.add(w82Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        y82 y82Var;
        ev evVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y82Var.getListTopPadding());
        this.x = (evVar.getMeasuredHeight() - y82Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((w82) arrayList.get(i)).a() + f;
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
            i = (int) (((w82) arrayList.get(i2)).a() + i);
        }
        hn1 hn1Var = this.a;
        if (hn1Var.getMeasuredHeight() <= 0) {
            hn1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return hn1Var.getMeasuredHeight() + i;
    }

    public final void f(w82 w82Var, p07 p07Var, int i) {
        w82 w82Var2;
        ArrayList arrayList = (ArrayList) w82Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), p07Var);
        if (((ArrayList) w82Var.k.f).size() == 11) {
            p07 p07Var2 = (p07) ((ArrayList) w82Var.k.f).get(10);
            ((ArrayList) w82Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(w82Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    w82Var2 = null;
                } else {
                    w82Var2 = (w82) arrayList2.get(i2);
                }
                if (w82Var2 == null) {
                    w82 w82Var3 = new w82(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(p07Var2);
                    w82Var3.b(new s82(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(w82Var2, p07Var2, 0);
                }
            }
        }
        w82Var.b(w82Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w82 w82Var = (w82) arrayList.get(i2);
            float a = w82Var.a();
            w82Var.a = f;
            w82Var.b = i;
            f += a;
            i += ((ArrayList) w82Var.k.f).size();
        }
    }

    public final void h() {
        y82 y82Var = this.T;
        ValueAnimator valueAnimator = y82Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        y82Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        y82Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new t82(this, (byte) 0));
        y82Var.d0.addListener(new fa1(this, (byte) 20));
        y82Var.d0.setDuration(200L);
        y82Var.d0.start();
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
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = a82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = q82Var.f;
                    boolean z6 = q82Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    mn8 mn8Var = (mn8) childAt;
                    if (d42Var.c2 != 0 || d42Var.L0) {
                        mn8Var.getCheckBox().setVisibility(8);
                    }
                    p07 w0 = chatAttachAlertPhotoLayout.w0(U);
                    if (w0 != null) {
                        int i2 = w0.C;
                        if (hashMap2.size() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (U == q82Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        mn8Var.h(w0, z2, z3, z4, d42Var.r1);
                        if ((d42Var.n1 instanceof zw1) && d42Var.a3) {
                            mn8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            mn8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.T.d.m1(1);
        }
    }

    @Override
    public final void invalidate() {
        int e = e();
        d42 d42Var = this.T.d;
        int d = y40.d(45.0f, d42Var.k0 - d42Var.N0(), e);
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
            w82 w82Var = (w82) arrayList.get(i);
            if (((ArrayList) w82Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) w82Var.k.f).size();
                w82 w82Var2 = (w82) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) w82Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((p07) ((ArrayList) w82Var2.k.f).remove(0));
                }
                ((ArrayList) w82Var.k.f).addAll(arrayList2);
                w82Var.b(w82Var.k, true);
                w82Var2.b(w82Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ev evVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        v82 v82Var;
        float f3;
        float f4 = this.n;
        y82 y82Var = this.T;
        int computeVerticalScrollOffset = y82Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y82Var.getListTopPadding());
        this.x = (evVar.getMeasuredHeight() - y82Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            w82 w82Var = (w82) arrayList2.get(i4);
            float a = w82Var.a();
            w82Var.a = f5;
            w82Var.b = i5;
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
                    i5 = ((ArrayList) w82Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = w82Var.h;
            int i6 = w82Var.l;
            sf7 sf7Var = w82Var.x;
            x82 x82Var = w82Var.z;
            arrayList = arrayList2;
            float interpolation = w82Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - w82Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            y82 y82Var2 = x82Var.T;
            groupHeightUnit = y82Var2.getGroupHeightUnit();
            float previewScale = y82Var2.getPreviewScale() * cm.U1(w82Var.f, w82Var.d, interpolation) * x82Var.getWidth();
            boolean z2 = z;
            float previewScale2 = y82Var2.getPreviewScale() * cm.U1(w82Var.g, w82Var.e, interpolation) * groupHeightUnit;
            if (sf7Var != null) {
                f2 = 2.0f;
                w82Var.p = 0.0f;
                float width = x82Var.getWidth();
                float f8 = i6;
                w82Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                w82Var.o = (Math.max(f8, previewScale) + x82Var.getWidth()) / 2.0f;
                w82Var.q = Math.max(i6 << 1, previewScale2);
                w82Var.x.q(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                sf7Var.setBounds((int) w82Var.n, (int) w82Var.p, (int) w82Var.o, (int) w82Var.q);
                if (w82Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (w82Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                sf7Var.setAlpha((int) (f3 * 255.0f));
                sf7Var.e(canvas, w82Var.y, null);
                w82Var.p += f8;
                w82Var.n += f8;
                w82Var.q -= f8;
                w82Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            w82Var.r = w82Var.o - w82Var.n;
            w82Var.s = w82Var.q - w82Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                v82 v82Var2 = (v82) arrayList3.get(i7);
                if (v82Var2 != null && (((v82Var = y82Var2.b0) == null || v82Var.b != v82Var2.b) && v82Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = w82Var.w;
            RectF rectF = w82Var.t;
            long j = w82Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (w82Var.u == null || w82Var.v != j) {
                    w82Var.v = j;
                    w82Var.u = new y2c(fhb.j1(false, on6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cm.o());
                }
                float M = cm.M(28.0f) + w82Var.u.c;
                float M2 = cm.M(32.0f);
                float f9 = w82Var.n;
                float f10 = w82Var.r;
                float f11 = f2;
                float x = fr1.x(f10, M, f11, f9);
                i = size;
                float f12 = w82Var.p;
                i2 = i4;
                float f13 = w82Var.s;
                i3 = i5;
                rectF.set(x, fr1.x(f13, M2, f11, f12), nk4.x(f10, M, f11, f9), nk4.x(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                w82Var.u.c(cm.M(14.0f) + (((w82Var.r / f11) + w82Var.n) - (M / f11)), w82Var.p + (w82Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) w82Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        hn1 hn1Var = this.a;
        hn1Var.g0(f5, hn1Var.getMeasuredHeight());
        if (hn1Var.V()) {
            hn1Var.D(canvas, true);
            hn1Var.K(canvas, true);
        }
        hn1Var.draw(canvas);
        canvas.restore();
        if (y82Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (y82Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hn1 hn1Var = this.a;
        hn1Var.layout(0, 0, hn1Var.getMeasuredWidth(), hn1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            d42 d42Var = this.T.d;
            this.s = y40.d(45.0f, d42Var.k0 - d42Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x82.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
