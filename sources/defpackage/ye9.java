package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
public class ye9 extends RecyclerView implements ko5 {
    public static int[] a3;
    public static boolean b3;
    public static final Method c3;
    public static final Paint d3;
    private static final Path e3;
    public static final float[] f3;
    public boolean A1;
    public int A2;
    public int B1;
    public boolean B2;
    public pg0 C1;
    public boolean C2;
    public int D1;
    public final ic7 D2;
    public View E1;
    public final sv3 E2;
    public final Rect F1;
    public Matrix F2;
    public boolean G1;
    public boolean G2;
    public int H1;
    public ke9 H2;
    public boolean I1;
    public ykc I2;
    public boolean J1;
    public ykc J2;
    public boolean K1;
    public vkc K2;
    public fj4 L1;
    public ArrayList L2;
    public View M1;
    public float M2;
    public int N1;
    public float[] N2;
    public boolean O1;
    public float[] O2;
    public boolean P1;
    public int P2;
    public boolean Q1;
    public boolean Q2;
    public qe9 R1;
    public int R2;
    public boolean S1;
    public jl0 S2;
    public boolean T0;
    public je9 T1;
    public boolean T2;
    public me9 U0;
    public b59 U1;
    public boolean U2;
    public ne9 V0;
    public boolean V1;
    public we9 V2;
    public oe9 W0;
    public boolean W1;
    public int W2;
    public pe9 X0;
    public boolean X1;
    public boolean X2;
    public boolean Y0;
    public boolean Y1;
    public ArrayList Y2;
    public pf9 Z0;
    public int Z1;
    private final Path Z2;
    public le9 a1;
    public int a2;
    public View b1;
    public int b2;
    public u76 c1;
    public boolean c2;
    public lw4 d1;
    public boolean d2;
    public fe9 e1;
    public int e2;
    public te9 f1;
    public int f2;
    public boolean g1;
    public m54 g2;
    public boolean h1;
    public boolean h2;
    public boolean i1;
    public boolean i2;
    public boolean j1;
    public float j2;
    public Drawable k1;
    public float k2;
    public float l1;
    public int[] l2;
    public float m1;
    public ce9 m2;
    public long n1;
    public tv2 n2;
    public ArrayList o1;
    public final ewb o2;
    public ArrayList p1;
    public boolean p2;
    public View q1;
    public final ey1 q2;
    public int r1;
    public boolean r2;
    public int s1;
    public final z18 s2;
    public int t1;
    public Paint t2;
    public int u1;
    public boolean u2;
    public int v1;
    public int v2;
    public boolean w1;
    public ny4 w2;
    public int x1;
    public int x2;
    public boolean y1;
    public int y2;
    public boolean z1;
    public boolean z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        c3 = method;
        d3 = new Paint(1);
        new Paint(1);
        e3 = new Path();
        f3 = new float[8];
    }

    public ye9(Context context, ewb ewbVar) {
        super(context);
        this.T0 = true;
        this.j1 = true;
        this.r1 = -1;
        this.s1 = -1;
        this.y1 = false;
        this.z1 = true;
        this.B1 = 2;
        this.F1 = new Rect();
        this.H1 = -1;
        this.S1 = true;
        this.j2 = Float.MAX_VALUE;
        this.k2 = Float.MAX_VALUE;
        this.p2 = true;
        this.q2 = new ey1();
        this.r2 = true;
        this.s2 = new z18(this, (byte) 1);
        this.D2 = new ic7(this, (byte) 13);
        this.T2 = true;
        this.V2 = we9.a;
        this.W2 = jwb.a7;
        this.Z2 = new Path();
        this.o2 = ewbVar;
        sv3 sv3Var = new sv3();
        this.E2 = sv3Var;
        setEdgeEffectFactory(sv3Var);
        hxb.l(this, 21, jwb.s8, ewbVar);
        hxb.l(this, 20, jwb.i6, ewbVar);
        try {
            if (!b3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                a3 = iArr;
                if (iArr == null) {
                    a3 = new int[0];
                }
                b3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(a3);
            Method method = c3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        super.setOnScrollListener(new ao7(this, (byte) 12));
        this.F.add(new vz5(this, context));
    }

    public static float C1(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getTop();
        }
        return view.getY();
    }

    public static float L0(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getBottom();
        }
        return view.getY() + view.getHeight();
    }

    public static void T0(Canvas canvas, RectF rectF, float f, float f2, float f4, ewb ewbVar) {
        Paint paint = d3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(jwb.r1(f4, jwb.w0(jwb.d6, ewbVar)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
        } else if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Path path = e3;
            path.rewind();
            float[] fArr = f3;
            fArr[3] = f;
            fArr[2] = f;
            fArr[1] = f;
            fArr[0] = f;
            fArr[7] = f2;
            fArr[6] = f2;
            fArr[5] = f2;
            fArr[4] = f2;
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(path, paint);
        }
    }

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public final void A1(ykc ykcVar, ykc ykcVar2, int i, float f, boolean z) {
        e68 e68Var = new e68(this, (byte) 28);
        hxb.l(this, 20, jwb.j6, this.o2);
        this.I2 = ykcVar;
        this.J2 = ykcVar2;
        this.P2 = i;
        this.Q2 = z;
        this.M2 = f;
        this.N2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.O2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.K2 = e68Var;
        this.X2 = false;
        l1();
    }

    public boolean B1(View view) {
        return true;
    }

    public boolean D1() {
        return this.H;
    }

    public final void E1() {
        fe9 fe9Var = this.e1;
        if (fe9Var != null) {
            fe9Var.updateColors();
        }
    }

    @Override
    public final View F(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof td2) && !(childAt instanceof mm1)) || childAt.getVisibility() != 4) {
                    if (i == 0) {
                        f4 = childAt.getTranslationX();
                        f5 = childAt.getTranslationY();
                    } else {
                        f4 = 0.0f;
                        f5 = 0.0f;
                    }
                    if (f >= childAt.getLeft() + f4 && f <= childAt.getRight() + f4 && f2 >= childAt.getTop() + f5 && f2 <= childAt.getBottom() + f5) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    public final void F1() {
        pg0 pg0Var = this.C1;
        if (pg0Var != null && pg0Var.isStateful()) {
            if (this.M1 != null) {
                if (this.C1.setState(getDrawableStateForSelector())) {
                    invalidateDrawable(this.C1);
                }
            } else if (this.U1 == null) {
                this.C1.setState(StateSet.NOTHING);
            }
        }
    }

    @Override
    public final void G0() {
        try {
            super.G0();
        } catch (NullPointerException unused) {
        }
    }

    public final void H0(Runnable runnable) {
        this.E2.b.add(new qv3(runnable, (byte) 2));
    }

    public final void I0(qoa qoaVar, FrameLayout.LayoutParams layoutParams) {
        u76 u76Var = this.c1;
        if (u76Var == null) {
            u76Var = new u76((byte) 17, getContext(), this);
            this.c1 = u76Var;
        }
        u76Var.addView(qoaVar, layoutParams);
    }

    public boolean J0(float f) {
        return true;
    }

    public boolean K0(View view) {
        return true;
    }

    public boolean M0(View view, float f, float f2) {
        return true;
    }

    public final void N0(boolean z) {
        lw4 lw4Var = this.d1;
        if (lw4Var != null) {
            am.r(lw4Var);
            this.d1 = null;
        }
        View view = this.M1;
        if (view != null) {
            if (z) {
                r1(view, 0.0f, 0.0f, false);
            }
            this.M1 = null;
            u1(view, null);
        }
        this.F1.setEmpty();
        qe9 qe9Var = this.R1;
        if (qe9Var != null) {
            am.r(qe9Var);
            this.R1 = null;
        }
        this.O1 = false;
    }

    public void O0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            jf9 Z = Z(i);
            if ((Z instanceof ko5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                ((ko5) Z).f(canvas, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                this.B2 = true;
                m(canvas, childAt, j);
                this.B2 = false;
            }
        }
    }

    public final void P0(boolean z) {
        int i;
        if (!this.h1) {
            int i2 = 0;
            if (getAdapter() != null && this.b1 != null) {
                boolean X0 = X0();
                if (X0) {
                    i = 0;
                } else {
                    i = 8;
                }
                if (!this.X1 || !uma.c()) {
                    z = false;
                }
                if (z) {
                    if (this.A2 != i) {
                        this.A2 = i;
                        View view = this.b1;
                        if (i == 0) {
                            view.animate().setListener(null).cancel();
                            if (this.b1.getVisibility() == 8) {
                                this.b1.setVisibility(0);
                                this.b1.setAlpha(0.0f);
                                if (this.Y1) {
                                    this.b1.setScaleX(0.7f);
                                    this.b1.setScaleY(0.7f);
                                }
                            }
                            this.b1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else if (view.getVisibility() != 8) {
                            ViewPropertyAnimator alpha = this.b1.animate().alpha(0.0f);
                            if (this.Y1) {
                                alpha.scaleY(0.7f).scaleX(0.7f);
                            }
                            alpha.setDuration(150L).setListener(new w29(this, (byte) 6)).start();
                        }
                    }
                } else {
                    this.A2 = i;
                    this.b1.setVisibility(i);
                    this.b1.setAlpha(1.0f);
                }
                if (this.z1) {
                    if (!g1() || !this.U2) {
                        if (X0) {
                            i2 = 4;
                        }
                        if (getVisibility() != i2) {
                            setVisibility(i2);
                        }
                        this.V1 = true;
                    }
                }
            } else if (this.V1 && getVisibility() != 0) {
                setVisibility(0);
                this.V1 = false;
            }
        }
    }

    public final void Q0(boolean z) {
        fe9 fe9Var;
        int paddingTop;
        zf9 U;
        fe9 fe9Var2;
        View view;
        boolean z2;
        int i;
        zf9 U2;
        int b;
        int S;
        boolean z3;
        int i2;
        int i3;
        if (((this.J1 || z) && this.e1 != null) || (this.x1 != 0 && this.f1 != null)) {
            kf9 layoutManager = getLayoutManager();
            if (layoutManager instanceof pa6) {
                pa6 pa6Var = (pa6) layoutManager;
                if (pa6Var.o) {
                    if (this.f1 != null) {
                        if (this.x1 == 1) {
                            paddingTop = 0;
                        } else {
                            paddingTop = getPaddingTop();
                        }
                        int i4 = this.x1;
                        float f = 32.0f;
                        int i5 = Integer.MAX_VALUE;
                        if (i4 != 1 && i4 != 3) {
                            if (i4 == 2) {
                                this.m1 = 0.0f;
                                if (this.f1.b() != 0) {
                                    int childCount = getChildCount();
                                    int i6 = 0;
                                    int i7 = Integer.MAX_VALUE;
                                    View view2 = null;
                                    View view3 = null;
                                    for (int i8 = 0; i8 < childCount; i8++) {
                                        View childAt = getChildAt(i8);
                                        int bottom = childAt.getBottom();
                                        if (bottom > this.v1 + paddingTop) {
                                            if (bottom < i5) {
                                                view3 = childAt;
                                                i5 = bottom;
                                            }
                                            i6 = Math.max(i6, bottom);
                                            if (bottom >= am.M(32.0f) + this.v1 + paddingTop && bottom < i7) {
                                                view2 = childAt;
                                                i7 = bottom;
                                            }
                                        }
                                    }
                                    if (view3 != null && (U2 = U(view3)) != null && (S = this.f1.S((b = U2.b()))) >= 0) {
                                        if (this.r1 != S || this.q1 == null) {
                                            View view4 = this.q1;
                                            if (view4 == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            View T = this.f1.T(S, view4);
                                            if (z3) {
                                                Y0(T, false);
                                            }
                                            this.q1 = T;
                                            T.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0));
                                            View view5 = this.q1;
                                            view5.layout(0, 0, view5.getMeasuredWidth(), this.q1.getMeasuredHeight());
                                            this.r1 = S;
                                        }
                                        if (this.q1 != null && view2 != null && view2.getClass() != this.q1.getClass()) {
                                            this.m1 = 1.0f;
                                        }
                                        int M = this.f1.M(S);
                                        int Q = this.f1.Q(b);
                                        if (i6 != 0 && i6 < getMeasuredHeight() - getPaddingBottom()) {
                                            i2 = -paddingTop;
                                        } else {
                                            i2 = this.v1;
                                        }
                                        int i9 = M - 1;
                                        View view6 = this.q1;
                                        if (Q == i9) {
                                            int height = view6.getHeight();
                                            int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.v1);
                                            if (height2 < height) {
                                                i3 = height2 - height;
                                            } else {
                                                i3 = paddingTop;
                                            }
                                            View view7 = this.q1;
                                            int i10 = paddingTop + i2;
                                            if (i3 < 0) {
                                                view7.setTag(Integer.valueOf(i10 + i3));
                                            } else {
                                                view7.setTag(Integer.valueOf(i10));
                                            }
                                        } else {
                                            view6.setTag(Integer.valueOf(paddingTop + i2));
                                        }
                                        invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int childCount2 = getChildCount();
                        int i11 = 0;
                        int i12 = Integer.MAX_VALUE;
                        View view8 = null;
                        while (i11 < childCount2) {
                            View childAt2 = getChildAt(i11);
                            int bottom2 = childAt2.getBottom();
                            float f2 = f;
                            int i13 = this.v1;
                            if (bottom2 > i13 + paddingTop) {
                                if (bottom2 < i5) {
                                    view8 = childAt2;
                                    i5 = bottom2;
                                }
                                if (bottom2 >= am.M(f2) + i13 + paddingTop && bottom2 < i12) {
                                    i12 = bottom2;
                                }
                            }
                            i11++;
                            f = f2;
                        }
                        if (view8 != null && (U = U(view8)) != null) {
                            int b2 = U.b();
                            int abs = Math.abs(pa6Var.M0() - b2) + 1;
                            if ((this.J1 || z) && (fe9Var2 = this.e1) != null && !fe9Var2.n && (getAdapter() instanceof ge9)) {
                                this.e1.setProgress(Math.min(1.0f, b2 / ((this.f1.b() - abs) + 1)));
                            }
                            this.p1.addAll(this.o1);
                            this.o1.clear();
                            if (this.f1.b() != 0) {
                                if (this.r1 != b2 || this.s1 != abs) {
                                    this.r1 = b2;
                                    this.s1 = abs;
                                    this.u1 = 1;
                                    int S2 = this.f1.S(b2);
                                    this.t1 = S2;
                                    int M2 = (this.f1.M(S2) + b2) - this.f1.Q(b2);
                                    while (M2 < b2 + abs) {
                                        M2 += this.f1.M(this.t1 + this.u1);
                                        this.u1++;
                                    }
                                }
                                if (this.x1 != 3) {
                                    int i14 = b2;
                                    for (int i15 = this.t1; i15 < this.t1 + this.u1; i15++) {
                                        if (!this.p1.isEmpty()) {
                                            view = (View) this.p1.get(0);
                                            this.p1.remove(0);
                                        } else {
                                            view = null;
                                        }
                                        if (view == null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        View T2 = this.f1.T(i15, view);
                                        if (z2) {
                                            Y0(T2, false);
                                        }
                                        this.o1.add(T2);
                                        int M3 = this.f1.M(i15);
                                        if (i15 == this.t1) {
                                            int Q2 = this.f1.Q(i14);
                                            if (Q2 == M3 - 1) {
                                                T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                            } else if (Q2 == M3 - 2) {
                                                View childAt3 = getChildAt(i14 - b2);
                                                if (childAt3 != null) {
                                                    i = childAt3.getTop() + paddingTop;
                                                } else {
                                                    i = -am.M(100.0f);
                                                }
                                                T2.setTag(Integer.valueOf(Math.min(i, 0)));
                                            } else {
                                                T2.setTag(0);
                                            }
                                            i14 = (M3 - this.f1.Q(b2)) + i14;
                                        } else {
                                            View childAt4 = getChildAt(i14 - b2);
                                            if (childAt4 != null) {
                                                T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                            } else {
                                                T2.setTag(Integer.valueOf(-am.M(100.0f)));
                                            }
                                            i14 += M3;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int K0 = pa6Var.K0();
                    pa6Var.M0();
                    if (K0 != -1) {
                        if ((this.J1 || z) && (fe9Var = this.e1) != null && !fe9Var.n) {
                            df9 adapter = getAdapter();
                            if (adapter instanceof ge9) {
                                ge9 ge9Var = (ge9) adapter;
                                float H = ge9Var.H(this);
                                this.e1.setIsVisible(ge9Var.E(this));
                                this.e1.setProgress(Math.min(1.0f, H));
                                this.e1.b(false);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void R0(float f, float f2) {
        boolean z;
        x97 x97Var;
        int size;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.l2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            m54 m54Var = this.g2;
            int[] iArr2 = this.l2;
            hw1 hw1Var = (hw1) m54Var.d;
            iArr2[0] = (int) hw1Var.R9;
            iArr2[1] = hw1Var.eb;
            View childAt = getChildAt(i);
            RectF rectF = am.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int T = RecyclerView.T(childAt);
                int i2 = this.f2;
                if (i2 != T) {
                    int i3 = this.e2;
                    if (i2 <= i3 && T <= i3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    hw1 hw1Var2 = (hw1) this.g2.d;
                    qu1 qu1Var = hw1Var2.D0;
                    ArrayList arrayList = hw1Var2.M6;
                    int i4 = T - qu1Var.K;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        ca7 ca7Var = (ca7) arrayList.get(i4);
                        if (ca7Var.U == 0 && ca7Var.A2() && (x97Var = (x97) hw1Var2.P6.f(ca7Var.d1())) != null) {
                            ArrayList arrayList2 = x97Var.d;
                            if (z) {
                                size = 0;
                            } else {
                                size = arrayList2.size() - 1;
                            }
                            T = arrayList.indexOf((ca7) arrayList2.get(size)) + hw1Var2.D0.K;
                        }
                    }
                    int i5 = this.f2;
                    if (z) {
                        if (T > i5) {
                            if (!this.g2.a) {
                                for (int i6 = i5 + 1; i6 <= T; i6++) {
                                    if (i6 != this.e2 && this.g2.b(i6)) {
                                        this.g2.j(min2, min, i6, true);
                                    }
                                }
                            }
                        } else {
                            while (i5 > T) {
                                if (i5 != this.e2 && this.g2.b(i5)) {
                                    this.g2.j(min2, min, i5, false);
                                }
                                i5--;
                            }
                        }
                    } else if (T > i5) {
                        while (i5 < T) {
                            if (i5 != this.e2 && this.g2.b(i5)) {
                                this.g2.j(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.g2.a) {
                        for (int i7 = i5 - 1; i7 >= T; i7--) {
                            if (i7 != this.e2 && this.g2.b(i7)) {
                                this.g2.j(min2, min, i7, true);
                            }
                        }
                    }
                }
                if (!this.g2.a) {
                    this.f2 = T;
                    return;
                }
                return;
            }
        }
    }

    public final void S0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if ((this.H2 != null || (this.S2 != null && this.X2)) && view != null && B1(view) && o1(view)) {
            int S = RecyclerView.S(view);
            boolean z3 = false;
            if (S == -1) {
                z2 = false;
                z = false;
            } else {
                View Z0 = Z0(S - 1);
                View Z02 = Z0(S + 1);
                if (Z0 != null && o1(Z0)) {
                    z = true;
                } else {
                    z = false;
                }
                if (Z02 != null && o1(Z02)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            RectF rectF = am.P;
            rectF.set(view.getX(), Math.max((-this.M2) - this.R2, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.M2, L0(view)));
            if (z && z2) {
                if (C1(view) >= rectF.top) {
                    z = true;
                } else {
                    z = false;
                }
                if (L0(view) <= rectF.bottom) {
                    z3 = true;
                }
                if (!z || !z3) {
                    z2 = z3;
                } else {
                    return;
                }
            }
            if (!z) {
                Path path = this.Z2;
                if (!z2) {
                    path.rewind();
                    Path path2 = this.Z2;
                    float f = this.M2;
                    path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                    canvas.clipPath(this.Z2);
                    return;
                }
                path.rewind();
                this.Z2.addRoundRect(rectF, this.N2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            } else if (!z2) {
                this.Z2.rewind();
                this.Z2.addRoundRect(rectF, this.O2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            }
        }
    }

    public final void U0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        float f;
        float f2;
        if (view != null && view2 != null) {
            float f4 = 0.0f;
            if (view2 instanceof b26) {
                f = ((b26) view2).getBottomInfoMargin();
            } else {
                f = 0.0f;
            }
            RectF rectF = am.P;
            float left = view.getLeft();
            float f5 = (-this.M2) - this.R2;
            float C1 = C1(view);
            if (z) {
                f2 = this.M2;
            } else {
                f2 = 0.0f;
            }
            float max = Math.max(f5, C1 - f2);
            float right = view.getRight();
            float height = getHeight() + this.M2;
            float L0 = L0(view2);
            if (z2) {
                f4 = this.M2;
            }
            rectF.set(left, max, right, Math.min(height, (L0 + f4) - f));
            if (rectF.bottom >= rectF.top) {
                float f6 = this.M2;
                this.K2.i(canvas, rectF, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(view.getAlpha()));
            }
        }
    }

    public final void V0(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye9.V0(android.graphics.Canvas):void");
    }

    public final void W0(Canvas canvas) {
        pg0 pg0Var;
        tv2 tv2Var;
        View view;
        Rect rect = this.F1;
        if (!rect.isEmpty() && (pg0Var = this.C1) != null) {
            int i = this.H1;
            if ((i == -2 || i == this.D1) && this.E1 != null) {
                if (getAdapter() instanceof xe9) {
                    ((xe9) getAdapter()).getClass();
                }
                this.C1.setBounds(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
            } else {
                pg0Var.setBounds(rect);
            }
            canvas.save();
            int i2 = this.H1;
            if ((i2 == -2 || i2 == this.D1) && (tv2Var = this.n2) != null) {
                tv2Var.accept(canvas);
            }
            int i3 = this.H1;
            if ((i3 == -2 || i3 == this.D1) && (view = this.E1) != null) {
                canvas.translate(view.getX() - rect.left, this.E1.getY() - rect.top);
                this.C1.setAlpha((int) (this.E1.getAlpha() * 255.0f));
            }
            if (this.H2 == null && (this.S2 == null || !this.X2)) {
                this.C1.draw(canvas);
            } else {
                canvas.save();
                S0(canvas, this.E1);
                this.C1.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public boolean X0() {
        if (getAdapter() != null && !this.W1 && getAdapter().b() == 0) {
            return true;
        }
        return false;
    }

    public final void Y0(View view, boolean z) {
        if (view != null) {
            if (!view.isLayoutRequested() && !z) {
                return;
            }
            int i = this.x1;
            if (i == 1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else if (i == 2) {
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0);
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final View Z0(int i) {
        if (i != -1) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                int S = RecyclerView.S(childAt);
                if (S != -1 && S == i) {
                    return childAt;
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void a(anb anbVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            anbVar.b = true;
        } else if (e1() && getOverScrollMode() != 2) {
            anbVar.b = true;
        } else {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                jf9 Z = Z(i);
                if ((Z instanceof ko5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                    ((ko5) Z).a(anbVar, rectF);
                }
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    anbVar.getClass();
                    em1.a(anbVar, childAt);
                }
            }
        }
    }

    public final Drawable a1(View view, boolean z) {
        boolean z2;
        boolean z3;
        float f;
        if (view.getParent() == this && g1() && o1(view)) {
            int S = RecyclerView.S(view);
            boolean z4 = true;
            if (S == -1) {
                z3 = false;
                z2 = false;
            } else {
                View Z0 = Z0(S - 1);
                View Z02 = Z0(S + 1);
                if (Z0 != null && o1(Z0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Z02 != null && o1(Z02)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            RectF rectF = new RectF();
            float f2 = 0.0f;
            rectF.set(view.getX(), Math.max(0.0f, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), L0(view)));
            if (z2 && z3 && !z) {
                if (C1(view) >= rectF.top) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (L0(view) > rectF.bottom) {
                    z4 = false;
                }
                if (z2 && z4 && !this.X2) {
                    return jwb.b0(0, jwb.w0(jwb.d6, this.o2));
                }
                z3 = z4;
            }
            if (this.X2) {
                if (z2 && !z) {
                    f = 0.0f;
                } else {
                    f = this.M2;
                }
                if (!z3 || z) {
                    f2 = this.M2;
                }
                return new de9(view, this.K2, rectF, f, f2);
            }
            Path path = new Path();
            if ((!z2 && !z3) || z) {
                path.rewind();
                float f4 = this.M2;
                path.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            } else if (!z2) {
                path.rewind();
                path.addRoundRect(rectF, this.N2, Path.Direction.CW);
            } else if (!z3) {
                path.rewind();
                path.addRoundRect(rectF, this.O2, Path.Direction.CW);
            }
            return new ee9(this, view, path, rectF);
        }
        return null;
    }

    public Integer b1(int i) {
        ny4 ny4Var = this.w2;
        if (ny4Var != null) {
            return (Integer) ny4Var.j(Integer.valueOf(i));
        }
        return null;
    }

    public final Paint c1(String str) {
        Paint paint;
        ewb ewbVar = this.o2;
        if (ewbVar != null) {
            paint = ewbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return jwb.U0(str);
    }

    @Override
    public final boolean canScrollVertically(int i) {
        if (this.S1 && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    public final boolean d1(int i, View view) {
        int S;
        if (view != null && i <= 0 && getAdapter() != null && this.J2 != null && (S = RecyclerView.S(view)) != -1 && S != 0) {
            return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S - 1)))).booleanValue();
        }
        return false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        View view;
        float f;
        ce9 ce9Var = this.m2;
        if (ce9Var != null) {
            ye9 ye9Var = ce9Var.a;
            if (ce9Var.d || ce9Var.e) {
                for (int i = 0; i < ye9Var.getChildCount(); i++) {
                    View childAt = ye9Var.getChildAt(i);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && !ce9Var.c.contains(childAt)) {
                        Float f2 = (Float) ce9Var.b.get(S, null);
                        if (f2 == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f2.floatValue());
                        }
                    }
                }
                ce9Var.d = false;
            }
        }
        if (this.T0 && this.A1) {
            W0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.T0 && !this.A1) {
            W0(canvas);
        }
        u76 u76Var = this.c1;
        if (u76Var != null) {
            u76Var.draw(canvas);
        }
        if (!this.y1) {
            int i2 = this.x1;
            float f4 = 0.0f;
            if (i2 == 1) {
                if (this.f1 != null && !this.o1.isEmpty()) {
                    for (int i3 = 0; i3 < this.o1.size(); i3++) {
                        View view2 = (View) this.o1.get(i3);
                        int save = canvas.save();
                        int intValue = ((Integer) view2.getTag()).intValue();
                        if (jh6.a0) {
                            f = getWidth() - view2.getWidth();
                        } else {
                            f = 0.0f;
                        }
                        canvas.translate(f, intValue);
                        canvas.clipRect(0, 0, getWidth(), view2.getMeasuredHeight());
                        view2.draw(canvas);
                        canvas.restoreToCount(save);
                    }
                }
            } else if (i2 == 2 && this.f1 != null && (view = this.q1) != null && view.getAlpha() != 0.0f) {
                int save2 = canvas.save();
                int intValue2 = ((Integer) this.q1.getTag()).intValue();
                if (jh6.a0) {
                    f4 = getWidth() - this.q1.getWidth();
                }
                canvas.translate(f4, intValue2);
                Drawable drawable = this.k1;
                if (drawable != null) {
                    drawable.setBounds(0, this.q1.getMeasuredHeight(), getWidth(), this.k1.getIntrinsicHeight() + this.q1.getMeasuredHeight());
                    this.k1.setAlpha((int) (this.l1 * 255.0f));
                    this.k1.draw(canvas);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long min = Math.min(20L, elapsedRealtime - this.n1);
                    this.n1 = elapsedRealtime;
                    float f5 = this.l1;
                    float f6 = this.m1;
                    if (f5 < f6) {
                        float f7 = (((float) min) / 180.0f) + f5;
                        this.l1 = f7;
                        if (f7 > f6) {
                            this.l1 = f6;
                        }
                        invalidate();
                    } else if (f5 > f6) {
                        float f8 = f5 - (((float) min) / 180.0f);
                        this.l1 = f8;
                        if (f8 < f6) {
                            this.l1 = f6;
                        }
                        invalidate();
                    }
                }
                canvas.clipRect(0, 0, getWidth(), this.q1.getMeasuredHeight());
                this.q1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.y2 == 0 && this.z2) {
                setOverScrollMode(0);
            }
            this.y2++;
        } else if (action == 1 || action == 3) {
            int i = this.y2 - 1;
            this.y2 = i;
            if (i == 0 && this.z2) {
                setOverScrollMode(2);
            }
        }
        fe9 fastScroll = getFastScroll();
        if ((fastScroll != null && fastScroll.b0 && fastScroll.m0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || (this.f1 != null && (view = this.q1) != null && view.getAlpha() != 0.0f && this.q1.dispatchTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if ((this.H2 != null || (this.S2 != null && this.X2)) && !this.B2) {
            canvas.save();
            S0(canvas, view);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        F1();
    }

    public final boolean e1() {
        rv3[] rv3VarArr;
        for (rv3 rv3Var : this.E2.a) {
            if (rv3Var != null && rv3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public void f(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (e1() && getOverScrollMode() != 2) {
            if (this.F2 == null) {
                this.F2 = new Matrix();
            }
            int save = canvas.save();
            Matrix matrix = getMatrix();
            if (!matrix.isIdentity() && matrix.invert(this.F2)) {
                canvas.concat(this.F2);
            }
            canvas.translate(-getLeft(), -getTop());
            try {
                super.drawChild(canvas, this, uptimeMillis);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        O0(canvas, rectF, uptimeMillis);
    }

    public final boolean f1(int i, View view) {
        int S;
        if (view != null && i >= getChildCount() - 1 && getAdapter() != null && this.J2 != null && (S = RecyclerView.S(view)) != -1 && S != getAdapter().b() - 1) {
            return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S + 1)))).booleanValue();
        }
        return false;
    }

    public final boolean g1() {
        if (this.H2 == null && this.S2 == null) {
            return false;
        }
        return true;
    }

    public View getEmptyView() {
        return this.b1;
    }

    public fe9 getFastScroll() {
        return this.e1;
    }

    public ArrayList<View> getHeaders() {
        return this.o1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.p1;
    }

    public me9 getOnItemClickListener() {
        return this.U0;
    }

    public pf9 getOnScrollListener() {
        return this.Z0;
    }

    public View getPinnedHeader() {
        return this.q1;
    }

    public View getPressedChildView() {
        return this.M1;
    }

    public int getSectionColorForDecoration() {
        return jwb.w0(jwb.d6, this.o2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return vo2.o(jwb.w0(this.W2, this.o2), 255);
    }

    public boolean getSectionsDrawBackground() {
        return this.U2;
    }

    public int getSectionsOverscanTop() {
        return this.R2;
    }

    public Drawable getSelectorDrawable() {
        return this.C1;
    }

    public int getSelectorDrawableColor() {
        return this.v2;
    }

    public Rect getSelectorRect() {
        return this.F1;
    }

    public ViewParent getTouchParent() {
        return null;
    }

    public final void h1() {
        if (!this.h1) {
            this.h1 = true;
            if (getVisibility() != 8) {
                setVisibility(8);
            }
            View view = this.b1;
            if (view != null && view.getVisibility() != 8) {
                this.b1.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public void i0(View view) {
        if (getAdapter() instanceof xe9) {
            zf9 H = H(view);
            if (H != null) {
                view.setEnabled(((xe9) getAdapter()).D(H));
                if (this.p2) {
                    view.setAccessibilityDelegate(this.q2);
                    return;
                }
                return;
            }
            return;
        }
        view.setEnabled(false);
        view.setAccessibilityDelegate(null);
    }

    public final void i1(boolean z) {
        View view = this.M1;
        if (view != null) {
            r1(view, 0.0f, 0.0f, false);
            this.M1 = null;
            if (z) {
                u1(view, null);
            }
        }
        if (!z) {
            this.C1.setState(StateSet.NOTHING);
            this.F1.setEmpty();
        }
    }

    public final void j1(je9 je9Var) {
        k1(je9Var, 700, true);
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.C1;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    public final void k1(je9 je9Var, int i, boolean z) {
        b59 b59Var = this.U1;
        if (b59Var != null) {
            am.r(b59Var);
            this.U1 = null;
        }
        zf9 L = L(je9Var.run());
        if (L != null) {
            View view = L.a;
            int c = L.c();
            this.x2 = c;
            s1(c, view);
            pg0 pg0Var = this.C1;
            if (pg0Var != null) {
                Drawable current = pg0Var.getCurrent();
                if (current instanceof TransitionDrawable) {
                    if (this.W0 == null && this.V0 == null) {
                        ((TransitionDrawable) current).resetTransition();
                    } else {
                        ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                    }
                }
                this.C1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
            }
            pg0 pg0Var2 = this.C1;
            if (pg0Var2 != null && pg0Var2.isStateful() && this.C1.setState(getDrawableStateForSelector())) {
                invalidateDrawable(this.C1);
            }
            if (i > 0) {
                this.T1 = null;
                b59 b59Var2 = new b59(this, (byte) 13);
                this.U1 = b59Var2;
                am.g3(b59Var2, i);
            }
        } else if (z) {
            this.T1 = je9Var;
        }
    }

    public final void l1() {
        ykc ykcVar;
        vkc vkcVar;
        jf9 jf9Var = this.H2;
        if (jf9Var != null) {
            t0(jf9Var);
            this.H2 = null;
        }
        jf9 jf9Var2 = this.S2;
        if (jf9Var2 != null) {
            t0(jf9Var2);
            this.S2 = null;
        }
        ykc ykcVar2 = this.I2;
        if (ykcVar2 != null && (ykcVar = this.J2) != null && (vkcVar = this.K2) != null) {
            boolean z = this.T2;
            int i = this.P2;
            if (!z) {
                jl0 jl0Var = new jl0(this, ykcVar2, ykcVar, i, this.M2, vkcVar, this.Q2, this.U2, this.V2, this.X2);
                this.S2 = jl0Var;
                i(jl0Var);
                return;
            }
            ke9 ke9Var = new ke9(this, ykcVar2, i, this.Q2);
            this.H2 = ke9Var;
            i(ke9Var);
        }
    }

    public void m1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof bwb) {
                ((bwb) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean n1(int i) {
        if (this.L2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.L2.size(); i2++) {
                long longValue = ((Long) this.L2.get(i2)).longValue();
                Typeface typeface = am.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o1(View view) {
        jl0 jl0Var = this.S2;
        if (jl0Var != null) {
            return jl0Var.t(view);
        }
        ke9 ke9Var = this.H2;
        if (ke9Var != null && ((Boolean) ke9Var.a.a(view)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fe9 fe9Var = this.e1;
        if (fe9Var != null && fe9Var.getParent() != getParent()) {
            ViewGroup viewGroup = (ViewGroup) this.e1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.e1);
            }
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        ce9 ce9Var = this.m2;
        if (ce9Var != null) {
            ce9Var.a();
        }
        if (this.u2) {
            this.u2 = false;
            ru7.e().k(ru7.m1, 512);
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (this.P1) {
                v1(this, true);
            }
            if (this.a1 != null || super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p1(i2);
        Q0(false);
        je9 je9Var = this.T1;
        if (je9Var != null) {
            k1(je9Var, 700, false);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        q1();
        this.b2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        u76 u76Var = this.c1;
        if (u76Var != null) {
            u76Var.requestLayout();
        }
        int i5 = this.x1;
        if (i5 == 1) {
            if (this.f1 != null && !this.o1.isEmpty()) {
                for (int i6 = 0; i6 < this.o1.size(); i6++) {
                    Y0((View) this.o1.get(i6), true);
                }
            }
        } else if (i5 == 2 && this.f1 != null && (view = this.q1) != null) {
            Y0(view, true);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        fe9 fe9Var = this.e1;
        if (fe9Var != null && fe9Var.n) {
            return false;
        }
        boolean z = this.c2;
        ic7 ic7Var = this.D2;
        if (z && motionEvent.getAction() != 0 && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (this.j2 == Float.MAX_VALUE && this.k2 == Float.MAX_VALUE) {
                this.j2 = motionEvent.getX();
                this.k2 = motionEvent.getY();
            }
            if (!this.d2 && Math.abs(motionEvent.getY() - this.k2) > this.b2) {
                this.d2 = true;
                v1(this, true);
            }
            if (this.d2) {
                R0(motionEvent.getX(), motionEvent.getY());
                m54 m54Var = this.g2;
                int[] iArr = this.l2;
                hw1 hw1Var = (hw1) m54Var.d;
                iArr[0] = (int) hw1Var.R9;
                iArr[1] = hw1Var.eb;
                if (motionEvent.getY() > (getMeasuredHeight() - am.M(56.0f)) - this.l2[1] && (this.f2 >= this.e2 || !this.g2.a)) {
                    this.i2 = false;
                    if (!this.h2) {
                        this.h2 = true;
                        am.r(ic7Var);
                        am.f3(ic7Var);
                        return true;
                    }
                } else if (motionEvent.getY() < am.M(56.0f) + this.l2[0] && (this.f2 <= this.e2 || !this.g2.a)) {
                    this.i2 = true;
                    if (!this.h2) {
                        this.h2 = true;
                        am.r(ic7Var);
                        am.f3(ic7Var);
                        return true;
                    }
                } else {
                    this.h2 = false;
                    am.r(ic7Var);
                }
            }
            return true;
        }
        this.j2 = Float.MAX_VALUE;
        this.k2 = Float.MAX_VALUE;
        this.c2 = false;
        this.d2 = false;
        v1(this, false);
        this.h2 = false;
        am.r(ic7Var);
        return super.onTouchEvent(motionEvent);
    }

    public final void p1(int i) {
        int i2;
        fe9 fe9Var = this.e1;
        if (fe9Var != null) {
            this.I1 = true;
            if (fe9Var.a) {
                i2 = getPaddingTop();
            } else {
                i2 = fe9Var.i0;
            }
            int i3 = i + i2;
            fe9 fe9Var2 = this.e1;
            if (fe9Var2.h0) {
                fe9Var2.layout(0, i3, fe9Var2.getMeasuredWidth(), this.e1.getMeasuredHeight() + i3);
            } else {
                int measuredWidth = getMeasuredWidth() - this.e1.getMeasuredWidth();
                fe9 fe9Var3 = this.e1;
                fe9Var3.layout(measuredWidth, i3, fe9Var3.getMeasuredWidth() + measuredWidth, this.e1.getMeasuredHeight() + i3);
            }
            this.I1 = false;
        }
    }

    public final void q1() {
        int i;
        fe9 fe9Var = this.e1;
        if (fe9Var != null && fe9Var.getLayoutParams() != null) {
            fe9 fe9Var2 = this.e1;
            if (fe9Var2.a) {
                i = getPaddingTop();
            } else {
                i = fe9Var2.i0;
            }
            int measuredHeight = (getMeasuredHeight() - i) - getPaddingBottom();
            this.e1.getLayoutParams().height = measuredHeight;
            this.e1.measure(View.MeasureSpec.makeMeasureSpec(am.M(132.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void r1(View view, float f, float f2, boolean z) {
        if (!this.i1 && view != null) {
            view.setPressed(z);
        }
    }

    @Override
    public void requestLayout() {
        if (!this.W1 && !this.C2) {
            super.requestLayout();
        }
    }

    public final void s1(int i, View view) {
        boolean z;
        int i2;
        int i3;
        b59 b59Var = this.U1;
        if (b59Var != null) {
            am.r(b59Var);
            this.U1 = null;
            this.T1 = null;
        }
        if (this.C1 != null) {
            if (i != this.D1) {
                z = true;
            } else {
                z = false;
            }
            if (getAdapter() instanceof xe9) {
                ((xe9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.D1 = i;
            }
            this.E1 = view;
            if (this.B1 == 8) {
                jwb.G1(this.C1, this.Z1, 0);
            } else if (this.a2 > 0 && getAdapter() != null) {
                pg0 pg0Var = this.C1;
                if (i == 0) {
                    i2 = this.a2;
                } else {
                    i2 = 0;
                }
                if (i == getAdapter().b() - 2) {
                    i3 = this.a2;
                } else {
                    i3 = 0;
                }
                jwb.G1(pg0Var, i2, i3);
            }
            int left = view.getLeft();
            int top = view.getTop();
            int right = view.getRight();
            int bottom = view.getBottom();
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            boolean isEnabled = view.isEnabled();
            if (this.G1 != isEnabled) {
                this.G1 = isEnabled;
            }
            if (z) {
                this.C1.setVisible(false, false);
                this.C1.setState(StateSet.NOTHING);
            }
            setListSelectorColor(b1(i));
            this.C1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.C1.setVisible(true, false);
            }
        }
    }

    public void setAccessibilityEnabled(boolean z) {
        this.p2 = z;
    }

    @Override
    public void setAdapter(df9 df9Var) {
        df9 adapter = getAdapter();
        z18 z18Var = this.s2;
        if (adapter != null) {
            adapter.a.unregisterObserver(z18Var);
        }
        ArrayList arrayList = this.o1;
        if (arrayList != null) {
            arrayList.clear();
            this.p1.clear();
        }
        this.r1 = -1;
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        this.q1 = null;
        if (df9Var instanceof te9) {
            this.f1 = (te9) df9Var;
        } else {
            this.f1 = null;
        }
        super.setAdapter(df9Var);
        if (df9Var != null) {
            df9Var.B(z18Var);
        }
        P0(false);
    }

    public void setAllowItemsInteractionDuringAnimation(boolean z) {
        this.j1 = z;
    }

    public void setAllowStopHeaveOperations(boolean z) {
        this.w1 = z;
    }

    public void setBitmapSectionsBackgroundColorKey(int i) {
        if (this.W2 == i) {
            return;
        }
        this.W2 = i;
        invalidate();
    }

    public void setCaptureSectionsDecoratorAllowed(boolean z) {
        this.G2 = z;
        if (z) {
            setLegacySections(false);
        }
    }

    public void setDisableHighlightState(boolean z) {
        this.i1 = z;
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.P1 = z;
    }

    public void setDrawSelection(boolean z) {
        this.T0 = z;
    }

    public void setDrawSelectorBehind(boolean z) {
        this.A1 = z;
    }

    public void setEmptyView(View view) {
        View view2 = this.b1;
        if (view2 != view) {
            if (view2 != null) {
                view2.animate().setListener(null).cancel();
            }
            this.b1 = view;
            if (this.X1 && view != null) {
                view.setVisibility(8);
            }
            if (this.h1) {
                View view3 = this.b1;
                if (view3 != null) {
                    this.A2 = 8;
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            this.A2 = -1;
            P0(false);
        }
    }

    public void setFastScrollEnabled(int i) {
        this.e1 = new fe9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        int i;
        fe9 fe9Var = this.e1;
        if (fe9Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        fe9Var.setVisibility(i);
        this.e1.b0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.z1 = z;
    }

    public void setInstantClick(boolean z) {
        this.Q1 = z;
    }

    @Override
    public void setItemAnimator(if9 if9Var) {
        super.setItemAnimator(if9Var);
    }

    public void setItemSelectorColorProvider(ny4 ny4Var) {
        this.w2 = ny4Var;
    }

    public void setItemsEnterAnimator(ce9 ce9Var) {
        this.m2 = ce9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.T2 == z) {
            return;
        }
        this.T2 = z;
        l1();
        c0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        int i;
        if (num == null) {
            if (g1()) {
                i = jwb.j6;
            } else {
                i = jwb.i6;
            }
            intValue = jwb.w0(i, this.o2);
        } else {
            intValue = num.intValue();
        }
        this.v2 = intValue;
        jwb.H1(this.C1, intValue, true);
    }

    public void setOnInterceptTouchListener(le9 le9Var) {
        this.a1 = le9Var;
    }

    public void setOnItemClickListener(me9 me9Var) {
        this.U0 = me9Var;
    }

    public void setOnItemLongClickListener(oe9 oe9Var) {
        boolean z;
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.W0 = oe9Var;
        fj4 fj4Var = this.L1;
        if (oe9Var != null) {
            z = true;
        } else {
            z = false;
        }
        sy4 sy4Var = (sy4) fj4Var.b;
        sy4Var.t = z;
        sy4Var.u = longPressTimeout;
    }

    @Override
    public void setOnScrollListener(pf9 pf9Var) {
        this.Z0 = pf9Var;
    }

    public void setPinnedHeaderShadowDrawable(Drawable drawable) {
        this.k1 = drawable;
    }

    public void setPinnedSectionOffsetY(int i) {
        this.v1 = i;
        invalidate();
    }

    public void setResetSelectorOnChanged(boolean z) {
        this.r2 = z;
    }

    public void setScrollEnabled(boolean z) {
        this.S1 = z;
    }

    public void setSections(boolean z) {
        z1(am.M(12.0f), am.M(16.0f), z);
    }

    public void setSectionsBackgroundDrawer(vkc vkcVar) {
        boolean z;
        if (this.I2 == null) {
            return;
        }
        if (vkcVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.X2 = z;
        if (vkcVar == null) {
            vkcVar = new e68(this, (byte) 28);
        }
        this.K2 = vkcVar;
        l1();
        c0();
        invalidate();
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.U2 != z) {
            this.U2 = z;
            if (z) {
                setLegacySections(false);
            }
            jl0 jl0Var = this.S2;
            if (jl0Var != null) {
                ye9 ye9Var = jl0Var.a;
                if (jl0Var.L != z) {
                    jl0Var.L = z;
                    ye9Var.c0();
                    ye9Var.invalidate();
                }
                this.z1 = false;
                if (this.b1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(we9 we9Var) {
        if (this.V2 != we9Var) {
            this.V2 = we9Var;
            jl0 jl0Var = this.S2;
            if (jl0Var != null) {
                ye9 ye9Var = jl0Var.a;
                if (jl0Var.M != we9Var) {
                    jl0Var.M = we9Var;
                    ye9Var.c0();
                    ye9Var.invalidate();
                }
            }
        }
    }

    public void setSectionsOverscanTop(int i) {
        this.R2 = i;
    }

    public void setSectionsType(int i) {
        this.x1 = i;
        if (i != 1 && i != 3) {
            return;
        }
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
    }

    public void setSelectorDrawableColor(int i) {
        this.v2 = i;
        pg0 pg0Var = this.C1;
        pg0 pg0Var2 = null;
        if (pg0Var != null) {
            pg0Var.setCallback(null);
        }
        int i2 = this.B1;
        if (i2 == 8) {
            pg0Var2 = jwb.Y(i, this.Z1, 0);
            this.C1 = pg0Var2;
        } else if (i2 == 9) {
            this.C1 = null;
        } else {
            int i3 = this.a2;
            if (i3 > 0) {
                pg0Var2 = jwb.Y(i, i3, i3);
                this.C1 = pg0Var2;
            } else {
                int i4 = this.Z1;
                if (i4 > 0 && i2 != 1) {
                    pg0Var2 = jwb.i0(i4, i4, i4, i4, 0, i, -16777216);
                    this.C1 = pg0Var2;
                } else if (i2 == 2) {
                    pg0Var2 = jwb.f0(i, 2, -1);
                    this.C1 = pg0Var2;
                } else {
                    pg0Var2 = jwb.f0(i, i2, i4);
                    this.C1 = pg0Var2;
                }
            }
        }
        if (pg0Var2 != null) {
            pg0Var2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.Z1 = i;
    }

    public void setSelectorTransformer(tv2 tv2Var) {
        this.n2 = tv2Var;
    }

    public void setSelectorType(int i) {
        this.B1 = i;
    }

    public void setSkipDrawSection(boolean z) {
        this.y1 = z;
    }

    public void setTopBottomSelectorRadius(int i) {
        this.a2 = i;
    }

    public void setTranslateSelector(boolean z) {
        int i;
        if (z) {
            i = -2;
        } else {
            i = -1;
        }
        this.H1 = i;
    }

    public void setTranslateSelectorPosition(int i) {
        if (i <= 0) {
            i = -1;
        }
        this.H1 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        fe9 fe9Var = this.e1;
        if (fe9Var != null) {
            fe9Var.setTranslationY(f);
        }
    }

    @Override
    public void setVerticalScrollBarEnabled(boolean z) {
        if (a3 != null) {
            super.setVerticalScrollBarEnabled(z);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.V1 = false;
        }
    }

    public final void t1() {
        int i;
        b59 b59Var = this.U1;
        if (b59Var != null) {
            am.r(b59Var);
            this.U1.run();
            this.U1 = null;
            this.E1 = null;
            return;
        }
        this.U1 = null;
        this.T1 = null;
        View view = this.E1;
        if (view != null && (i = this.x2) != -1) {
            s1(i, view);
            pg0 pg0Var = this.C1;
            if (pg0Var != null) {
                pg0Var.setState(new int[0]);
                invalidateDrawable(this.C1);
            }
            this.E1 = null;
            this.x2 = -1;
            return;
        }
        pg0 pg0Var2 = this.C1;
        if (pg0Var2 != null) {
            Drawable current = pg0Var2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        pg0 pg0Var3 = this.C1;
        if (pg0Var3 != null && pg0Var3.isStateful() && this.C1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.C1);
        }
    }

    public final void u1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.F1;
            if (!rect.isEmpty()) {
                if (view.isEnabled()) {
                    s1(this.N1, view);
                    pg0 pg0Var = this.C1;
                    if (pg0Var != null) {
                        Drawable current = pg0Var.getCurrent();
                        if (current instanceof TransitionDrawable) {
                            ((TransitionDrawable) current).resetTransition();
                        }
                        if (motionEvent != null) {
                            this.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                        }
                    }
                } else {
                    rect.setEmpty();
                }
                F1();
            }
        }
    }

    public final void v1(ye9 ye9Var, boolean z) {
        ViewParent parent;
        if (ye9Var != null && (parent = ye9Var.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(z);
            ViewParent touchParent = getTouchParent();
            if (touchParent == null) {
                return;
            }
            touchParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.C1 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean w(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (this.Y0) {
            pe9 pe9Var = this.X0;
            if (pe9Var != null) {
                pe9Var.n(i2);
            }
            iArr[0] = i;
            iArr[1] = i2;
            return true;
        }
        return super.w(i, i2, i3, iArr, iArr2);
    }

    public final void w1(int i, boolean z) {
        this.X1 = z;
        this.Y1 = i;
    }

    public final void x1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.C2 = true;
        setPadding(i, i2, i3, i4);
        this.C2 = false;
    }

    public final void y1() {
        z1(am.M(12.0f), am.M(16.0f), false);
    }

    public void z1(int i, float f, boolean z) {
        ub ubVar = new ub((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new r(this, ubVar, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 8));
        A1((ykc) pair.first, (ykc) pair.second, i, f, z);
    }

    public void setOnItemClickListener(ne9 ne9Var) {
        this.V0 = ne9Var;
    }

    public void setOnItemLongClickListener(pe9 pe9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.X0 = pe9Var;
        fj4 fj4Var = this.L1;
        boolean z = pe9Var != null;
        sy4 sy4Var = (sy4) fj4Var.b;
        sy4Var.t = z;
        sy4Var.u = longPressTimeout;
    }

    public ye9(Context context) {
        this(context, null);
    }
}
