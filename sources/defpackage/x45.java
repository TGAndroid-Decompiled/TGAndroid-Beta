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
public abstract class x45 extends e {
    public bs0 E;
    public int F;
    public w86 G;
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
    public final u45 a;
    public final u45 b;
    public mc9 c;
    public Drawable d;
    public x0b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public w45 s;
    public float w;
    public final Canvas x;
    public float y;

    public x45() {
        super(null);
        int i = wtb.Gk;
        int i2 = wtb.Hk;
        int i3 = wtb.Ik;
        int i4 = wtb.Jk;
        this.a = new u45(i, i2, i3, i4, null, (byte) 0);
        u45 u45Var = new u45(i, i2, i3, i4, null, (byte) 1);
        this.b = u45Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        u45Var.n = true;
        this.Q = -1;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232748).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(wtb.h5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            i = 0;
        } else {
            i = pl.m;
        }
        this.J = i;
        this.s = new w45(this, getParentActivity());
        if (this.simpleActionBar == null) {
            so5 so5Var2 = this.parentLayout;
            if (so5Var2 != null && ((ActionBarLayout) so5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new mc9(context, null);
        w86 l0 = l0(context);
        this.G = l0;
        this.c.setLayoutManager(l0);
        w86 w86Var = this.G;
        if (w86Var instanceof mg4) {
            ((mg4) w86Var).R = true;
        }
        sc9 k0 = k0();
        this.c.setAdapter(k0);
        boolean z = k0 instanceof lfc;
        mc9 mc9Var = this.c;
        if (z) {
            z22 z22Var = new z22(this, (byte) 2);
            int M = pl.M(12.0f);
            float M2 = pl.M(16.0f);
            mc9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(mc9Var, z22Var, sparseIntArray, (byte) 3), new z22(sparseIntArray, (byte) 7));
            mc9Var.A1((ric) pair.first, (ric) pair.second, M, M2, true);
        } else {
            mc9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.j(new hq2(this, (byte) 16));
        this.E = new bs0(context);
        w45 w45Var = this.s;
        x0b m0 = m0();
        this.e = m0;
        w45Var.addView(m0, sye.c(-2.0f, -1));
        this.s.addView(this.E, sye.c(-2.0f, -1));
        i0();
        this.s.addView(p0());
        this.fragmentView = this.s;
        fp2 fp2Var = new fp2(this, (byte) 21);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231246);
            this.simpleActionBar.setActionBarMenuOnItemClick(fp2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setActionBarMenuOnItemClick(fp2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        x0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new s10(this, (byte) 7), wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, wtb.Gk, wtb.Hk, wtb.Ik, wtb.Jk, wtb.Kk, wtb.Mk, wtb.Nk, wtb.Lk, wtb.Qk);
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
        this.s.addView(this.c, sye.c(-1.0f, -1));
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.N && !wtb.I.o()) {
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

    public final void j0(String str, CharSequence charSequence, FrameLayout frameLayout, gp0 gp0Var) {
        bs0 bs0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.e;
        ((TextView) bs0Var.b).setText(str);
        oa6 oa6Var = (oa6) bs0Var.c;
        oa6Var.setText(charSequence);
        oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) bs0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, sye.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (gp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(gp0Var, sye.e(-1, -2, 1));
            frameLayout2.setClickable(gp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        bs0Var.requestLayout();
    }

    public abstract sc9 k0();

    public w86 l0(Context context) {
        if (this.H) {
            return new mg4((pl.M(68.0f) + this.J) - pl.M(16.0f), this.c);
        }
        return new w86();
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
            int themedColor = getThemedColor(wtb.h5);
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
        u45 u45Var = this.b;
        u45Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return u45Var.f;
    }

    public final void w0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.E != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            u45 u45Var = this.a;
            u45Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), u45Var.f);
            canvas.restore();
        }
    }

    public final void x0() {
        if (this.E != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.L.setColor(getThemedColor(wtb.h5));
                if (this.actionBar != null) {
                    int w0 = wtb.w0(null, wtb.Kk, false);
                    if (w0 != this.O) {
                        this.O = w0;
                        this.actionBar.L(w0, false);
                    }
                    int o = mo2.o(w0, 60);
                    a aVar = this.actionBar;
                    if (aVar.q0 != o) {
                        aVar.K(o, false);
                    }
                }
                this.e.a.g();
                bs0 bs0Var = this.E;
                if (bs0Var != null) {
                    boolean z = this.N;
                    TextView textView = (TextView) bs0Var.b;
                    if (z) {
                        int i = wtb.G6;
                        textView.setTextColor(wtb.w0(null, i, false));
                        ((oa6) this.E.c).setTextColor(wtb.w0(null, i, false));
                        ((oa6) this.E.c).setLinkTextColor(wtb.w0(null, wtb.Xc, false));
                    } else {
                        int i2 = wtb.Kk;
                        textView.setTextColor(wtb.w0(null, i2, false));
                        ((oa6) this.E.c).setTextColor(wtb.w0(null, i2, false));
                        ((oa6) this.E.c).setLinkTextColor(wtb.w0(null, wtb.Xc, false));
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
