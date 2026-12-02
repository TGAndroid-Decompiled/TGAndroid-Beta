package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class w45 extends e {
    public as0 E;
    public int F;
    public v86 G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public final Paint L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final t45 a;
    public final t45 b;
    public mc9 c;
    public Drawable d;
    public x0b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public v45 s;
    public float w;
    public final Canvas x;
    public float y;

    public w45() {
        super(null);
        int i = xtb.Gk;
        int i2 = xtb.Hk;
        int i3 = xtb.Ik;
        int i4 = xtb.Jk;
        this.a = new t45(i, i2, i3, i4, null, (byte) 0);
        t45 t45Var = new t45(i, i2, i3, i4, null, (byte) 1);
        this.b = t45Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        t45Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232748).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(xtb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            i = 0;
        } else {
            i = ol.m;
        }
        this.J = i;
        this.s = new v45(this, getParentActivity());
        if (this.simpleActionBar == null) {
            ro5 ro5Var2 = this.parentLayout;
            if (ro5Var2 != null && ((ActionBarLayout) ro5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new mc9(context, null);
        v86 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        v86 v86Var = this.G;
        if (v86Var instanceof mg4) {
            ((mg4) v86Var).R = true;
        }
        sc9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof lfc;
        mc9 mc9Var = this.c;
        if (z) {
            y22 y22Var = new y22(this, (byte) 2);
            int M = ol.M(12.0f);
            float M2 = ol.M(16.0f);
            mc9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(mc9Var, y22Var, sparseIntArray, (byte) 3), new y22(sparseIntArray, (byte) 7));
            mc9Var.A1((ric) pair.first, (ric) pair.second, M, M2, true);
        } else {
            mc9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new gq2(this, (byte) 16));
        this.E = new as0(context);
        v45 v45Var = this.s;
        x0b m0 = m0();
        this.e = m0;
        v45Var.addView(m0, tye.c(-2.0f, -1));
        this.s.addView(this.E, tye.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        ep2 ep2Var = new ep2(this, (byte) 21);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(ep2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(ep2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v5f.a(new r10(this, (byte) 7), xtb.Ck, xtb.Dk, xtb.Ek, xtb.Fk, xtb.Gk, xtb.Hk, xtb.Ik, xtb.Jk, xtb.Kk, xtb.Mk, xtb.Nk, xtb.Lk, xtb.Qk);
    }

    public void h0() {
        mc9 mc9Var = this.c;
        if (mc9Var != null && this.G != null && this.Q >= 0) {
            int i = this.R;
            mc9Var.L(0);
            this.G.g1(this.Q, i);
            this.Q = -1;
        }
    }

    public void i0() {
        this.s.addView(this.c, tye.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !xtb.I.o()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, fp0 fp0Var) {
        as0 as0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.e;
        ((TextView) as0Var.b).setText(str);
        na6 na6Var = (na6) as0Var.c;
        na6Var.setText(charSequence);
        na6Var.setMaxWidth(fk5.a(na6Var.getText(), na6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) as0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, tye.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (fp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(fp0Var, tye.e(-1, -2, 1));
            frameLayout2.setClickable(fp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        as0Var.requestLayout();
    }

    public abstract sc9 k0();

    public v86 l0(Context context) {
        if (this.H) {
            return new mg4((ol.M(68.0f) + this.J) - ol.M(16.0f), this.c);
        }
        return new v86();
    }

    public x0b m0() {
        return new vb(getParentActivity(), (byte) 3);
    }

    public boolean n0() {
        return !(this instanceof f5b);
    }

    public View o0(Context context) {
        tb tbVar = new tb((byte) 14, (Activity) context, this);
        tbVar.setTag(-33024);
        return tbVar;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        y0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        x0b x0bVar = this.e;
        if (x0bVar != null) {
            x0bVar.setPaused(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.e.setPaused(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            int themedColor = getThemedColor(xtb.h5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            x0b x0bVar = this.e;
            if (x0bVar != null && x0bVar.a != null && this.s != null) {
                x0();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final FrameLayout p0() {
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            return braVar;
        }
        return this.actionBar;
    }

    public float q0() {
        return 0.0f;
    }

    public View r0() {
        return this.c;
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        boolean z;
        Dialog showDialog = super.showDialog(dialog);
        if (showDialog != null) {
            z = true;
        } else {
            z = false;
        }
        y0(z);
        return showDialog;
    }

    public void u0() {
        View view;
        int i;
        mc9 mc9Var = this.c;
        if (mc9Var != null && mc9Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.S(view);
                    if (i >= 0 && view.getTop() < Integer.MAX_VALUE) {
                        view.getTop();
                        break;
                    }
                    i2++;
                } else {
                    view = null;
                    i = -1;
                    break;
                }
            }
            if (view != null) {
                this.Q = i;
                this.R = view.getTop();
            }
        }
    }

    public final Paint v0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        t45 t45Var = this.b;
        t45Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return t45Var.f;
    }

    public final void w0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            t45 t45Var = this.a;
            t45Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), t45Var.f);
            canvas.restore();
        }
    }

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(xtb.h5));
                if (this.actionBar != null) {
                    int w0 = xtb.w0(null, xtb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.L(w0, false);
                    }
                    int o = lo2.o(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                as0 as0Var = this.E;
                if (as0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) as0Var.b;
                    if (z) {
                        int i = xtb.G6;
                        textView.setTextColor(xtb.w0(null, i, false));
                        ((na6) this.E.c).setTextColor(xtb.w0(null, i, false));
                        ((na6) this.E.c).setLinkTextColor(xtb.w0(null, xtb.Xc, false));
                    } else {
                        int i2 = xtb.Kk;
                        textView.setTextColor(xtb.w0(null, i2, false));
                        ((na6) this.E.c).setTextColor(xtb.w0(null, i2, false));
                        ((na6) this.E.c).setLinkTextColor(xtb.w0(null, xtb.Xc, false));
                    }
                }
                w0();
            }
        }
    }

    public final void y0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean z0() {
        return this instanceof f5b;
    }

    public void s0(boolean z) {
    }

    public void t0(float f) {
    }
}
