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
public abstract class y85 extends e {
    public ys0 H;
    public int I;
    public tb6 J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public final Paint O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final v85 a;
    public final v85 b;
    public kf9 c;
    public Drawable d;
    public j3b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public x85 s;
    public float w;
    public final Canvas x;
    public float y;

    public y85() {
        super(null);
        int i = aje.yk;
        int i2 = aje.zk;
        int i3 = aje.Ak;
        int i4 = aje.Bk;
        this.a = new v85(i, i2, i3, i4, null, (byte) 0);
        v85 v85Var = new v85(i, i2, i3, i4, null, (byte) 1);
        this.b = v85Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        v85Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        kf9 kf9Var = this.c;
        if (kf9Var != null && kf9Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.U(view);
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
                this.T = i;
                this.U = view.getTop();
            }
        }
    }

    public final Paint D0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        v85 v85Var = this.b;
        v85Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return v85Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            v85 v85Var = this.a;
            v85Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), v85Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(aje.b5));
                if (this.actionBar != null) {
                    int v0 = aje.v0(null, aje.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.M(v0, false);
                    }
                    int p = ro2.p(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != p) {
                        aVar.L(p, false);
                    }
                }
                this.e.a.g();
                ys0 ys0Var = this.H;
                if (ys0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) ys0Var.b;
                    if (z) {
                        int i = aje.A6;
                        textView.setTextColor(aje.v0(null, i, false));
                        ((kd6) this.H.c).setTextColor(aje.v0(null, i, false));
                        ((kd6) this.H.c).setLinkTextColor(aje.v0(null, aje.Rc, false));
                    } else {
                        int i2 = aje.Ck;
                        textView.setTextColor(aje.v0(null, i2, false));
                        ((kd6) this.H.c).setTextColor(aje.v0(null, i2, false));
                        ((kd6) this.H.c).setLinkTextColor(aje.v0(null, aje.Rc, false));
                    }
                }
                E0();
            }
        }
    }

    public final void G0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof s7b;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(aje.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            i = 0;
        } else {
            i = nm.m;
        }
        this.M = i;
        this.s = new x85(this, getParentActivity());
        if (this.simpleActionBar == null) {
            jr5 jr5Var2 = this.parentLayout;
            if (jr5Var2 != null && ((ActionBarLayout) jr5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new kf9(context, null);
        tb6 t0 = t0(context);
        this.J = t0;
        this.c.setLayoutManager(t0);
        tb6 tb6Var = this.J;
        if (tb6Var instanceof mi4) {
            ((mi4) tb6Var).R = true;
        }
        of9 s0 = s0();
        this.c.setAdapter(s0);
        boolean z = s0 instanceof o4f;
        kf9 kf9Var = this.c;
        if (z) {
            x22 x22Var = new x22(this, (byte) 2);
            int M = nm.M(12.0f);
            float M2 = nm.M(16.0f);
            kf9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(kf9Var, x22Var, sparseIntArray, (byte) 3), new x22(sparseIntArray, (byte) 8));
            kf9Var.B1((e8f) pair.first, (e8f) pair.second, M, M2, true);
        } else {
            kf9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new eq2(this, (byte) 18));
        this.H = new ys0(context);
        x85 x85Var = this.s;
        j3b u0 = u0();
        this.e = u0;
        x85Var.addView(u0, nqh.c(-2.0f, -1));
        this.s.addView(this.H, nqh.c(-2.0f, -1));
        q0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        fi2 fi2Var = new fi2(this, (byte) 22);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(fi2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(fi2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 7), aje.uk, aje.vk, aje.wk, aje.xk, aje.yk, aje.zk, aje.Ak, aje.Bk, aje.Ck, aje.Ek, aje.Fk, aje.Dk, aje.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !aje.I.o()) {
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

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        G0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        j3b j3bVar = this.e;
        if (j3bVar != null) {
            j3bVar.setPaused(true);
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
            int themedColor = getThemedColor(aje.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            j3b j3bVar = this.e;
            if (j3bVar != null && j3bVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public void p0() {
        kf9 kf9Var = this.c;
        if (kf9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            kf9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    public void q0() {
        this.s.addView(this.c, nqh.c(-1.0f, -1));
    }

    public final void r0(String str, CharSequence charSequence, FrameLayout frameLayout, ie ieVar) {
        ys0 ys0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.e;
        ((TextView) ys0Var.b).setText(str);
        kd6 kd6Var = (kd6) ys0Var.c;
        kd6Var.setText(charSequence);
        kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ys0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, nqh.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (ieVar != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(ieVar, nqh.e(-1, -2, 1));
            frameLayout2.setClickable(ieVar.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ys0Var.requestLayout();
    }

    public abstract of9 s0();

    @Override
    public final Dialog showDialog(Dialog dialog) {
        boolean z;
        Dialog showDialog = super.showDialog(dialog);
        if (showDialog != null) {
            z = true;
        } else {
            z = false;
        }
        G0(z);
        return showDialog;
    }

    public tb6 t0(Context context) {
        if (this.K) {
            return new mi4((nm.M(68.0f) + this.M) - nm.M(16.0f), this.c);
        }
        return new tb6();
    }

    public j3b u0() {
        return new wb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof s7b);
    }

    public View w0(Context context) {
        ub ubVar = new ub((byte) 14, (Activity) context, this);
        ubVar.setTag(-33024);
        return ubVar;
    }

    public final FrameLayout x0() {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            return mtaVar;
        }
        return this.actionBar;
    }

    public float y0() {
        return 0.0f;
    }

    public View z0() {
        return this.c;
    }

    public void A0(boolean z) {
    }

    public void B0(float f) {
    }
}
