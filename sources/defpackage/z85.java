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
public abstract class z85 extends e {
    public ys0 H;
    public int I;
    public xb6 J;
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
    public final w85 a;
    public final w85 b;
    public ch9 c;
    public Drawable d;
    public c5b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public y85 s;
    public float w;
    public final Canvas x;
    public float y;

    public z85() {
        super(null);
        int i = yle.yk;
        int i2 = yle.zk;
        int i3 = yle.Ak;
        int i4 = yle.Bk;
        this.a = new w85(i, i2, i3, i4, null, (byte) 0);
        w85 w85Var = new w85(i, i2, i3, i4, null, (byte) 1);
        this.b = w85Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        w85Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        ch9 ch9Var = this.c;
        if (ch9Var != null && ch9Var.getChildCount() > 0) {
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
        w85 w85Var = this.b;
        w85Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return w85Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            w85 w85Var = this.a;
            w85Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), w85Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(yle.b5));
                if (this.actionBar != null) {
                    int v0 = yle.v0(null, yle.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.M(v0, false);
                    }
                    int p = so2.p(v0, 60);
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
                        int i = yle.A6;
                        textView.setTextColor(yle.v0(null, i, false));
                        ((od6) this.H.c).setTextColor(yle.v0(null, i, false));
                        ((od6) this.H.c).setLinkTextColor(yle.v0(null, yle.Rc, false));
                    } else {
                        int i2 = yle.Ck;
                        textView.setTextColor(yle.v0(null, i2, false));
                        ((od6) this.H.c).setTextColor(yle.v0(null, i2, false));
                        ((od6) this.H.c).setLinkTextColor(yle.v0(null, yle.Rc, false));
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
        return this instanceof l9b;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232760).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(yle.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            i = 0;
        } else {
            i = nm.m;
        }
        this.M = i;
        this.s = new y85(this, getParentActivity());
        if (this.simpleActionBar == null) {
            lr5 lr5Var2 = this.parentLayout;
            if (lr5Var2 != null && ((ActionBarLayout) lr5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new ch9(context, null);
        xb6 t0 = t0(context);
        this.J = t0;
        this.c.setLayoutManager(t0);
        xb6 xb6Var = this.J;
        if (xb6Var instanceof ni4) {
            ((ni4) xb6Var).R = true;
        }
        gh9 s0 = s0();
        this.c.setAdapter(s0);
        boolean z = s0 instanceof f8f;
        ch9 ch9Var = this.c;
        if (z) {
            y22 y22Var = new y22(this, (byte) 2);
            int M = nm.M(12.0f);
            float M2 = nm.M(16.0f);
            ch9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(ch9Var, y22Var, sparseIntArray, (byte) 3), new y22(sparseIntArray, (byte) 8));
            ch9Var.B1((vbf) pair.first, (vbf) pair.second, M, M2, true);
        } else {
            ch9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new fq2(this, (byte) 18));
        this.H = new ys0(context);
        y85 y85Var = this.s;
        c5b u0 = u0();
        this.e = u0;
        y85Var.addView(u0, euh.c(-2.0f, -1));
        this.s.addView(this.H, euh.c(-2.0f, -1));
        q0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        gi2 gi2Var = new gi2(this, (byte) 22);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231249);
            this.simpleActionBar.setActionBarMenuOnItemClick(gi2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setActionBarMenuOnItemClick(gi2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 7), yle.uk, yle.vk, yle.wk, yle.xk, yle.yk, yle.zk, yle.Ak, yle.Bk, yle.Ck, yle.Ek, yle.Fk, yle.Dk, yle.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !yle.I.o()) {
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
        c5b c5bVar = this.e;
        if (c5bVar != null) {
            c5bVar.setPaused(true);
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
            int themedColor = getThemedColor(yle.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            c5b c5bVar = this.e;
            if (c5bVar != null && c5bVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void p0() {
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            ch9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    public void q0() {
        this.s.addView(this.c, euh.c(-1.0f, -1));
    }

    public final void r0(String str, CharSequence charSequence, FrameLayout frameLayout, ie ieVar) {
        ys0 ys0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.e;
        ((TextView) ys0Var.b).setText(str);
        od6 od6Var = (od6) ys0Var.c;
        od6Var.setText(charSequence);
        od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ys0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, euh.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (ieVar != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(ieVar, euh.e(-1, -2, 1));
            frameLayout2.setClickable(ieVar.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ys0Var.requestLayout();
    }

    public abstract gh9 s0();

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

    public xb6 t0(Context context) {
        if (this.K) {
            return new ni4((nm.M(68.0f) + this.M) - nm.M(16.0f), this.c);
        }
        return new xb6();
    }

    public c5b u0() {
        return new wb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof l9b);
    }

    public View w0(Context context) {
        ub ubVar = new ub((byte) 14, (Activity) context, this);
        ubVar.setTag(-33024);
        return ubVar;
    }

    public final FrameLayout x0() {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            return gvaVar;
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
