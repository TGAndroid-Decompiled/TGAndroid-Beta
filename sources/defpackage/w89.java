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
public class w89 extends FrameLayout implements gr7, ssb {
    public static final ey1 m1 = new ey1(Float.class, "transitionProgress", (byte) 3);
    public final u89 A0;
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
    public z77 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public ve2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final on M0;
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
    public t96 S0;
    public rt T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public ul0 X0;
    public ul0 Y0;
    public ul0 Z0;
    public boolean a;
    public final rg2 a0;
    public wl0 a1;
    public final eu b;
    public final ba3 b0;
    public zl0 b1;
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
    public ve2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public v89 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final vsb l0;
    public LinearGradient l1;
    public k99 m0;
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
    public pp8 v0;
    public float w;
    public o63 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public k63 y0;
    public ValueAnimator z0;

    public w89(int i, int i2, vsb vsbVar, Context context, e eVar) {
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
        this.E = gl.M(72.0f);
        float M = gl.M(8.0f);
        this.F = M;
        this.G = M / 2.0f;
        this.H = gl.M(36.0f);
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
        this.M0 = new on((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(zsb.v0(zsb.i6, vsbVar));
        paint3.setColor(zsb.v0(zsb.Ak, vsbVar));
        this.l0 = vsbVar;
        this.K = i2;
        this.u0 = eVar;
        u89 u89Var = new u89(this, context);
        this.A0 = u89Var;
        u89Var.setVisibility(8);
        u89Var.P = false;
        u89Var.c.setVisibility(8);
        addView(u89Var);
        if (sja.c() && sja.o() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.k0 = z;
        Drawable mutate = context.getDrawable(2131232692).mutate();
        this.j0 = mutate;
        int M2 = gl.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        xtb.x(this, mutate, zsb.Ke, null, PorterDuff.Mode.MULTIPLY);
        eu euVar = new eu((byte) 28, context, this);
        this.b = euVar;
        euVar.setClipChildren(false);
        euVar.setClipToPadding(false);
        rg2 rg2Var = new rg2((ViewGroup) this, (byte) 4);
        this.a0 = rg2Var;
        euVar.i(new j89(this, (byte) 0));
        euVar.setLayoutManager(rg2Var);
        euVar.setOverScrollMode(2);
        ba3 ba3Var = new ba3(this, (byte) 2);
        this.b0 = ba3Var;
        euVar.setAdapter(ba3Var);
        euVar.j(new p89(this));
        euVar.j(new st7(this, (byte) 9));
        euVar.i(new j89(this, (byte) 1));
        euVar.setOnItemClickListener(new h89(this, (byte) 0));
        euVar.setOnItemLongClickListener(new hb3(this, i));
        addView(euVar, rxe.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (euVar.getLayoutParams().height - euVar.getPaddingTop()) - euVar.getPaddingBottom();
        u89Var.getLayoutParams().width = paddingTop - gl.M(12.0f);
        u89Var.getLayoutParams().height = paddingTop;
        if (i != 2 && i != 4) {
            paint.setColor(zsb.v0(zsb.G8, vsbVar));
        } else {
            paint.setColor(yn2.f(0.13f, -16777216, -1));
        }
        nv6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            hashSet.clear();
            if (z77Var != null && (tL_messageReactions = z77Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        k99 d = k99.d(z77Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((k99) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        k63 k63Var = this.y0;
        if (k63Var != null) {
            if (!k63Var.r || !z) {
                k63Var.r = true;
                if (!z) {
                    k63Var.f();
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new f63(k63Var, (byte) 0));
                    ofFloat.addListener(new i63(k63Var, (byte) 0));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                }
            }
            this.y0 = null;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G8));
        hashSet.add(Integer.valueOf(zsb.F8));
        hashSet.add(Integer.valueOf(zsb.h5));
    }

    public final void b() {
        k63 k63Var = this.y0;
        if (k63Var != null) {
            k63Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        q53 q53Var;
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
            q53Var = q53.f;
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), (gl.S1(rectF2.top, getMeasuredHeight(), q53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            q53Var = q53.f;
            canvas.clipRect(0.0f, (gl.S1(f6, 0.0f, q53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), gl.S1(gl.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), q53Var.getInterpolation(this.P)));
        }
        if (!ue6.a0 && !this.N) {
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
        int M = gl.M(3.0f);
        Drawable drawable = this.j0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f8 = f7 - f;
        float f9 = M;
        float f10 = f9 * f2;
        float f11 = height - f;
        float f12 = f7 + f;
        float f13 = height + f;
        drawable.setBounds((int) (f8 - f10), (int) (f11 - f10), (int) (f12 + f10), (int) (f13 + f10));
        drawable.draw(canvas);
        boolean t = this.h0.t();
        float f14 = height;
        RectF rectF3 = this.c0;
        if (t) {
            rectF3.set(f8, f11, f12, f13);
            this.h0.q(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.Y0 != null) {
                RectF rectF4 = gl.P;
                rectF4.set(f8, f11, f12, f13);
                Rect rect = gl.Q;
                rectF4.round(rect);
                rect.inset(-gl.M(8.0f), -gl.M(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(f7, f14, f4, paint);
            }
        }
        boolean z2 = ue6.a0;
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
            height2 = (getPaddingTop() - d()) - gl.M(16.0f);
        } else {
            height2 = ((getHeight() - f17) - f9) + d();
        }
        float S1 = gl.S1(height2, (f17 + f9) - d(), q53Var.getInterpolation(this.P));
        float f18 = (-gl.M(1.0f)) * f2;
        drawable.setBounds((int) ((f16 - f4) - f18), (int) ((S1 - f4) - f18), (int) (f16 + f4 + f18), (int) (f4 + S1 + f18));
        drawable.draw(canvas2);
        if (this.h0.t()) {
            rectF.set(f16 - f3, S1 - f3, f16 + f3, S1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.q(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = gl.P;
            rectF5.set(f16 - f3, S1 - f3, f16 + f3, S1 + f3);
            Rect rect2 = gl.Q;
            rectF5.round(rect2);
            rect2.inset(-gl.M(8.0f), -gl.M(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(f16, S1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(255);
        paint.setAlpha(255);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * gl.M(6.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.L && getVisibility() != 0 && !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                m(this.I, null, true);
                setVisibility(0);
                p(false);
            }
        } else if (i == kr7.l4) {
            if (this.N0 == 4) {
                invalidate();
                eu euVar = this.b;
                euVar.invalidate();
                euVar.l1();
                for (int i3 = 0; i3 < euVar.getChildCount(); i3++) {
                    View childAt = euVar.getChildAt(i3);
                    if (childAt instanceof u89) {
                        u89 u89Var = (u89) childAt;
                        u89Var.a.invalidate();
                        u89Var.b.invalidate();
                    } else {
                        childAt.invalidate();
                    }
                }
            }
        } else if (i == kr7.v3) {
            m(this.I, null, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w89.dispatchDraw(android.graphics.Canvas):void");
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
                k99 k99Var = (k99) it.next();
                if (!hashSet.contains(k99Var)) {
                    hashSet.add(k99Var);
                    arrayList.add(k99Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList3 = nv6.d0(this.K).n;
            while (i < arrayList3.size()) {
                k99 c = k99.c((TLRPC.TL_availableReaction) arrayList3.get(i));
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
                TLRPC.messages_AvailableEffects E0 = fg7.s1(i3).E0();
                if (E0 != null) {
                    while (i < E0.effects.size()) {
                        k99 e = k99.e(E0.effects.get(i));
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
                arrayList2 = nv6.d0(i3).H1;
            } else {
                arrayList2 = nv6.d0(i3).G1;
            }
            if (b == 3) {
                TLRPC.TL_messages_savedReactionsTags H1 = fg7.s1(this.K).H1(0L, false);
                if (H1 != null) {
                    for (int i4 = 0; i4 < H1.tags.size(); i4++) {
                        k99 d = k99.d(H1.tags.get(i4).reaction);
                        if (!hashSet.contains(d)) {
                            hashSet.add(d);
                            arrayList.add(d);
                        }
                    }
                }
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    k99 d2 = k99.d((TLRPC.Reaction) arrayList2.get(i5));
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            } else {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    k99 d3 = k99.d((TLRPC.Reaction) arrayList2.get(i6));
                    if (!hashSet.contains(d3) && (b == 3 || yfc.h(this.K).p() || d3.g == 0)) {
                        hashSet.add(d3);
                        arrayList.add(d3);
                    }
                }
            }
            if (b != 3 || yfc.h(this.K).p()) {
                ArrayList arrayList4 = nv6.d0(this.K).F1;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    k99 d4 = k99.d((TLRPC.Reaction) arrayList4.get(i7));
                    if (!hashSet.contains(d4)) {
                        hashSet.add(d4);
                        arrayList.add(d4);
                    }
                }
                ArrayList arrayList5 = nv6.d0(this.K).n;
                while (i < arrayList5.size()) {
                    k99 c2 = k99.c((TLRPC.TL_availableReaction) arrayList5.get(i));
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
                ArrayList arrayList6 = nv6.d0(i8).H1;
                int i9 = 0;
                while (i < arrayList6.size()) {
                    k99 d5 = k99.d((TLRPC.Reaction) arrayList6.get(i));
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
            ArrayList arrayList7 = nv6.d0(i8).n;
            while (i < arrayList7.size()) {
                arrayList.add(k99.c((TLRPC.TL_availableReaction) arrayList7.get(i)));
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            eu euVar = this.b;
            if (i < euVar.getChildCount()) {
                View childAt = euVar.getChildAt(i);
                if (childAt instanceof u89) {
                    ((u89) childAt).b.invalidate();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public v89 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / gl.M(42.0f), 2.0f, 0.0f);
    }

    public k63 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        k99 k99Var = (k99) hashSet.iterator().next();
        long j = k99Var.g;
        String str = null;
        if (j != 0 && (e = vl.e(this.K, j)) != null) {
            str = z77.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = k99Var.f;
        }
        if (TextUtils.isEmpty(str)) {
            return "👍";
        }
        return str;
    }

    public HashSet<k99> getSelectedReactions() {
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
            return gl.M(16.0f) + pp1.h(itemsCount, 1, gl.M(2.0f), gl.M(36.0f) * itemsCount);
        }
        return (gl.M(36.0f) * itemsCount) - gl.M(4.0f);
    }

    public List<k99> getVisibleReactionsList() {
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
        k63 k63Var = this.y0;
        if (k63Var == null) {
            return null;
        }
        return k63Var.c;
    }

    public final void h() {
        int M = gl.M(24.0f);
        float height = getHeight() / 2.0f;
        int w0 = zsb.w0(null, zsb.G8, false);
        this.c1 = w0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, w0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, w0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, k99 k99Var, boolean z) {
        v89 v89Var = this.h0;
        if (v89Var != null) {
            v89Var.j(view, k99Var, z, true);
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
        i89 i89Var = new i89(this, (byte) 1);
        eu euVar = this.b;
        gl.e0(euVar, i89Var);
        this.D0.clear();
        euVar.invalidate();
        rt rtVar = this.T;
        if (rtVar != null) {
            rtVar.invalidate();
        }
        invalidate();
    }

    public final void l(wl0 wl0Var, zl0 zl0Var) {
        this.a1 = wl0Var;
        this.b1 = zl0Var;
        ul0 c = wl0Var.c(this, null, true);
        c.q(zl0Var);
        vo8.r(c, gl.M(24.0f), 8.0f);
        this.X0 = c;
        ul0 c2 = wl0Var.c(this, null, true);
        c2.q(zl0Var);
        vo8.r(c2, gl.M(8.0f), 8.0f);
        this.Y0 = c2;
        ul0 c3 = wl0Var.c(this, null, true);
        c3.q(zl0Var);
        vo8.r(c3, gl.M(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(z77 z77Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = z77Var;
        if (z77Var != null && (message = z77Var.k) != null && (tL_messageReactions2 = message.reactions) != null) {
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
        if (b == 0 && this.I != null && i >= fg7.s1(this.K).O0(z77.B0(this.I.k))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.J = z2;
        if (b == 0 && this.I != null && ae2.V(fg7.s1(this.K).M0(Long.valueOf(-z77.B0(this.I.k))))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.B0 = z3;
        ArrayList arrayList2 = new ArrayList();
        if (z77Var != null && z77Var.k3()) {
            chatFull2 = fg7.s1(this.K).N0(-z77Var.Z0());
            if (chatFull2 == null) {
                this.L = -z77Var.Z0();
                fg7.s1(this.K).e3(0, -z77Var.Z0(), true);
                setVisibility(4);
                return;
            }
        } else {
            chatFull2 = chatFull;
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = yfc.h(this.K).p();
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
                arrayList2.add(k99.d(reactionCount2.reaction));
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
                TLRPC.Chat M0 = fg7.s1(this.K).M0(Long.valueOf(chatFull2.id));
                if (M0 != null && !ae2.V(M0)) {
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
                    ArrayList arrayList5 = nv6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            Object obj3 = arrayList5.get(i6);
                            i6++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj3;
                            if ((reaction2 instanceof TLRPC.TL_reactionEmoji) && tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                arrayList2.add(k99.d(reaction2));
                                break;
                            } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                arrayList2.add(k99.d(reaction2));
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
                hashSet.add((k99) arrayList2.get(i7));
            }
            i7++;
        }
        if (!this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !yfc.h(this.K).p() && fg7.s1(this.K).M3()))) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.G0 = z4;
        if (b == 3 && !yfc.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int M = (gl.q.x - gl.M(36.0f)) / gl.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i8 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i8 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((k99) arrayList2.get(i8));
                i8++;
            }
            if (i8 < arrayList2.size()) {
                this.A0.d(-1, (k99) arrayList2.get(i8));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            if (((k99) arrayList6.get(i9)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < gl.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        ba3 ba3Var = this.b0;
        w89 w89Var = (w89) ba3Var.e;
        ArrayList arrayList8 = w89Var.e;
        ArrayList arrayList9 = w89Var.U;
        ArrayList arrayList10 = w89Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i10 = 0; i10 < arrayList9.size(); i10++) {
            k99 k99Var = (k99) arrayList9.get(i10);
            if (k99Var.f == null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            arrayList10.add(new m89(i2, k99Var));
        }
        if (!w89Var.V.isEmpty() && !fg7.s1(w89Var.K).M3()) {
            arrayList10.add(new m89(1, null));
        }
        if (w89Var.n()) {
            arrayList10.add(new m89(2, null));
        }
        if (z) {
            ba3Var.E(arrayList8, arrayList10);
        } else {
            ba3Var.f();
        }
        if (z77Var != null && (tL_messageReactions = z77Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i11 = 0; i11 < z77Var.k.reactions.results.size(); i11++) {
                if (z77Var.k.reactions.results.get(i11).chosen) {
                    this.e0.add(k99.d(z77Var.k.reactions.results.get(i11).reaction));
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
        k63 k63Var = new k63(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = k63Var;
        wl0 wl0Var = this.a1;
        boolean z = true;
        if (wl0Var != null) {
            zl0 zl0Var = this.b1;
            v4a v4aVar = k63Var.m.g0;
            v4aVar.y = true;
            v4aVar.setBackground(null);
            v4aVar.updateColors();
            v4aVar.invalidate();
            ul0 c = wl0Var.c(k63Var.a, null, true);
            c.q(zl0Var);
            vo8.r(c, gl.M(12.0f), 8.0f);
            k63Var.A = c;
        }
        k63 k63Var2 = this.y0;
        v89 v89Var = this.h0;
        if (v89Var != null && !v89Var.k()) {
            z = false;
        }
        k63Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new xi8(this, (byte) 29);
        j();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.e().b(this, kr7.l4);
        kr7.f(this.K).b(this, kr7.T);
        if (this.N0 == 5) {
            kr7.f(this.K).b(this, kr7.v3);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.e().n(this, kr7.l4);
        kr7.f(this.K).n(this, kr7.T);
        if (this.N0 == 5) {
            kr7.f(this.K).n(this, kr7.v3);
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
        boolean j = sja.j();
        ey1 ey1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, ey1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, ey1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new u08(this, (byte) 1));
        duration.start();
    }

    @Override
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                eu euVar = this.b;
                if (i >= euVar.getChildCount()) {
                    break;
                }
                if (euVar.getChildAt(i) instanceof u89) {
                    ((u89) euVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(ve2 ve2Var) {
        this.f1 = ve2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        ve2 ve2Var = this.f1;
        if (ve2Var != null) {
            ve2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        o63 o63Var = this.w0;
        if (z) {
            int M = gl.M(28.0f);
            int i = zsb.i6;
            xtb.R(o63Var, zsb.h0(M, 0, yn2.o(zsb.w0(null, i, false), 40)), null, xtb.g(i, 40), null);
            return;
        }
        o63Var.setBackground(null);
    }

    public void setDelegate(v89 v89Var) {
        this.h0 = v89Var;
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
            vsb vsbVar = this.l0;
            t96 t96Var = new t96(context, vsbVar);
            this.S0 = t96Var;
            t96Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b != 1 && b != 2 && b != 4) {
                xtb.X(this.S0, zsb.z6, vsbVar);
            } else {
                xtb.X(this.S0, zsb.G6, vsbVar);
                this.S0.setAlpha(0.5f);
            }
            this.S0.setGravity(1);
            addView(this.S0, rxe.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = gl.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = gl.M(20.0f);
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

    public void setParentLayout(ve2 ve2Var) {
        this.K0 = ve2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            k99 b = k99.b(str);
            hashSet.add(b);
            this.f0.add(b);
        }
        gl.e0(this.b, new i89(this, (byte) 0));
    }

    public void setSelectedReaction(k99 k99Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k99Var != null) {
            hashSet.add(k99Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(k99 k99Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k99Var != null) {
            hashSet.add(k99Var);
        }
        gl.e0(this.b, new i89(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(k99 k99Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k99Var != null) {
            hashSet.add(k99Var);
        }
        gl.e0(this.b, new i89(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<z77> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = arrayList.get(i);
            if (z77Var != null && (tL_messageReactions = z77Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(k99.d(z77Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<z77> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        gl.e0(this.b, new i89(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    eu euVar = this.b;
                    if (i >= euVar.getChildCount()) {
                        break;
                    }
                    if (euVar.getChildAt(i) instanceof u89) {
                        u89 u89Var = (u89) euVar.getChildAt(i);
                        boolean z2 = u89Var.r;
                        t89 t89Var = u89Var.b;
                        if (z2 && (t89Var.getImageReceiver().y() != null || t89Var.getImageReceiver().m() != null)) {
                            t89Var.setVisibility(0);
                            u89Var.a.setVisibility(4);
                            if (u89Var.s) {
                                u89Var.w = true;
                            }
                        }
                        u89Var.invalidate();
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
            hashSet.add(k99.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ve2 ve2Var = this.K0;
        if (ve2Var != null) {
            ve2Var.setReactionsTransitionProgress((this.L0 && sja.j()) ? 1.0f : 1.0f);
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
                if (b != 2 && b != 4 && paint.getColor() != (v0 = zsb.v0(zsb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(v0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        pp8 pp8Var = this.v0;
        if (pp8Var != null) {
            pp8Var.setColor(yn2.f(0.7f, zsb.w0(null, zsb.F8, false), zsb.w0(null, zsb.h5, false)));
        }
        if (getWidth() > 0 && getHeight() > 0 && this.c1 != zsb.w0(null, zsb.G8, false)) {
            h();
        }
    }

    public void j() {
    }
}
