package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public class z2b extends FrameLayout implements df4, r18, c6c, me7, v56 {
    public boolean A0;
    public boolean B0;
    public zm0 C0;
    public boolean D0;
    public jn0 E0;
    public z95 F0;
    public int G0;
    public ImageView H;
    public final RectF H0;
    public View I;
    public final RectF I0;
    public boolean J;
    public float J0;
    public final RectF K;
    private final Path K0;
    public LinearLayout L;
    public final RectF L0;
    public final ArrayList M;
    public int M0;
    public g3b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public hn0 S;
    public int S0;
    public hn0 T;
    public hn0 U;
    public hn0 V;
    public hn0 W;
    public final f6c a;
    public boolean a0;
    public final v2b b;
    public final hn b0;
    public final y2b c;
    public float c0;
    public f3b d;
    public jn0 d0;
    public f3b e;
    public nn0 e0;
    public ko f;
    public zm0 f0;
    public jn0 g0;
    public ko h;
    public qvc h0;
    public i3b i0;
    public t7 j0;
    public final fo0 k0;
    public final fo0 l0;
    public final fo0 m0;
    public c3b n;
    public d6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public ImageView w;
    public int w0;
    public TextView x;
    public int x0;
    public LinearLayout y;
    public boolean y0;
    public boolean z0;

    public z2b(Context context, f6c f6cVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        i83 i83Var = i83.h;
        this.b0 = new hn(this, 0L, 380L, i83Var);
        this.c0 = -1.0f;
        this.k0 = new fo0(0, this, i83Var, 380L, false);
        this.l0 = new fo0(1, this, i83Var, 380L, false);
        this.m0 = new fo0(2, this, i83Var, 250L, false);
        this.o0 = true;
        this.D0 = true;
        this.G0 = -1;
        this.H0 = new RectF();
        this.I0 = new RectF();
        this.J0 = 1.0f;
        this.K0 = new Path();
        this.L0 = new RectF();
        this.M0 = -1;
        this.N0 = new int[2];
        this.P0 = 1.0f;
        this.a = f6cVar;
        setClipChildren(false);
        setWillNotDraw(false);
        W();
        y2b y2bVar = new y2b(this, context);
        this.c = y2bVar;
        addView(y2bVar, zdf.e(-1, -2, 51));
        v2b v2bVar = new v2b(this, context);
        this.b = v2bVar;
        v2bVar.setVisibility(8);
        v2bVar.setContentDescription(on6.M0(2131754874, null));
        v2bVar.setOnClickListener(new u2b(this, (byte) 0));
        addView(v2bVar, zdf.e(46, 46, 51));
    }

    public static float F(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void Y(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void c0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.G0;
        if (i >= 0) {
            return i;
        }
        return a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (this.o0) {
            int i = this.M0;
            if (i >= 0) {
                return i;
            }
            return cm.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        g3b g3bVar = this.N;
        if (g3bVar != null) {
            return g3bVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        float f;
        if (((Drawable) this.b.b) != null) {
            f = 58.0f;
        } else {
            f = 6.0f;
        }
        return cm.M(f);
    }

    public float getTitlePillLeft() {
        return G(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return H(this.c.a[0]);
    }

    public static float n(z2b z2bVar) {
        return z2bVar.getTitlePillLeft();
    }

    public static float o(z2b z2bVar) {
        return z2bVar.getTitlePillRight();
    }

    private void setSearchCloseCircle(boolean z) {
        int i;
        float f;
        if (this.J == z) {
            return;
        }
        this.J = z;
        ImageView imageView = this.w;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        if (z) {
            f = 18.0f;
        } else {
            f = 42.0f;
        }
        marginLayoutParams.rightMargin = cm.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final void A() {
        jn0 jn0Var = this.g0;
        if (jn0Var == null) {
            jn0Var = this.d0;
        }
        if (jn0Var == null) {
            return;
        }
        zm0 zm0Var = this.f0;
        if (zm0Var == null) {
            zm0Var = this.e0;
        }
        hn0 hn0Var = null;
        hn0 c = jn0Var.c(this, null, false);
        c.q(zm0Var);
        wz8.s(c, cm.M(23.0f), 6.0f);
        this.S = c;
        hn0 c2 = jn0Var.c(this, null, false);
        c2.q(zm0Var);
        wz8.s(c2, cm.M(23.0f), 6.0f);
        this.T = c2;
        hn0 c3 = jn0Var.c(this, null, false);
        c3.q(zm0Var);
        wz8.s(c3, cm.M(23.0f), 6.0f);
        this.U = c3;
        hn0 c4 = jn0Var.c(this, null, false);
        c4.q(zm0Var);
        wz8.s(c4, cm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            hn0Var = jn0Var.c(this, null, false);
            hn0Var.q(zm0Var);
            wz8.s(hn0Var, cm.M(23.0f), 6.0f);
        }
        this.W = hn0Var;
        this.c0 = cm.M(23.0f);
        invalidate();
    }

    public final c3b B(int i, String str, b3b b3bVar, a3b a3bVar) {
        z2b z2bVar;
        if (this.n == null) {
            Context context = getContext();
            if (b3bVar == null) {
                b3bVar = (b3b) d3e.h.a();
            }
            b3b b3bVar2 = b3bVar;
            if (a3bVar == null) {
                a3bVar = (a3b) d3e.i.a();
            }
            z2bVar = this;
            c3b c3bVar = new c3b(context, z2bVar, i, str, b3bVar2, a3bVar);
            z2bVar.n = c3bVar;
            z2bVar.addView(c3bVar, z2bVar.indexOfChild(z2bVar.b), zdf.e(-2, 46, 53));
            z2bVar.r();
        } else {
            z2bVar = this;
        }
        return z2bVar.n;
    }

    public final f3b C() {
        if (this.d == null) {
            f3b f3bVar = new f3b(getContext(), this, false);
            this.d = f3bVar;
            addView(f3bVar, indexOfChild(this.b), zdf.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void D() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), zdf.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, zdf.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, zdf.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, cm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, zdf.o(-2, -1));
        n7 n7Var = new n7((byte) 7, context, this);
        this.s = n7Var;
        n7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        n7 n7Var2 = this.s;
        n7Var2.setInputType(n7Var2.getInputType() | 524288);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(cm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 26));
        this.s.addTextChangedListener(new xr6(this, (byte) 16));
        this.y.addView(this.s, zdf.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231277);
        this.w.setContentDescription(on6.M0(2131752058, null));
        this.w.setOnClickListener(new u2b(this, (byte) 1));
        this.r.addView(this.w, zdf.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(2131231277);
        this.H.setContentDescription(on6.M0(2131752000, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new u2b(this, (byte) 2));
        addView(this.H, zdf.e(46, 46, 53));
        g0();
        s();
        L(2, this.m0.e, 0.0f, null);
    }

    public final float E(boolean z) {
        float actionModeFactor;
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            if (c3bVar.getVisibility() != 8 || !z) {
                c3b c3bVar2 = this.n;
                if (z) {
                    actionModeFactor = c3bVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * c3bVar2.getVisibleFactor();
                }
                return (cm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float G(t3b t3bVar) {
        y2b y2bVar;
        float width;
        float x = this.c.getX();
        if (t3bVar != null) {
            width = t3bVar.getTextStartX();
        } else {
            width = y2bVar.getWidth() / 2.0f;
        }
        return (x + width) - cm.M(18.0f);
    }

    public final float H(t3b t3bVar) {
        y2b y2bVar;
        float width;
        int i;
        float x = this.c.getX();
        if (t3bVar != null) {
            width = t3bVar.getTextStartX();
        } else {
            width = y2bVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (t3bVar != null) {
            i = t3bVar.getSideDrawablesSize() + t3bVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + cm.M(18.0f);
    }

    public final boolean I() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((hp4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void J() {
        f3b f3bVar = this.e;
        if (f3bVar != null && this.R) {
            this.R = false;
            f3bVar.f();
            this.l0.a(false, M());
            r();
            this.b.b(false, M());
            v18.e().k(v18.w4, new Object[0]);
        }
    }

    public final boolean K() {
        if (this.e != null && this.R) {
            return true;
        }
        return false;
    }

    public void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        if (i == 2) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setAlpha(f);
                float f3 = (f * 0.5f) + 0.5f;
                this.w.setScaleX(f3);
                this.w.setScaleY(f3);
                ImageView imageView2 = this.w;
                if (this.J) {
                    i2 = 8;
                } else if (f > 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                imageView2.setVisibility(i2);
                return;
            }
            return;
        }
        r();
    }

    public final boolean M() {
        if (this.q0 && this.r0) {
            return true;
        }
        return false;
    }

    public final boolean N(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.H) {
            return false;
        }
        return true;
    }

    public final boolean O() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void P(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        cm.w1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean Q() {
        if (this.i0 != null) {
            v(true);
            return true;
        } else if (!this.R && this.Q) {
            w(true);
            return true;
        } else {
            return false;
        }
    }

    public final void R() {
        ArrayList arrayList;
        boolean z;
        s7 s7Var;
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.M;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hp4 hp4Var = (hp4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.L.getChildCount()) {
                    s7Var = (s7) this.L.getChildAt(i2);
                    if (s7Var.getFilter() == hp4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                hp4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(hp4Var);
                s7Var2.setOnClickListener(new g59(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, zdf.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.L.getChildCount(); i3++) {
            s7 s7Var3 = (s7) this.L.getChildAt(i3);
            if (i3 == this.L.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            s7Var3.setExpanded(z);
        }
        s();
    }

    public final void S(g3b g3bVar, t7 t7Var) {
        i3b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(g3bVar) && menuOverlay.L) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.U();
            }
            t7Var.A0 = menuOverlay;
            t7Var.B0 = g3bVar;
            t7Var.a0 = false;
            menuOverlay.f(this, g3bVar, t7Var.getPopupLayout());
        }
    }

    public final boolean T(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        i83 i83Var;
        long j;
        f3b f3bVar;
        boolean z5 = false;
        if (this.N == null || this.Q || this.R || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        D();
        if (this.I != null && ((f3bVar = this.d) == null || f3bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.Q = true;
        u();
        f3b f3bVar2 = this.d;
        if (f3bVar2 != null) {
            f3bVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            cm.H3(this.s);
        }
        f3b f3bVar3 = this.d;
        if (f3bVar3 != null && f3bVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            i83Var = i83.h;
        } else {
            i83Var = i83.f;
        }
        fo0 fo0Var = this.k0;
        fo0Var.c = i83Var;
        ef4 ef4Var = fo0Var.h;
        if (ef4Var != null) {
            ef4Var.c = i83Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        fo0Var.d = j;
        if (ef4Var != null) {
            ef4Var.d = j;
        }
        if (z2 && M()) {
            z5 = true;
        }
        fo0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void U() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hp4 hp4Var = (hp4) arrayList.get(size);
            if (hp4Var.h) {
                V(hp4Var);
                return;
            }
        }
    }

    public final void V(hp4 hp4Var) {
        if (hp4Var.h && this.M.remove(hp4Var)) {
            R();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(hp4Var);
            searchListener.l(this.s);
        }
    }

    public final void W() {
        boolean z = this.y0;
        f6c f6cVar = this.a;
        if (!z) {
            this.s0 = j6c.u0(j6c.A6, f6cVar);
        }
        if (!this.z0) {
            this.t0 = j6c.u0(j6c.s6, f6cVar);
        }
        if (!this.A0) {
            this.u0 = j6c.u0(j6c.A6, f6cVar);
        }
        this.v0 = j6c.u0(j6c.A6, f6cVar);
        if (!this.B0) {
            this.w0 = j6c.u0(j6c.c6, f6cVar);
        }
        this.x0 = j6c.u0(j6c.c6, f6cVar);
    }

    public final void X(int i, boolean z) {
        boolean z2;
        String E = on6.E(i, ' ');
        z();
        ko koVar = this.f;
        if (z && M() && this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        koVar.c(E, z2, true);
    }

    public final void Z(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        q();
        invalidate();
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void a0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override
    public final void b(i3b i3bVar, t7 t7Var) {
        this.i0 = i3bVar;
        this.j0 = t7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = cm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            x(rectF);
            return true;
        }
        float M2 = cm.M(23.0f);
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    @Override
    public final void d(t56 t56Var) {
        c3b c3bVar;
        if (this.S != null) {
            v2b v2bVar = this.b;
            if (v2bVar.getVisibility() == 0 && v2bVar.getAlpha() > 0.0f) {
                p(v2bVar, t56Var);
            }
        }
        if (this.U != null && (c3bVar = this.n) != null && c3bVar.c == b3b.a && c3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, t56Var);
        }
        hn0 hn0Var = this.T;
        RectF rectF = this.L0;
        if (hn0Var != null && x(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t56Var.a(this.K0);
        }
        if (this.V != null && y(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t56Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!N(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof hn0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((hn0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                t56Var.a(this.K0);
            }
        }
    }

    public final void d0(int i, Runnable runnable) {
        y2b y2bVar = this.c;
        y2bVar.h = runnable;
        invalidate();
        if (y2bVar.n == i && y2bVar.r[0] == i) {
            return;
        }
        y2bVar.n = i;
        y2bVar.a(0);
        y2bVar.requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.s4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        i3b i3bVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        c3b c3bVar;
        this.q0 = this.r0;
        int M = cm.M(6.0f);
        float f6 = 2.0f;
        if (this.S != null) {
            v2b v2bVar = this.b;
            if (v2bVar.getVisibility() == 0 && v2bVar.getAlpha() > 0.0f) {
                float width = (v2bVar.getWidth() / 2.0f) + v2bVar.getX();
                float height = (v2bVar.getHeight() / 2.0f) + v2bVar.getY();
                float scaleX = v2bVar.getScaleX() * (v2bVar.getWidth() / 2.0f);
                float scaleY = v2bVar.getScaleY() * (v2bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (v2bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (c3bVar = this.n) != null && c3bVar.c == b3b.a && c3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float F = F(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float F2 = F(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (F - scaleX2)) - M, ((int) (F2 - scaleY2)) - M, ((int) (F + scaleX2)) + M, ((int) (F2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        y2b y2bVar = this.c;
        Runnable runnable = y2bVar.h;
        int[] iArr = y2bVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.b0.d(z);
        if (this.W != null) {
            if (y2bVar.getVisibility() == 0) {
                f3 = y2bVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                t3b t3bVar = y2bVar.a[i];
                if (t3bVar != null && t3bVar.getVisibility() == 0) {
                    if (i == 0) {
                        if (d > 0.0f) {
                            f4 = f6;
                        }
                    } else {
                        f4 = f6;
                        if (iArr[1] != 1) {
                            i++;
                            f6 = f4;
                        }
                    }
                    float alpha = t3bVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (G(t3bVar) * f10) + f8;
                        f9 = (H(t3bVar) * f10) + f9;
                    }
                    i++;
                    f6 = f4;
                }
                f4 = f6;
                i++;
                f6 = f4;
            }
            f2 = f6;
            float min = Math.min(1.0f, f7) * f3;
            if (f7 > 0.0f && min > 0.0f) {
                RectF rectF = this.I0;
                c(null, rectF);
                float f11 = f8 / f7;
                rectF.left = f11;
                float f12 = f9 / f7;
                rectF.right = f12;
                this.W.setBounds(((int) f11) - M, ((int) rectF.top) - M, ((int) f12) + M, ((int) rectF.bottom) + M);
                hn0 hn0Var = this.W;
                i3b i3bVar2 = this.i0;
                if (i3bVar2 != null && this.j0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && i3bVar2 != null && i3bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                hn0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float x = x(rectF2);
            t7 t7Var = this.j0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z3 = true;
            }
            if (x > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                hn0 hn0Var2 = this.T;
                int i3 = (int) (x * f * this.J0);
                if (z3 && (i3bVar = this.i0) != null && i3bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                hn0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (y(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(255);
                this.V.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view != this.d || (t7Var = this.j0) == null || t7Var.getParent() != this.d) {
            if (view == this.c && this.i0 != null && this.j0 == null) {
                return false;
            }
            if (view == this.r && getSearchFactor() < 1.0f) {
                RectF rectF = this.H0;
                x(rectF);
                canvas.save();
                canvas.clipRect(rectF);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0() {
        if (this.e != null && !this.R) {
            this.R = true;
            f3b f3bVar = this.d;
            if (f3bVar != null) {
                f3bVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.Q) {
                cm.w1(n7Var);
            }
            this.l0.a(true, M());
            r();
            this.b.b(true, M());
            v18.e().k(v18.w4, new Object[0]);
        }
    }

    @Override
    public final boolean f(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void f0() {
        hn0 hn0Var = this.S;
        if (hn0Var != null) {
            hn0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        hn0 hn0Var2 = this.W;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        invalidate();
        i3b i3bVar = this.i0;
        if (i3bVar != null) {
            i3bVar.invalidate();
        }
    }

    @Override
    public final boolean g() {
        return this.D0;
    }

    public final void g0() {
        n7 n7Var = this.s;
        int i = j6c.A6;
        f6c f6cVar = this.a;
        n7Var.setTextColor(j6c.u0(i, f6cVar));
        this.x.setTextColor(j6c.u0(i, f6cVar));
        this.s.setHintTextColor(j6c.u0(j6c.B6, f6cVar));
        this.s.setCursorColor(j6c.u0(i, f6cVar));
        this.s.setHighlightColor(j6c.u0(j6c.fg, f6cVar));
        this.s.setHandlesColor(j6c.u0(j6c.gg, f6cVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(j6c.c0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(j6c.c0(this.w0, 1, -1));
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public f3b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public ko getActionModeTitle() {
        z();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        zm0 zm0Var = this.f0;
        if (zm0Var == null) {
            zm0Var = this.e0;
        }
        if (zm0Var != null) {
            return zm0Var.j();
        }
        return 0;
    }

    @Override
    public zm0 getButtonsGlassColorProvider() {
        zm0 zm0Var = this.f0;
        if (zm0Var != null) {
            return zm0Var;
        }
        return this.e0;
    }

    public c3b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public f3b getMenu() {
        return this.d;
    }

    @Override
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public zm0 getMenuGlassColorProvider() {
        zm0 zm0Var = this.C0;
        if (zm0Var != null) {
            return zm0Var;
        }
        return this.e0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public i3b getMenuOverlay() {
        qvc qvcVar = this.h0;
        if (qvcVar != null) {
            return (i3b) qvcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        x(rectF);
        return rectF.left;
    }

    @Override
    public f6c getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public int getMenuShiftX() {
        return 0;
    }

    @Override
    public int getMenuShiftY() {
        return 0;
    }

    @Override
    public View getMenuView() {
        t3b t3bVar;
        if (this.i0 != null && this.j0 == null && (t3bVar = this.c.a[0]) != null) {
            return t3bVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override
    public i3b getOpenMenuOverlay() {
        return this.i0;
    }

    public float getSearchFactor() {
        return this.k0.e;
    }

    public EditTextBoldCursor getSearchField() {
        D();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public t3b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        t3b t3bVar = this.c.a[0];
        if (t3bVar != null) {
            charSequence = t3bVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        y2b y2bVar = this.c;
        y2bVar.c(0);
        return y2bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public t3b getTitleTextView() {
        return this.c.a[0];
    }

    public t3b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        if (t7Var == null && this.W == null) {
            return false;
        }
        return true;
    }

    @Override
    public final hn0 k(i3b i3bVar) {
        jn0 jn0Var = this.E0;
        if (jn0Var == null) {
            jn0Var = this.d0;
        }
        if (jn0Var == null) {
            return null;
        }
        hn0 c = jn0Var.c(i3bVar, null, false);
        c.q(this.e0);
        wz8.s(c, cm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        v18.e().b(this, v18.s4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        v18.e().n(this, v18.s4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Q0 > 0.0f) {
            q();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!N(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    g = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        g = wz8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (wz8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (wz8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int M2;
        int i3;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i11 = rowTop + rowHeight + this.p0;
        v2b v2bVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) v2bVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - cm.M(46.0f)) / 2) + rowTop;
        c0(v2bVar, cm.M(6.0f), M3, 0);
        f3b f3bVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (f3bVar != null && f3bVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float E = E(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i15);
            if (!N(childAt)) {
                i9 = i13;
                if (childAt.getVisibility() == i14) {
                    i6 = childCount;
                    i7 = i15;
                    iArr = iArr3;
                    i8 = i12;
                } else {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    i8 = i12;
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                    if (layoutParams.width != -1 && (absoluteGravity == 3 || absoluteGravity == 5)) {
                        i6 = childCount;
                        iArr = iArr3;
                        i7 = i15;
                        measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(i11, 1073741824), 0);
                        if (absoluteGravity == 3) {
                            i10 = i8;
                        } else {
                            i10 = i9;
                        }
                        iArr[i10] = ny6.c(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
                    } else {
                        i6 = childCount;
                        i7 = i15;
                        iArr = iArr3;
                    }
                }
            } else {
                i6 = childCount;
                i7 = i15;
                iArr = iArr3;
                i8 = i12;
                i9 = i13;
            }
            i15 = i7 + 1;
            i13 = i9;
            childCount = i6;
            i12 = i8;
            iArr2 = iArr;
            i14 = 8;
        }
        int[] iArr4 = iArr2;
        int i16 = i12;
        int i17 = i13;
        if (z) {
            M = cm.M(64.0f);
        } else {
            M = cm.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && E <= 0.0f) {
            M2 = cm.M(18.0f);
        } else {
            M2 = ((int) (f + E)) + cm.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        y2b y2bVar = this.c;
        if (y2bVar.e != max || y2bVar.f != max2) {
            y2bVar.e = max;
            y2bVar.f = max2;
            y2bVar.requestLayout();
        }
        c0(y2bVar, i16, rowTop, i16);
        y2bVar.getLayoutParams().height = rowHeight;
        f3b f3bVar2 = this.d;
        if (f3bVar2 != null) {
            c0(f3bVar2, i16, rowTop, cm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        f3b f3bVar3 = this.e;
        if (f3bVar3 != null) {
            c0(f3bVar3, i16, rowTop, cm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            f3b f3bVar4 = this.e;
            if (f3bVar4 != null) {
                f3 = f3bVar4.getTargetPillWidth();
            }
            int M4 = cm.M(18.0f) + ((int) f3);
            ko koVar = this.h;
            if (koVar != null && koVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            ko koVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                c0(koVar2, cm.M(66.0f), i18 - cm.M(22.0f), M4);
                this.f.getLayoutParams().height = cm.M(22.0f);
                c0(this.h, cm.M(66.0f), cm.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = cm.M(18.0f);
            } else {
                c0(koVar2, cm.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = cm.M(6.0f);
            if (this.J) {
                i4 = cm.M(52.0f);
            } else {
                i4 = 0;
            }
            c0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            c0(imageView, 0, M3, cm.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            c0(c3bVar, i3, M3, cm.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void p(View view, t56 t56Var) {
        float F = F(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float F2 = F(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(F - scaleX, F2 - scaleY, F + scaleX, F2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        t56Var.a(this.K0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Y(this.n, visibleFactor);
        c3b c3bVar = this.n;
        if (c3bVar.c == b3b.a) {
            f = 0.6f;
        } else {
            visibleFactor = c3bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float U1 = cm.U1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            int M = cm.M(46.0f);
            U1 *= cm.U1(1.0f, Math.min(1.0f, this.R0 / M), this.Q0);
            c3b c3bVar2 = this.n;
            c3bVar2.setPivotX(c3bVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(cm.U1(0.0f, this.S0 - ((getRowHeight() - M) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            c3b c3bVar3 = this.n;
            c3bVar3.setPivotX(c3bVar3.getWidth() / 2.0f);
            c3b c3bVar4 = this.n;
            c3bVar4.setPivotY(c3bVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(U1);
        this.n.setScaleY(U1);
    }

    public final void r() {
        float f;
        f3b f3bVar;
        f3b f3bVar2;
        float f2;
        f3b f3bVar3;
        f3b f3bVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float U1 = cm.U1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        y2b y2bVar = this.c;
        Y(y2bVar, this.P0 * f5);
        y2bVar.setScaleX(U1);
        y2bVar.setScaleY(U1);
        q();
        f3b f3bVar5 = this.d;
        int i = 0;
        if (f3bVar5 != null) {
            f3bVar5.setTranslationX(-E(false));
            Y(this.d, f5);
            float U12 = cm.U1(0.7f, 1.0f, f5);
            this.d.setPivotX(f3bVar3.getWidth() - cm.M(19.0f));
            this.d.setPivotY(f3bVar4.getHeight() / 2.0f);
            this.d.setScaleX(U12);
            this.d.setScaleY(U12);
        }
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            float f6 = 0.0f;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (!N(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    if (this.J) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((ms9) ((w2b) childAt)).setSearchCloseMorph(f2);
                    if (this.J) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        Y(childAt, f6);
                    }
                }
                Y(childAt, f5);
            }
            i2++;
        }
        f3b f3bVar6 = this.e;
        if (f3bVar6 != null) {
            Y(f3bVar6, actionModeFactor);
            float U13 = cm.U1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(f3bVar.getWidth() - cm.M(19.0f));
            this.e.setPivotY(f3bVar2.getHeight() / 2.0f);
            this.e.setScaleX(U13);
            this.e.setScaleY(U13);
        }
        ko koVar = this.f;
        if (koVar != null) {
            Y(koVar, actionModeFactor);
            this.f.setTranslationX((-cm.M(16.0f)) * f3);
        }
        ko koVar2 = this.h;
        if (koVar2 != null) {
            Y(koVar2, actionModeFactor);
            this.h.setTranslationX((-cm.M(16.0f)) * f3);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            if (this.J) {
                f = f4;
            } else {
                f = 0.0f;
            }
            Y(imageView, f);
            this.H.setScaleX(cm.U1(0.5f, 1.0f, f));
            this.H.setScaleY(cm.U1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Y(frameLayout, f4);
            RectF rectF = this.H0;
            x(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        v2b v2bVar = this.b;
        if (((Drawable) v2bVar.b) != null) {
            v2bVar.setVisibility(0);
            v2bVar.setAlpha(1.0f);
            v2bVar.setScaleX(1.0f);
            v2bVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            v2bVar.setVisibility(i);
            v2bVar.setAlpha(actionModeFactor);
            v2bVar.setScaleX(cm.U1(0.6f, 1.0f, actionModeFactor));
            v2bVar.setScaleY(cm.U1(0.6f, 1.0f, actionModeFactor));
        }
        v2bVar.invalidate();
        invalidate();
    }

    public final void s() {
        boolean z;
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!O() || (searchListener != null && !searchListener.m())) && !I() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!M() || !this.Q) {
            z2 = false;
        }
        this.m0.a(z, z2);
        this.w.setEnabled(z);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.n0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        r();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = getContext().getDrawable(i).mutate();
        } else {
            drawable = null;
        }
        setBackButtonDrawable(drawable);
    }

    public void setBackButtonImageAnimated(int i) {
        boolean z;
        Drawable mutate = getContext().getDrawable(i).mutate();
        v2b v2bVar = this.b;
        Drawable drawable = (Drawable) v2bVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        ef4 ef4Var = (ef4) v2bVar.f;
        if (drawable != null && ((z2b) v2bVar.h).M()) {
            v2bVar.c(mutate);
            v2bVar.c = (Drawable) v2bVar.b;
            ef4Var.c(0.0f);
            ef4Var.a(1.0f);
        } else {
            v2bVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(jn0 jn0Var) {
        this.g0 = jn0Var;
        if (this.d0 != null) {
            A();
        }
    }

    public void setButtonsGlassColorProvider(zm0 zm0Var) {
        this.f0 = zm0Var;
        if (zm0Var == null) {
            zm0Var = this.e0;
        }
        hn0 hn0Var = this.S;
        if (hn0Var != null) {
            hn0Var.q(zm0Var);
            this.T.q(zm0Var);
            this.U.q(zm0Var);
            this.V.q(zm0Var);
        }
        hn0 hn0Var2 = this.W;
        if (hn0Var2 != null) {
            hn0Var2.q(zm0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        f3b f3bVar = this.d;
        if (f3bVar != null) {
            f3bVar.setEnabled(z);
        }
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            c3bVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.p0 != i) {
            this.p0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O0 = z;
    }

    public void setMenuGlassColorProvider(zm0 zm0Var) {
        this.C0 = zm0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        z95 z95Var = this.F0;
        if (z95Var != null) {
            z95Var.j(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(qvc qvcVar) {
        this.h0 = qvcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.J0 == f) {
            return;
        }
        this.J0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.G0 != i) {
            this.G0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof w2b)) {
            nn6.k("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((ms9) ((w2b) view2)).setSearchCloseMorph(0.0f);
            Y(this.I, 1.0f);
        }
        this.I = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        D();
        this.x.setText(charSequence);
        TextView textView = this.x;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        s();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.O = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.P = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(hp4 hp4Var) {
        D();
        this.M.add(hp4Var);
        R();
    }

    public void setSearchItem(g3b g3bVar) {
        if (g3bVar == null && this.N != null && this.Q) {
            w(true);
        }
        this.N = g3bVar;
    }

    public void setStatusBarInset(int i) {
        if (this.M0 != i) {
            this.M0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.e(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!M()) {
            setSubtitle(charSequence);
            return;
        }
        y2b y2bVar = this.c;
        t3b t3bVar = y2bVar.b;
        if (t3bVar != null && t3bVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(y2bVar.d, charSequence)) {
            y2bVar.d = charSequence;
            t3b t3bVar2 = y2bVar.c;
            if (t3bVar2 == null) {
                t3bVar2 = y2bVar.b();
                y2bVar.c = t3bVar2;
            }
            t3b t3bVar3 = y2bVar.b;
            y2bVar.b = t3bVar2;
            y2bVar.c = t3bVar3;
            t3bVar2.animate().cancel();
            y2bVar.b.l(charSequence, false);
            y2bVar.b.setVisibility(0);
            y2bVar.b.setAlpha(0.0f);
            y2bVar.b.setTranslationY(cm.M(6.0f));
            ViewPropertyAnimator duration = y2bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            t3bVar3.animate().cancel();
            t3bVar3.animate().alpha(0.0f).translationY(-cm.M(6.0f)).setDuration(380L).setInterpolator(i83Var).withEndAction(new x2b(t3bVar3, (byte) 0)).start();
            y2bVar.requestLayout();
        } else if (!TextUtils.equals(y2bVar.d, charSequence)) {
            y2bVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        y2b y2bVar = this.c;
        int i = 0;
        y2bVar.c(0);
        t3b[] t3bVarArr = y2bVar.a;
        t3b t3bVar = t3bVarArr[1];
        if (t3bVar != null) {
            t3bVar.animate().cancel();
            t3bVarArr[1].setVisibility(8);
        }
        t3bVarArr[0].animate().cancel();
        t3bVarArr[0].setAlpha(1.0f);
        t3bVarArr[0].setTranslationY(0.0f);
        t3bVarArr[0].k(charSequence);
        t3b t3bVar2 = t3bVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        t3bVar2.setVisibility(i);
        y2bVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.y0 = true;
        this.s0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            A();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.P0 != f) {
            this.P0 = f;
            r();
        }
    }

    public final void t() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            s();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void u() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((hp4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        R();
    }

    @Override
    public final void updateColors() {
        W();
        this.c.g();
        this.b.d();
        f3b f3bVar = this.d;
        if (f3bVar != null) {
            f3bVar.h();
        }
        f3b f3bVar2 = this.e;
        if (f3bVar2 != null) {
            f3bVar2.h();
        }
        ko koVar = this.f;
        if (koVar != null) {
            koVar.setTextColor(this.v0);
        }
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            c3bVar.d();
        }
        ko koVar2 = this.h;
        if (koVar2 != null) {
            koVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            g0();
        }
        hn0 hn0Var = this.S;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.T;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        hn0 hn0Var3 = this.W;
        if (hn0Var3 != null) {
            hn0Var3.updateColors();
        }
        invalidate();
    }

    public final void v(boolean z) {
        i3b i3bVar = this.i0;
        if (i3bVar != null) {
            i3bVar.a(z);
        }
    }

    public final void w(boolean z) {
        boolean z2;
        i83 i83Var;
        long j;
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    cm.w1(this.s);
                }
                f3b f3bVar = this.d;
                if (f3bVar != null && f3bVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i83Var = i83.h;
                } else {
                    i83Var = i83.f;
                }
                fo0 fo0Var = this.k0;
                fo0Var.c = i83Var;
                ef4 ef4Var = fo0Var.h;
                if (ef4Var != null) {
                    ef4Var.c = i83Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                fo0Var.d = j;
                if (ef4Var != null) {
                    ef4Var.d = j;
                }
                fo0Var.a(false, M());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((hp4) arrayList.get(i)).h) {
                            searchListener.j((hp4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                u();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float x(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = cm.M(6.0f);
        float M2 = cm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        f3b f3bVar = this.d;
        float f6 = 0.0f;
        if (f3bVar != null && f3bVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        f3b f3bVar2 = this.e;
        if (f3bVar2 != null) {
            f2 = f3bVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * cm.M(12.0f);
                float U1 = cm.U1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.J) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, rowHeight - U1, (width - f6) - M3, rowHeight + U1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = cm.U1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float U12 = cm.U1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - E(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (U12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float e = le9.e(1.0f, U12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - e;
            width2 = f13 + e;
            float f15 = M2 * U12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(cm.U1(max, getSearchPillLeft(), f8), cm.U1(f4, f11, f8), cm.U1(width2, getWidth() - M, f8), cm.U1(f5, f12, f8));
        return cm.U1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean y(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.J && actionModeFactor > 0.0f) {
            int M2 = cm.M(6.0f);
            float M3 = cm.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.I;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                ms9 ms9Var = (ms9) ((w2b) view);
                float M4 = cm.M(6.0f);
                rectF.set(M4, M4, ms9Var.getWidth() - M, ms9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(cm.U1(rectF.left, f, actionModeFactor), cm.U1(rectF.top, rowHeight - M3, actionModeFactor), cm.U1(rectF.right, width, actionModeFactor), cm.U1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final f3b z() {
        if (this.e == null) {
            f3b f3bVar = new f3b(getContext(), this, true);
            this.e = f3bVar;
            View view = this.b;
            addView(f3bVar, indexOfChild(view), zdf.e(-2, -2, 53));
            ko koVar = new ko(getContext(), true, true, true);
            this.f = koVar;
            koVar.setTextSize(cm.M(18.0f));
            this.f.setTypeface(cm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, i83.h);
            addView(this.f, indexOfChild(view), zdf.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
