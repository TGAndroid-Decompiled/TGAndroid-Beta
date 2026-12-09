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
public class xta extends FrameLayout implements ab4, zu7, fwb, h87, tz5 {
    public boolean A0;
    public sm0 B0;
    public t45 C0;
    public int D0;
    public ImageView E;
    public final RectF E0;
    public View F;
    public final RectF F0;
    public boolean G;
    public float G0;
    public final RectF H;
    private final Path H0;
    public LinearLayout I;
    public final RectF I0;
    public final ArrayList J;
    public int J0;
    public eua K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public qm0 P;
    public int P0;
    public qm0 Q;
    public qm0 R;
    public qm0 S;
    public qm0 T;
    public boolean U;
    public final gn V;
    public float W;
    public final iwb a;
    public sm0 a0;
    public final tta b;
    public wm0 b0;
    public final wta c;
    public im0 c0;
    public dua d;
    public sm0 d0;
    public dua e;
    public ykc e0;
    public io f;
    public gua f0;
    public t7 g0;
    public io h;
    public final nn0 h0;
    public final nn0 i0;
    public final nn0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public aua n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public FrameLayout r;
    public int r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public boolean v0;
    public ImageView w;
    public boolean w0;
    public TextView x;
    public boolean x0;
    public LinearLayout y;
    public boolean y0;
    public im0 z0;

    public xta(Context context, iwb iwbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        t63 t63Var = t63.h;
        this.V = new gn(this, 0L, 380L, t63Var);
        this.W = -1.0f;
        this.h0 = new nn0(0, this, t63Var, 380L, false);
        this.i0 = new nn0(1, this, t63Var, 380L, false);
        this.j0 = new nn0(2, this, t63Var, 250L, false);
        this.l0 = true;
        this.A0 = true;
        this.D0 = -1;
        this.E0 = new RectF();
        this.F0 = new RectF();
        this.G0 = 1.0f;
        this.H0 = new Path();
        this.I0 = new RectF();
        this.K0 = -1;
        this.M0 = 1.0f;
        this.a = iwbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        wta wtaVar = new wta(this, context);
        this.c = wtaVar;
        addView(wtaVar, k1f.e(-1, -2, 51));
        tta ttaVar = new tta(this, context);
        this.b = ttaVar;
        ttaVar.setVisibility(8);
        ttaVar.setContentDescription(kh6.M0(2131754874, null));
        ttaVar.setOnClickListener(new sta(this, (byte) 0));
        addView(ttaVar, k1f.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void a0(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void e0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.D0;
        if (i >= 0) {
            return i;
        }
        return a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (this.l0) {
            int i = this.K0;
            if (i >= 0) {
                return i;
            }
            return bm.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        eua euaVar = this.K;
        if (euaVar != null) {
            return euaVar.getSearchListener();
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
        return bm.M(f);
    }

    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float n(xta xtaVar) {
        return xtaVar.getTitlePillLeft();
    }

    public static float o(xta xtaVar) {
        return xtaVar.getTitlePillRight();
    }

    private void setSearchCloseCircle(boolean z) {
        int i;
        float f;
        if (this.G == z) {
            return;
        }
        this.G = z;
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
        marginLayoutParams.rightMargin = bm.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final dua A() {
        if (this.e == null) {
            dua duaVar = new dua(getContext(), this, true);
            this.e = duaVar;
            View view = this.b;
            addView(duaVar, indexOfChild(view), k1f.e(-2, -2, 53));
            io ioVar = new io(getContext(), true, true, true);
            this.f = ioVar;
            ioVar.setTextSize(bm.M(18.0f));
            this.f.setTypeface(bm.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, t63.h);
            addView(this.f, indexOfChild(view), k1f.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    public final void B() {
        sm0 sm0Var = this.d0;
        if (sm0Var == null) {
            sm0Var = this.a0;
        }
        if (sm0Var == null) {
            return;
        }
        im0 im0Var = this.c0;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        qm0 qm0Var = null;
        qm0 c = sm0Var.c(this, null, false);
        c.q(im0Var);
        js8.r(c, bm.M(23.0f), 6.0f);
        this.P = c;
        qm0 c2 = sm0Var.c(this, null, false);
        c2.q(im0Var);
        js8.r(c2, bm.M(23.0f), 6.0f);
        this.Q = c2;
        qm0 c3 = sm0Var.c(this, null, false);
        c3.q(im0Var);
        js8.r(c3, bm.M(23.0f), 6.0f);
        this.R = c3;
        qm0 c4 = sm0Var.c(this, null, false);
        c4.q(im0Var);
        js8.r(c4, bm.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            qm0Var = sm0Var.c(this, null, false);
            qm0Var.q(im0Var);
            js8.r(qm0Var, bm.M(23.0f), 6.0f);
        }
        this.T = qm0Var;
        this.W = bm.M(23.0f);
        invalidate();
    }

    public final aua C(int i, String str, zta ztaVar, yta ytaVar) {
        xta xtaVar;
        if (this.n == null) {
            Context context = getContext();
            if (ztaVar == null) {
                ztaVar = (zta) xqd.i.a();
            }
            zta ztaVar2 = ztaVar;
            if (ytaVar == null) {
                ytaVar = (yta) xqd.j.a();
            }
            xtaVar = this;
            aua auaVar = new aua(context, xtaVar, i, str, ztaVar2, ytaVar);
            xtaVar.n = auaVar;
            xtaVar.addView(auaVar, xtaVar.indexOfChild(xtaVar.b), k1f.e(-2, 46, 53));
            xtaVar.r();
        } else {
            xtaVar = this;
        }
        return xtaVar.n;
    }

    public final dua E() {
        if (this.d == null) {
            dua duaVar = new dua(getContext(), this, false);
            this.d = duaVar;
            addView(duaVar, indexOfChild(this.b), k1f.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void F() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), k1f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, k1f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, k1f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, bm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, k1f.o(-2, -1));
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
        this.s.setCursorSize(bm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 25));
        this.s.addTextChangedListener(new sl6(this, (byte) 16));
        this.y.addView(this.s, k1f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(kh6.M0(2131752057, null));
        this.w.setOnClickListener(new sta(this, (byte) 1));
        this.r.addView(this.w, k1f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(kh6.M0(2131751999, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new sta(this, (byte) 2));
        addView(this.E, k1f.e(46, 46, 53));
        i0();
        s();
        t(2, this.j0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        aua auaVar = this.n;
        if (auaVar != null) {
            if (auaVar.getVisibility() != 8 || !z) {
                aua auaVar2 = this.n;
                if (z) {
                    actionModeFactor = auaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * auaVar2.getVisibleFactor();
                }
                return (bm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float I(qua quaVar) {
        wta wtaVar;
        float width;
        float x = this.c.getX();
        if (quaVar != null) {
            width = quaVar.getTextStartX();
        } else {
            width = wtaVar.getWidth() / 2.0f;
        }
        return (x + width) - bm.M(18.0f);
    }

    public final float J(qua quaVar) {
        wta wtaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (quaVar != null) {
            width = quaVar.getTextStartX();
        } else {
            width = wtaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (quaVar != null) {
            i = quaVar.getSideDrawablesSize() + quaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + bm.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bl4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        dua duaVar = this.e;
        if (duaVar != null && this.O) {
            this.O = false;
            duaVar.f();
            this.i0.a(false, N());
            r();
            this.b.b(false, N());
            dv7.e().k(dv7.w4, new Object[0]);
        }
    }

    public final boolean M() {
        if (this.e != null && this.O) {
            return true;
        }
        return false;
    }

    public final boolean N() {
        if (this.n0 && this.o0) {
            return true;
        }
        return false;
    }

    public final boolean O(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
            return false;
        }
        return true;
    }

    public final boolean P() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Q(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        bm.w1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean R() {
        if (this.f0 != null) {
            w(true);
            return true;
        } else if (!this.O && this.N) {
            x(true);
            return true;
        } else {
            return false;
        }
    }

    public final void S() {
        ArrayList arrayList;
        boolean z;
        s7 s7Var;
        LinearLayout linearLayout = this.I;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.J;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.I.getChildAt(childCount)).getFilter())) {
                this.I.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bl4 bl4Var = (bl4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    s7Var = (s7) this.I.getChildAt(i2);
                    if (s7Var.getFilter() == bl4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                bl4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(bl4Var);
                s7Var2.setOnClickListener(new px8(this, s7Var2, (byte) 16));
                this.I.addView(s7Var2, i, k1f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.I.getChildCount(); i3++) {
            s7 s7Var3 = (s7) this.I.getChildAt(i3);
            if (i3 == this.I.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            s7Var3.setExpanded(z);
        }
        s();
    }

    public final void T(eua euaVar, t7 t7Var) {
        gua menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(euaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.X();
            }
            t7Var.x0 = menuOverlay;
            t7Var.y0 = euaVar;
            t7Var.U = false;
            menuOverlay.f(this, euaVar, t7Var.getPopupLayout());
        }
    }

    public final void U(String str) {
        if (V(true, false) && str != null) {
            setSearchFieldText(str);
        }
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        t63 t63Var;
        long j;
        dua duaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.F != null && ((duaVar = this.d) == null || duaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        v();
        dua duaVar2 = this.d;
        if (duaVar2 != null) {
            duaVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.M = null;
        this.s.requestFocus();
        if (z) {
            bm.H3(this.s);
        }
        dua duaVar3 = this.d;
        if (duaVar3 != null && duaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            t63Var = t63.h;
        } else {
            t63Var = t63.f;
        }
        nn0 nn0Var = this.h0;
        nn0Var.c = t63Var;
        bb4 bb4Var = nn0Var.h;
        if (bb4Var != null) {
            bb4Var.c = t63Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        nn0Var.d = j;
        if (bb4Var != null) {
            bb4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        nn0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            bl4 bl4Var = (bl4) arrayList.get(size);
            if (bl4Var.h) {
                X(bl4Var);
                return;
            }
        }
    }

    public final void X(bl4 bl4Var) {
        if (bl4Var.h && this.J.remove(bl4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(bl4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        iwb iwbVar = this.a;
        if (!z) {
            this.p0 = nwb.w0(nwb.G6, iwbVar);
        }
        if (!this.w0) {
            this.q0 = nwb.w0(nwb.y6, iwbVar);
        }
        if (!this.x0) {
            this.r0 = nwb.w0(nwb.G6, iwbVar);
        }
        this.s0 = nwb.w0(nwb.G6, iwbVar);
        if (!this.y0) {
            this.t0 = nwb.w0(nwb.i6, iwbVar);
        }
        this.u0 = nwb.w0(nwb.i6, iwbVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = kh6.E(i, ' ');
        A();
        io ioVar = this.f;
        if (z && N() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        ioVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(gua guaVar, t7 t7Var) {
        this.f0 = guaVar;
        this.g0 = t7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
        if (this.N0 == f && this.O0 == i && this.P0 == i2) {
            return;
        }
        this.N0 = f;
        this.O0 = i;
        this.P0 = i2;
        q();
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = bm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            y(rectF);
            return true;
        }
        float M2 = bm.M(23.0f);
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override
    public final void d(rz5 rz5Var) {
        aua auaVar;
        if (this.P != null) {
            tta ttaVar = this.b;
            if (ttaVar.getVisibility() == 0 && ttaVar.getAlpha() > 0.0f) {
                p(ttaVar, rz5Var);
            }
        }
        if (this.R != null && (auaVar = this.n) != null && auaVar.c == zta.a && auaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, rz5Var);
        }
        qm0 qm0Var = this.Q;
        RectF rectF = this.I0;
        if (qm0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rz5Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rz5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof qm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((qm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                rz5Var.a(this.H0);
            }
        }
    }

    public final void d0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.s4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        gua guaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        aua auaVar;
        this.n0 = this.o0;
        int M = bm.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            tta ttaVar = this.b;
            if (ttaVar.getVisibility() == 0 && ttaVar.getAlpha() > 0.0f) {
                float width = (ttaVar.getWidth() / 2.0f) + ttaVar.getX();
                float height = (ttaVar.getHeight() / 2.0f) + ttaVar.getY();
                float scaleX = ttaVar.getScaleX() * (ttaVar.getWidth() / 2.0f);
                float scaleY = ttaVar.getScaleY() * (ttaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (ttaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (auaVar = this.n) != null && auaVar.c == zta.a && auaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        wta wtaVar = this.c;
        Runnable runnable = wtaVar.f;
        int[] iArr = wtaVar.n;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (wtaVar.getVisibility() == 0) {
                f3 = wtaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                qua quaVar = wtaVar.a[i];
                if (quaVar != null && quaVar.getVisibility() == 0) {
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
                    float alpha = quaVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (I(quaVar) * f10) + f8;
                        f9 = (J(quaVar) * f10) + f9;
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
                RectF rectF = this.F0;
                c(null, rectF);
                float f11 = f8 / f7;
                rectF.left = f11;
                float f12 = f9 / f7;
                rectF.right = f12;
                this.T.setBounds(((int) f11) - M, ((int) rectF.top) - M, ((int) f12) + M, ((int) rectF.bottom) + M);
                qm0 qm0Var = this.T;
                gua guaVar2 = this.f0;
                if (guaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && guaVar2 != null && guaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                qm0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float y = y(rectF2);
            t7 t7Var = this.g0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z3 = true;
            }
            if (y > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                qm0 qm0Var2 = this.Q;
                int i3 = (int) (y * f * this.G0);
                if (z3 && (guaVar = this.f0) != null && guaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                qm0Var2.setAlpha(i3);
                this.Q.draw(canvas);
            }
        }
        if (this.S != null) {
            RectF rectF3 = this.H;
            if (z(rectF3)) {
                this.S.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.S.setAlpha(255);
                this.S.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view != this.d || (t7Var = this.g0) == null || t7Var.getParent() != this.d) {
            if (view == this.c && this.f0 != null && this.g0 == null) {
                return false;
            }
            if (view == this.r && getSearchFactor() < 1.0f) {
                RectF rectF = this.E0;
                y(rectF);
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

    @Override
    public final boolean f(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void f0(int i, Runnable runnable) {
        wta wtaVar = this.c;
        wtaVar.f = runnable;
        invalidate();
        if (wtaVar.h == i && wtaVar.n[0] == i) {
            return;
        }
        wtaVar.h = i;
        wtaVar.a(0);
        wtaVar.requestLayout();
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e != null && !this.O) {
            this.O = true;
            dua duaVar = this.d;
            if (duaVar != null) {
                duaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.N) {
                bm.w1(n7Var);
            }
            this.i0.a(true, N());
            r();
            this.b.b(true, N());
            dv7.e().k(dv7.w4, new Object[0]);
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public dua getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public io getActionModeTitle() {
        A();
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
        im0 im0Var = this.c0;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        if (im0Var != null) {
            return im0Var.Z1();
        }
        return 0;
    }

    @Override
    public im0 getButtonsGlassColorProvider() {
        im0 im0Var = this.c0;
        if (im0Var != null) {
            return im0Var;
        }
        return this.b0;
    }

    public aua getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public dua getMenu() {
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
    public im0 getMenuGlassColorProvider() {
        im0 im0Var = this.z0;
        if (im0Var != null) {
            return im0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public gua getMenuOverlay() {
        ykc ykcVar = this.e0;
        if (ykcVar != null) {
            return (gua) ykcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override
    public iwb getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public View getMenuView() {
        qua quaVar;
        if (this.f0 != null && this.g0 == null && (quaVar = this.c.a[0]) != null) {
            return quaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public gua getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
    }

    public EditTextBoldCursor getSearchField() {
        F();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public qua getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        qua quaVar = this.c.a[0];
        if (quaVar != null) {
            charSequence = quaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        wta wtaVar = this.c;
        wtaVar.c(0);
        return wtaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public qua getTitleTextView() {
        return this.c.a[0];
    }

    public qua getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public final void h0() {
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        qm0 qm0Var2 = this.T;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        invalidate();
        gua guaVar = this.f0;
        if (guaVar != null) {
            guaVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = nwb.G6;
        iwb iwbVar = this.a;
        n7Var.setTextColor(nwb.w0(i, iwbVar));
        this.x.setTextColor(nwb.w0(i, iwbVar));
        this.s.setHintTextColor(nwb.w0(nwb.H6, iwbVar));
        this.s.setCursorColor(nwb.w0(i, iwbVar));
        this.s.setHighlightColor(nwb.w0(nwb.lg, iwbVar));
        this.s.setHandlesColor(nwb.w0(nwb.mg, iwbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(nwb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(nwb.f0(this.t0, 1, -1));
    }

    @Override
    public final boolean j(t7 t7Var) {
        if (t7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final qm0 k(gua guaVar) {
        sm0 sm0Var = this.B0;
        if (sm0Var == null) {
            sm0Var = this.a0;
        }
        if (sm0Var == null) {
            return null;
        }
        qm0 c = sm0Var.c(guaVar, null, false);
        c.q(this.b0);
        js8.r(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0 = true;
        dv7.e().b(this, dv7.s4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        dv7.e().n(this, dv7.s4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.N0 > 0.0f) {
            q();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!O(childAt) && childAt.getVisibility() != 8) {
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
                        g = js8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (js8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (js8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i4 = rowTop + rowHeight + this.m0;
        tta ttaVar = this.b;
        boolean z2 = true;
        if (((Drawable) ttaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - bm.M(46.0f)) / 2) + rowTop;
        e0(ttaVar, bm.M(6.0f), M3, 0);
        dua duaVar = this.d;
        float f2 = 0.0f;
        if (duaVar != null && duaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float G = G(true);
        if (z) {
            M = bm.M(64.0f);
        } else {
            M = bm.M(18.0f);
        }
        if (f <= 0.0f && G <= 0.0f) {
            M2 = 0;
        } else {
            M2 = bm.M(18.0f) + ((int) (f + G));
        }
        int max = Math.max(Math.max(M, M2), this.J0);
        wta wtaVar = this.c;
        if (wtaVar.e != max) {
            wtaVar.e = max;
            wtaVar.requestLayout();
        }
        e0(wtaVar, 0, rowTop, 0);
        wtaVar.getLayoutParams().height = rowHeight;
        dua duaVar2 = this.d;
        if (duaVar2 != null) {
            e0(duaVar2, 0, rowTop, bm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        dua duaVar3 = this.e;
        if (duaVar3 != null) {
            e0(duaVar3, 0, rowTop, bm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            dua duaVar4 = this.e;
            if (duaVar4 != null) {
                f2 = duaVar4.getTargetPillWidth();
            }
            int M4 = bm.M(18.0f) + ((int) f2);
            io ioVar = this.h;
            if (ioVar == null || ioVar.getTag() == null) {
                z2 = false;
            }
            io ioVar2 = this.f;
            if (z2) {
                int i5 = (rowHeight / 2) + rowTop;
                e0(ioVar2, bm.M(66.0f), i5 - bm.M(22.0f), M4);
                this.f.getLayoutParams().height = bm.M(22.0f);
                e0(this.h, bm.M(66.0f), bm.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = bm.M(18.0f);
            } else {
                e0(ioVar2, bm.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = bm.M(6.0f);
            if (this.G) {
                i3 = bm.M(52.0f);
            } else {
                i3 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M3, bm.M(6.0f));
        }
        aua auaVar = this.n;
        if (auaVar != null) {
            e0(auaVar, 0, M3, bm.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, rz5 rz5Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        rz5Var.a(this.H0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        aua auaVar = this.n;
        if (auaVar.c == zta.a) {
            f = 0.6f;
        } else {
            visibleFactor = auaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float U1 = bm.U1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = bm.M(46.0f);
            U1 *= bm.U1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            aua auaVar2 = this.n;
            auaVar2.setPivotX(auaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(bm.U1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            aua auaVar3 = this.n;
            auaVar3.setPivotX(auaVar3.getWidth() / 2.0f);
            aua auaVar4 = this.n;
            auaVar4.setPivotY(auaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(U1);
        this.n.setScaleY(U1);
    }

    public final void r() {
        float f;
        dua duaVar;
        dua duaVar2;
        float f2;
        dua duaVar3;
        dua duaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float U1 = bm.U1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        wta wtaVar = this.c;
        a0(wtaVar, this.M0 * f5);
        wtaVar.setScaleX(U1);
        wtaVar.setScaleY(U1);
        q();
        dua duaVar5 = this.d;
        int i = 0;
        if (duaVar5 != null) {
            duaVar5.setTranslationX(-G(false));
            a0(this.d, f5);
            float U12 = bm.U1(0.7f, 1.0f, f5);
            this.d.setPivotX(duaVar3.getWidth() - bm.M(19.0f));
            this.d.setPivotY(duaVar4.getHeight() / 2.0f);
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
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.F) {
                    if (this.G) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((pk9) ((uta) childAt)).setSearchCloseMorph(f2);
                    if (this.G) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        a0(childAt, f6);
                    }
                }
                a0(childAt, f5);
            }
            i2++;
        }
        dua duaVar6 = this.e;
        if (duaVar6 != null) {
            a0(duaVar6, actionModeFactor);
            float U13 = bm.U1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(duaVar.getWidth() - bm.M(19.0f));
            this.e.setPivotY(duaVar2.getHeight() / 2.0f);
            this.e.setScaleX(U13);
            this.e.setScaleY(U13);
        }
        io ioVar = this.f;
        if (ioVar != null) {
            a0(ioVar, actionModeFactor);
            this.f.setTranslationX((-bm.M(16.0f)) * f3);
        }
        io ioVar2 = this.h;
        if (ioVar2 != null) {
            a0(ioVar2, actionModeFactor);
            this.h.setTranslationX((-bm.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.E.setScaleX(bm.U1(0.5f, 1.0f, f));
            this.E.setScaleY(bm.U1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        tta ttaVar = this.b;
        if (((Drawable) ttaVar.b) != null) {
            ttaVar.setVisibility(0);
            ttaVar.setAlpha(1.0f);
            ttaVar.setScaleX(1.0f);
            ttaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            ttaVar.setVisibility(i);
            ttaVar.setAlpha(actionModeFactor);
            ttaVar.setScaleX(bm.U1(0.6f, 1.0f, actionModeFactor));
            ttaVar.setScaleY(bm.U1(0.6f, 1.0f, actionModeFactor));
        }
        ttaVar.invalidate();
        invalidate();
    }

    public final void s() {
        boolean z;
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!P() || (searchListener != null && !searchListener.m())) && !K() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!N() || !this.N) {
            z2 = false;
        }
        this.j0.a(z, z2);
        this.w.setEnabled(z);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.k0 = d6Var;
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
        tta ttaVar = this.b;
        Drawable drawable = (Drawable) ttaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        bb4 bb4Var = (bb4) ttaVar.f;
        if (drawable != null && ((xta) ttaVar.h).N()) {
            ttaVar.c(mutate);
            ttaVar.c = (Drawable) ttaVar.b;
            bb4Var.c(0.0f);
            bb4Var.a(1.0f);
        } else {
            ttaVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(sm0 sm0Var) {
        this.d0 = sm0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(im0 im0Var) {
        this.c0 = im0Var;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.q(im0Var);
            this.Q.q(im0Var);
            this.R.q(im0Var);
            this.S.q(im0Var);
        }
        qm0 qm0Var2 = this.T;
        if (qm0Var2 != null) {
            qm0Var2.q(im0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        dua duaVar = this.d;
        if (duaVar != null) {
            duaVar.setEnabled(z);
        }
        aua auaVar = this.n;
        if (auaVar != null) {
            auaVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.L0 = z;
    }

    public void setMenuGlassColorProvider(im0 im0Var) {
        this.z0 = im0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.C0;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(ykc ykcVar) {
        this.e0 = ykcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.G0 == f) {
            return;
        }
        this.G0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.l0 != z) {
            this.l0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof uta)) {
            jh6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((pk9) ((uta) view2)).setSearchCloseMorph(0.0f);
            a0(this.F, 1.0f);
        }
        this.F = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        F();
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
        this.L = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.M = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(bl4 bl4Var) {
        F();
        this.J.add(bl4Var);
        S();
    }

    public void setSearchItem(eua euaVar) {
        if (euaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = euaVar;
    }

    public void setStatusBarInset(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.d(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        wta wtaVar = this.c;
        qua quaVar = wtaVar.b;
        if (quaVar != null && quaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(wtaVar.d, charSequence)) {
            wtaVar.d = charSequence;
            qua quaVar2 = wtaVar.c;
            if (quaVar2 == null) {
                quaVar2 = wtaVar.b();
                wtaVar.c = quaVar2;
            }
            qua quaVar3 = wtaVar.b;
            wtaVar.b = quaVar2;
            wtaVar.c = quaVar3;
            quaVar2.animate().cancel();
            wtaVar.b.l(charSequence, false);
            wtaVar.b.setVisibility(0);
            wtaVar.b.setAlpha(0.0f);
            wtaVar.b.setTranslationY(bm.M(6.0f));
            ViewPropertyAnimator duration = wtaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            quaVar3.animate().cancel();
            quaVar3.animate().alpha(0.0f).translationY(-bm.M(6.0f)).setDuration(380L).setInterpolator(t63Var).withEndAction(new vta(quaVar3, (byte) 0)).start();
            wtaVar.requestLayout();
        } else if (!TextUtils.equals(wtaVar.d, charSequence)) {
            wtaVar.d(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        wta wtaVar = this.c;
        int i = 0;
        wtaVar.c(0);
        qua[] quaVarArr = wtaVar.a;
        qua quaVar = quaVarArr[1];
        if (quaVar != null) {
            quaVar.animate().cancel();
            quaVarArr[1].setVisibility(8);
        }
        quaVarArr[0].animate().cancel();
        quaVarArr[0].setAlpha(1.0f);
        quaVarArr[0].setTranslationY(0.0f);
        quaVarArr[0].k(charSequence);
        qua quaVar2 = quaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        quaVar2.setVisibility(i);
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.f();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            B();
        }
    }

    public void setTitleMinSideInset(int i) {
        if (this.J0 != i) {
            this.J0 = i;
            requestLayout();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.M0 != f) {
            this.M0 = f;
            r();
        }
    }

    public void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        if (i == 2) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setAlpha(f);
                float f3 = (f * 0.5f) + 0.5f;
                this.w.setScaleX(f3);
                this.w.setScaleY(f3);
                ImageView imageView2 = this.w;
                if (this.G) {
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

    public final void u() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            s();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    @Override
    public final void updateColors() {
        Y();
        this.c.f();
        this.b.d();
        dua duaVar = this.d;
        if (duaVar != null) {
            duaVar.h();
        }
        dua duaVar2 = this.e;
        if (duaVar2 != null) {
            duaVar2.h();
        }
        io ioVar = this.f;
        if (ioVar != null) {
            ioVar.setTextColor(this.s0);
        }
        aua auaVar = this.n;
        if (auaVar != null) {
            auaVar.d();
        }
        io ioVar2 = this.h;
        if (ioVar2 != null) {
            ioVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
        }
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        qm0 qm0Var2 = this.Q;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        qm0 qm0Var3 = this.T;
        if (qm0Var3 != null) {
            qm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((bl4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public final void w(boolean z) {
        gua guaVar = this.f0;
        if (guaVar != null) {
            guaVar.a(z);
        }
    }

    public final void x(boolean z) {
        boolean z2;
        t63 t63Var;
        long j;
        if (this.N) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    bm.w1(this.s);
                }
                dua duaVar = this.d;
                if (duaVar != null && duaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    t63Var = t63.h;
                } else {
                    t63Var = t63.f;
                }
                nn0 nn0Var = this.h0;
                nn0Var.c = t63Var;
                bb4 bb4Var = nn0Var.h;
                if (bb4Var != null) {
                    bb4Var.c = t63Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                nn0Var.d = j;
                if (bb4Var != null) {
                    bb4Var.d = j;
                }
                nn0Var.a(false, N());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((bl4) arrayList.get(i)).h) {
                            searchListener.j((bl4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                v();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float y(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = bm.M(6.0f);
        float M2 = bm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        dua duaVar = this.d;
        float f6 = 0.0f;
        if (duaVar != null && duaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        dua duaVar2 = this.e;
        if (duaVar2 != null) {
            f2 = duaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * bm.M(12.0f);
                float U1 = bm.U1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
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
            f = bm.U1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float U12 = bm.U1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - G(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (U12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = j07.B(1.0f, U12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = M2 * U12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(bm.U1(max, getSearchPillLeft(), f8), bm.U1(f4, f11, f8), bm.U1(width2, getWidth() - M, f8), bm.U1(f5, f12, f8));
        return bm.U1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean z(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = bm.M(6.0f);
            float M3 = bm.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                pk9 pk9Var = (pk9) ((uta) view);
                float M4 = bm.M(6.0f);
                rectF.set(M4, M4, pk9Var.getWidth() - M, pk9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(bm.U1(rectF.left, f, actionModeFactor), bm.U1(rectF.top, rowHeight - M3, actionModeFactor), bm.U1(rectF.right, width, actionModeFactor), bm.U1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void D(float f, int i) {
    }
}
