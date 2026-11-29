package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class x69 extends FrameLayout implements kp7, tqb {
    public static final qy1 m1 = new qy1(Float.class, "transitionProgress", (byte) 3);
    public final v69 A0;
    public boolean B0;
    public float C0;
    public final HashSet D0;
    public float E;
    public final HashSet E0;
    public final float F;
    public boolean F0;
    public final float G;
    public boolean G0;
    public int H;
    public boolean H0;
    public s67 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public ye2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final qo M0;
    public boolean N;
    public final byte N0;
    public boolean O;
    public boolean O0;
    public float P;
    public boolean P0;
    public long Q;
    public Runnable Q0;
    public ValueAnimator R;
    public boolean R0;
    public FrameLayout S;
    public n86 S0;
    public su T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public jm0 X0;
    public jm0 Y0;
    public jm0 Z0;
    public boolean a;
    public final ug2 a0;
    public lm0 a1;
    public final fv b;
    public final da3 b0;
    public om0 b1;
    public final float c;
    public final RectF c0;
    public int c1;
    public final ArrayList d;
    public boolean d0;
    public boolean d1;
    public final ArrayList e;
    public final HashSet e0;
    public boolean e1;
    public final Paint f;
    public final HashSet f0;
    public ye2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public w69 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final wqb l0;
    public LinearGradient l1;
    public l79 m0;
    public final Paint n;
    public int n0;
    public float o0;
    public float p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public boolean s0;
    public long t0;
    public e u0;
    public on8 v0;
    public float w;
    public p63 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public l63 y0;
    public ValueAnimator z0;

    public x69(int i, int i2, wqb wqbVar, Context context, e eVar) {
        super(context);
        boolean z;
        this.a = false;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.w = 1.0f;
        this.x = new RectF();
        this.y = new Path();
        this.E = hm.L(72.0f);
        float L = hm.L(8.0f);
        this.F = L;
        this.G = L / 2.0f;
        this.H = hm.L(36.0f);
        this.U = new ArrayList(20);
        this.V = new ArrayList(10);
        this.W = new ArrayList(20);
        this.c0 = new RectF();
        this.d0 = false;
        this.e0 = new HashSet();
        this.f0 = new HashSet();
        this.g0 = new int[2];
        Rect rect = new Rect();
        this.i0 = rect;
        this.D0 = new HashSet();
        this.E0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.I0 = paint2;
        Paint paint3 = new Paint(1);
        this.J0 = paint3;
        this.M0 = new qo((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(brb.v0(brb.i6, wqbVar));
        paint3.setColor(brb.v0(brb.Ak, wqbVar));
        this.l0 = wqbVar;
        this.K = i2;
        this.u0 = eVar;
        v69 v69Var = new v69(this, context);
        this.A0 = v69Var;
        v69Var.setVisibility(8);
        v69Var.P = false;
        v69Var.c.setVisibility(8);
        addView(v69Var);
        if (rha.c() && rha.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.k0 = z;
        Drawable mutate = context.getDrawable(2131232690).mutate();
        this.j0 = mutate;
        int L2 = hm.L(7.0f);
        rect.bottom = L2;
        rect.right = L2;
        rect.top = L2;
        rect.left = L2;
        asb.x(this, mutate, brb.Ke, null, PorterDuff.Mode.MULTIPLY);
        fv fvVar = new fv((byte) 28, context, this);
        this.b = fvVar;
        fvVar.setClipChildren(false);
        fvVar.setClipToPadding(false);
        ug2 ug2Var = new ug2((ViewGroup) this, (byte) 4);
        this.a0 = ug2Var;
        fvVar.i(new k69(this, (byte) 0));
        fvVar.setLayoutManager(ug2Var);
        fvVar.setOverScrollMode(2);
        da3 da3Var = new da3(this, (byte) 2);
        this.b0 = da3Var;
        fvVar.setAdapter(da3Var);
        fvVar.j(new r69(this));
        fvVar.j(new ur7(this, (byte) 9));
        fvVar.i(new k69(this, (byte) 1));
        fvVar.setOnItemClickListener(new u59(this, (byte) 1));
        fvVar.setOnItemLongClickListener(new jb3(this, i));
        addView(fvVar, dve.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (fvVar.getLayoutParams().height - fvVar.getPaddingTop()) - fvVar.getPaddingBottom();
        v69Var.getLayoutParams().width = paddingTop - hm.L(12.0f);
        v69Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(brb.v0(brb.G8, wqbVar));
        } else {
            paint.setColor(co2.f(0.13f, -16777216, -1));
        }
        iu6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            s67 s67Var = (s67) arrayList.get(i);
            hashSet.clear();
            if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < s67Var.k.reactions.results.size(); i2++) {
                    if (s67Var.k.reactions.results.get(i2).chosen) {
                        l79 d = l79.d(s67Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(d.h) >= 0) {
                            hashSet.add(Long.valueOf(d.h));
                            longSparseArray.put(d.h, d);
                        }
                    }
                }
            }
            int i3 = 0;
            while (i3 < longSparseArray.size()) {
                if (!hashSet.contains(Long.valueOf(longSparseArray.keyAt(i3)))) {
                    longSparseArray.removeAt(i3);
                    i3--;
                }
                i3++;
            }
            i++;
            z = false;
        }
        HashSet hashSet2 = new HashSet();
        for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
            if (longSparseArray.valueAt(i4) != null) {
                hashSet2.add((l79) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        l63 l63Var = this.y0;
        if (l63Var != null) {
            if (!l63Var.r || !z) {
                l63Var.r = true;
                if (!z) {
                    l63Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new g63(l63Var, (byte) 0));
                    ofFloat.addListener(new j63(l63Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.y0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G8));
        hashSet.add(Integer.valueOf(brb.F8));
        hashSet.add(Integer.valueOf(brb.h5));
    }

    public final void b() {
        l63 l63Var = this.y0;
        if (l63Var != null) {
            l63Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        r53 r53Var;
        int i2;
        float height;
        RectF rectF;
        Canvas canvas2;
        float f4;
        float f5;
        float height2;
        if (this.N0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.M;
        RectF rectF2 = this.x;
        if (z) {
            r53Var = r53.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (hm.R1(rectF2.top, getMeasuredHeight(), r53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            r53Var = r53.f;
            canvas.clipRect(0.0f, (hm.R1(f6, 0.0f, r53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), hm.R1(hm.L(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), r53Var.getInterpolation(this.P)));
        }
        if (!nd6.a0 && !this.N) {
            i2 = getWidth() - this.H;
        } else {
            i2 = this.H;
        }
        float f7 = i2 + this.V0;
        if (this.M) {
            height = getPaddingTop() - d();
        } else {
            height = (getHeight() - getPaddingBottom()) + d();
        }
        int L = hm.L(3.0f);
        Drawable drawable = this.j0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f8 = f7 - f;
        float f9 = L;
        float f10 = f9 * f2;
        float f11 = height - f;
        float f12 = f7 + f;
        float f13 = height + f;
        drawable.setBounds((int) (f8 - f10), (int) (f11 - f10), (int) (f12 + f10), (int) (f13 + f10));
        drawable.draw(canvas);
        boolean n = this.h0.n();
        float f14 = height;
        RectF rectF3 = this.c0;
        if (n) {
            rectF3.set(f8, f11, f12, f13);
            this.h0.j(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.Y0 != null) {
                RectF rectF4 = hm.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = hm.Q;
                rectF4.round(rect);
                rect.inset(-hm.L(8.0f), -hm.L(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = nd6.a0;
        float f15 = this.F;
        if (!z2 && !this.N) {
            f5 = (getWidth() - this.H) + f15;
        } else {
            f5 = this.H - f15;
        }
        float f16 = this.V0 + this.W0 + f5;
        boolean z3 = this.M;
        float f17 = this.G;
        if (z3) {
            height2 = (getPaddingTop() - d()) - hm.L(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float R1 = hm.R1(height2, (f17 + f9) - d(), r53Var.getInterpolation(this.P));
        float f18 = (-hm.L(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((R1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + R1 + f18));
        drawable.draw(canvas2);
        if (this.h0.n()) {
            rectF.set(f16 - f3, R1 - f3, f16 + f3, R1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.j(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = hm.P;
            rectF5.set(f16 - f3, R1 - f3, f16 + f3, R1 + f3);
            Rect rect2 = hm.Q;
            rectF5.round(rect2);
            rect2.inset(-hm.L(8.0f), -hm.L(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(f16, R1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(255);
        paint.setAlpha(255);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * hm.L(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.L && getVisibility() != 0 && !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                m(this.I, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == op7.l4) {
            if (this.N0 == 4) {
                invalidate();
                fv fvVar = this.b;
                fvVar.invalidate();
                fvVar.j1();
                for (int i3 = 0; i3 < fvVar.getChildCount(); i3++) {
                    View childAt = fvVar.getChildAt(i3);
                    if (childAt instanceof v69) {
                        v69 v69Var = (v69) childAt;
                        v69Var.a.invalidate();
                        v69Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == op7.v3) {
            m(this.I, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2;
        HashSet hashSet = new HashSet();
        int i = 0;
        byte b = this.N0;
        if (b == 4) {
            Iterator it = this.e0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                l79 l79Var = (l79) it.next();
                if (!hashSet.contains(l79Var)) {
                    hashSet.add(l79Var);
                    arrayList.add(l79Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = iu6.d0(this.K).n;
            while (i < arrayList3.size()) {
                l79 c = l79.c((TLRPC.TL_availableReaction) arrayList3.get(i));
                if (!hashSet.contains(c)) {
                    hashSet.add(c);
                    arrayList.add(c);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
                i++;
            }
        } else if (this.F0 && b != 4) {
            int i3 = this.K;
            if (b == 5) {
                TLRPC.messages_AvailableEffects F0 = ye7.t1(i3).F0();
                if (F0 != null) {
                    while (i < F0.effects.size()) {
                        l79 e = l79.e(F0.effects.get(i));
                        if (!hashSet.contains(e)) {
                            hashSet.add(e);
                            arrayList.add(e);
                        }
                        i++;
                    }
                    return;
                }
                return;
            }
            if (b == 3) {
                arrayList2 = iu6.d0(i3).H1;
            } else {
                arrayList2 = iu6.d0(i3).G1;
            }
            if (b == 3) {
                TLRPC.TL_messages_savedReactionsTags I1 = ye7.t1(this.K).I1(0L, false);
                if (I1 != null) {
                    for (int i4 = 0; i4 < I1.tags.size(); i4++) {
                        l79 d = l79.d(I1.tags.get(i4).reaction);
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    l79 d2 = l79.d((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    l79 d3 = l79.d((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(d3) && (b == 3 || aec.h(this.K).p() || d3.g == 0)) {
                        hashSet.add(d3);
                        arrayList.add(d3);
                    }
                }
            }
            if (b != 3 || aec.h(this.K).p()) {
                ArrayList arrayList4 = iu6.d0(this.K).F1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    l79 d4 = l79.d((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(d4)) {
                        hashSet.add(d4);
                        arrayList.add(d4);
                    }
                }
                ArrayList arrayList5 = iu6.d0(this.K).n;
                while (i < arrayList5.size()) {
                    l79 c2 = l79.c((TLRPC.TL_availableReaction) arrayList5.get(i));
                    if (!hashSet.contains(c2)) {
                        hashSet.add(c2);
                        arrayList.add(c2);
                    }
                    i++;
                }
            }
        } else {
            int i8 = this.K;
            if (b == 3) {
                ArrayList arrayList6 = iu6.d0(i8).H1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    l79 d5 = l79.d((TLRPC.Reaction) arrayList6.get(i));
                    if (!hashSet.contains(d5)) {
                        hashSet.add(d5);
                        arrayList.add(d5);
                        i9++;
                    }
                    if (i9 != 16) {
                        i++;
                    } else {
                        return;
                    }
                }
                return;
            }
            ArrayList arrayList7 = iu6.d0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(l79.c((TLRPC.TL_availableReaction) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            fv fvVar = this.b;
            if (i < fvVar.getChildCount()) {
                View childAt = fvVar.getChildAt(i);
                if (childAt instanceof v69) {
                    ((v69) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public w69 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / hm.L(42.0f), 2.0f, 0.0f);
    }

    public l63 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        l79 l79Var = (l79) hashSet.iterator().next();
        long j = l79Var.g;
        String str = null;
        if (j != 0 && (e = wm.e(this.K, j)) != null) {
            str = s67.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = l79Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<l79> getSelectedReactions() {
        return this.e0;
    }

    public float getTopOffset() {
        if (this.R0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (!n()) {
            return hm.L(16.0f) + bq1.h(itemsCount, 1, hm.L(2.0f), hm.L(36.0f) * itemsCount);
        }
        return (hm.L(36.0f) * itemsCount) - hm.L(4.0f);
    }

    public List<l79> getVisibleReactionsList() {
        return this.U;
    }

    public int getWindowType() {
        byte b = this.N0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        if (this.G0) {
            return 8;
        }
        return 1;
    }

    public View getWindowView() {
        l63 l63Var = this.y0;
        if (l63Var == null) {
            return null;
        }
        return l63Var.c;
    }

    public final void h() {
        int L = hm.L(24.0f);
        float height = getHeight() / 2.0f;
        int w0 = brb.w0(null, brb.G8, false);
        this.c1 = w0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, L, height, w0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - L, height, w0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, l79 l79Var, boolean z) {
        w69 w69Var = this.h0;
        if (w69Var != null) {
            w69Var.a(view, l79Var, z, true);
        }
        if (this.N0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.P0 = true;
        this.n0 = 0;
        this.o0 = 0.0f;
        this.C0 = 0.0f;
        this.m0 = null;
        this.s0 = false;
        j69 j69Var = new j69(this, (byte) 1);
        fv fvVar = this.b;
        hm.d0(fvVar, j69Var);
        this.D0.clear();
        fvVar.invalidate();
        su suVar = this.T;
        if (suVar != null) {
            suVar.invalidate();
        }
        invalidate();
    }

    public final void l(lm0 lm0Var, om0 om0Var) {
        this.a1 = lm0Var;
        this.b1 = om0Var;
        jm0 c = lm0Var.c(this, null, true);
        c.q(om0Var);
        um8.r(c, hm.L(24.0f), 8.0f);
        this.X0 = c;
        jm0 c2 = lm0Var.c(this, null, true);
        c2.q(om0Var);
        um8.r(c2, hm.L(8.0f), 8.0f);
        this.Y0 = c2;
        jm0 c3 = lm0Var.c(this, null, true);
        c3.q(om0Var);
        um8.r(c3, hm.L(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(s67 s67Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = s67Var;
        if (s67Var != null && (message = s67Var.k) != null && (tL_messageReactions2 = message.reactions) != null) {
            ArrayList<TLRPC.ReactionCount> arrayList = tL_messageReactions2.results;
            int size = arrayList.size();
            i = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.ReactionCount reactionCount = arrayList.get(i3);
                i3++;
                if (!(reactionCount.reaction instanceof TLRPC.TL_reactionPaid)) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        byte b = this.N0;
        if (b == 0 && this.I != null && i >= ye7.t1(this.K).P0(s67.B0(this.I.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.J = z2;
        if (b == 0 && this.I != null && de2.V(ye7.t1(this.K).N0(Long.valueOf(-s67.B0(this.I.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.B0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (s67Var != null && s67Var.k3()) {
            chatFull2 = ye7.t1(this.K).O0(-s67Var.Z0());
            if (chatFull2 == null) {
                this.L = -s67Var.Z0();
                ye7.t1(this.K).f3(0, -s67Var.Z0(), true);
                setVisibility(4);
                return;
            }
        } else {
            chatFull2 = chatFull;
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = aec.h(this.K).p();
            e(arrayList2);
        } else if (b == 5) {
            this.F0 = true;
            e(arrayList2);
        } else if (this.J) {
            this.F0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.d0 = true;
                ?? obj = new Object();
                obj.a = true;
                arrayList2.add(obj);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.I.k.reactions.results;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i4);
                i4++;
                arrayList2.add(l79.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.d0 = true;
                ?? obj2 = new Object();
                obj2.a = true;
                arrayList2.add(obj2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat N0 = ye7.t1(this.K).N0(Long.valueOf(chatFull2.id));
                if (N0 != null && !de2.V(N0)) {
                    this.F0 = true;
                } else {
                    this.F0 = false;
                }
                e(arrayList2);
            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i5);
                    i5++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = iu6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(l79.d(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(l79.d(reaction2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.F0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i7))) {
                i7--;
                arrayList2.remove(i7);
            } else {
                hashSet.add((l79) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !aec.h(this.K).p() && ye7.t1(this.K).N3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.G0 = z4;
        if (b == 3 && !aec.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int L = (hm.q.x - hm.L(36.0f)) / hm.L(34.0f);
            if (L > 7) {
                L = 7;
            }
            int i8 = 0;
            if (L < 1) {
                L = 1;
            }
            while (i8 < Math.min(arrayList2.size(), L)) {
                arrayList6.add((l79) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.A0.d(-1, (l79) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((l79) arrayList6.get(i9)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < hm.L(200.0f)) {
            getLayoutParams().width = -2;
        }
        da3 da3Var = this.b0;
        x69 x69Var = (x69) da3Var.e;
        ArrayList arrayList8 = x69Var.e;
        ArrayList arrayList9 = x69Var.U;
        ArrayList arrayList10 = x69Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            l79 l79Var = (l79) arrayList9.get(i10);
            if (l79Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new n69(i2, l79Var));
        }
        if (!x69Var.V.isEmpty() && !ye7.t1(x69Var.K).N3()) {
            arrayList10.add(new n69(1, null));
        }
        if (x69Var.n()) {
            arrayList10.add(new n69(2, null));
        }
        if (z) {
            da3Var.E(arrayList8, arrayList10);
        } else {
            da3Var.f();
        }
        if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i11 = 0; i11 < s67Var.k.reactions.results.size(); i11++) {
                if (s67Var.k.reactions.results.get(i11).chosen) {
                    this.e0.add(l79.d(s67Var.k.reactions.results.get(i11).reaction));
                }
            }
        }
    }

    public final boolean n() {
        if (!this.F0 && !this.G0) {
            return false;
        }
        return true;
    }

    public final void o() {
        if (this.y0 != null) {
            return;
        }
        l63 l63Var = new l63(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = l63Var;
        lm0 lm0Var = this.a1;
        boolean z = true;
        if (lm0Var != null) {
            om0 om0Var = this.b1;
            x2a x2aVar = l63Var.m.g0;
            x2aVar.y = true;
            x2aVar.setBackground(null);
            x2aVar.updateColors();
            x2aVar.invalidate();
            jm0 c = lm0Var.c(l63Var.a, null, true);
            c.q(om0Var);
            um8.r(c, hm.L(12.0f), 8.0f);
            l63Var.A = c;
        }
        l63 l63Var2 = this.y0;
        w69 w69Var = this.h0;
        if (w69Var != null && !w69Var.b()) {
            z = false;
        }
        l63Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new aj8(this, (byte) 26);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
        op7.f(this.K).b(this, op7.T);
        if (this.N0 == 5) {
            op7.f(this.K).b(this, op7.v3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        op7.f(this.K).n(this, op7.T);
        if (this.N0 == 5) {
            op7.f(this.K).n(this, op7.v3);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.L0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.M0.d();
        boolean j = rha.j();
        qy1 qy1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new xy7(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                fv fvVar = this.b;
                if (i >= fvVar.getChildCount()) {
                    break;
                }
                if (fvVar.getChildAt(i) instanceof v69) {
                    ((v69) fvVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(ye2 ye2Var) {
        this.f1 = ye2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        ye2 ye2Var = this.f1;
        if (ye2Var != null) {
            ye2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        p63 p63Var = this.w0;
        if (z) {
            int L = hm.L(28.0f);
            int i = brb.i6;
            asb.R(p63Var, brb.h0(L, 0, co2.p(brb.w0(null, i, false), 40)), null, asb.g(i, 40), null);
            return;
        }
        p63Var.setBackground(null);
    }

    public void setDelegate(w69 w69Var) {
        this.h0 = w69Var;
    }

    public void setFlippedVertically(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.u0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.R0 = true;
        if (this.S0 == null) {
            Context context = getContext();
            wqb wqbVar = this.l0;
            n86 n86Var = new n86(context, wqbVar);
            this.S0 = n86Var;
            n86Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b != 1 && b != 2 && b != 4) {
                asb.X(this.S0, brb.z6, wqbVar);
            } else {
                asb.X(this.S0, brb.G6, wqbVar);
                this.S0.setAlpha(0.5f);
            }
            this.S0.setGravity(1);
            addView(this.S0, dve.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = hm.L(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = hm.L(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.W0 = f;
    }

    public void setMirrorX(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.Q0 = runnable;
    }

    public void setParentLayout(ye2 ye2Var) {
        this.K0 = ye2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            l79 b = l79.b(str);
            hashSet.add(b);
            this.f0.add(b);
        }
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSelectedReaction(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<s67> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            s67 s67Var = arrayList.get(i);
            if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < s67Var.k.reactions.results.size(); i2++) {
                    if (s67Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(l79.d(s67Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<s67> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    fv fvVar = this.b;
                    if (i >= fvVar.getChildCount()) {
                        break;
                    }
                    if (fvVar.getChildAt(i) instanceof v69) {
                        v69 v69Var = (v69) fvVar.getChildAt(i);
                        boolean z2 = v69Var.r;
                        u69 u69Var = v69Var.b;
                        if (z2 && (u69Var.getImageReceiver().y() != null || u69Var.getImageReceiver().m() != null)) {
                            u69Var.setVisibility(0);
                            v69Var.a.setVisibility(4);
                            if (v69Var.s) {
                                v69Var.w = true;
                            }
                        }
                        v69Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(l79.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ye2 ye2Var = this.K0;
        if (ye2Var != null) {
            ye2Var.setReactionsTransitionProgress((this.L0 && rha.j()) ? 1.0f : 1.0f);
        }
        invalidate();
    }

    @Override
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.N0;
                if (b != 2 && b != 4 && paint.getColor() != (v0 = brb.v0(brb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(v0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        on8 on8Var = this.v0;
        if (on8Var != null) {
            on8Var.setColor(co2.f(0.7f, brb.w0(null, brb.F8, false), brb.w0(null, brb.h5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.c1 != brb.w0(null, brb.G8, false)) {
            h();
        }
    }

    public void j() {
    }
}
