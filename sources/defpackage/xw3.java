package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public class xw3 extends FrameLayout implements zu7, gva {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final iwb M;
    public boolean N;
    public boolean O;
    public final qw3 P;
    public ww3 Q;
    public pw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final ed3 W;
    public final rw3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final bj9 c;
    public int c0;
    public sw3 d;
    public boolean e;
    public hva f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public xw3(Context context, hva hvaVar, e eVar, int i, boolean z, iwb iwbVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.F = true;
        this.P = new qw3(this, (byte) 0);
        this.W = new ed3(this, (byte) 23);
        this.c0 = 2;
        this.J = z;
        this.M = iwbVar;
        this.L = i;
        this.h = eVar;
        this.f = hvaVar;
        hvaVar.r.add(this);
        rw3 rw3Var = new rw3(this, context, iwbVar, i);
        this.a = rw3Var;
        rw3Var.setImeOptions(268435456);
        rw3Var.setInputType(rw3Var.getInputType() | 16384);
        rw3Var.setFocusable(rw3Var.isEnabled());
        rw3Var.setCursorSize(bm.M(20.0f));
        rw3Var.setCursorWidth(1.5f);
        int i4 = nwb.G6;
        lxb.l(rw3Var, 30, i4, iwbVar);
        if (i == 0) {
            rw3Var.setTextSize(1, 18.0f);
            rw3Var.setMaxLines(4);
            if (kh6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            rw3Var.setGravity(i2 | 16);
            rw3Var.setBackground(null);
            lxb.F(rw3Var, nwb.k6, nwb.l6, nwb.p7, iwbVar);
            lxb.D(rw3Var, nwb.H6, iwbVar);
            lxb.X(rw3Var, i4, iwbVar);
            lxb.l(rw3Var, 36, nwb.mg, iwbVar);
            if (kh6.a0) {
                i3 = bm.M(40.0f);
            } else {
                i3 = 0;
            }
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            rw3Var.setPadding(i3, 0, M, bm.M(11.0f));
            boolean z2 = kh6.a0;
            if (z2) {
                f = 11.0f;
            } else {
                f = 0.0f;
            }
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = 11.0f;
            }
            addView(rw3Var, k1f.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                rw3Var.setTextSize(1, 18.0f);
                rw3Var.setMaxLines(4);
                rw3Var.setGravity(19);
                lxb.D(rw3Var, nwb.t5, iwbVar);
                lxb.X(rw3Var, nwb.j5, iwbVar);
                rw3Var.setBackground(null);
                rw3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(rw3Var, k1f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                rw3Var.setTextSize(1, 18.0f);
                rw3Var.setMaxLines(4);
                rw3Var.setGravity(19);
                lxb.D(rw3Var, nwb.t5, iwbVar);
                lxb.X(rw3Var, nwb.j5, iwbVar);
                rw3Var.setBackground(null);
                rw3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
                addView(rw3Var, k1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            rw3Var.setTextSize(1, 16.0f);
            rw3Var.setMaxLines(8);
            rw3Var.setGravity(19);
            rw3Var.setAllowTextEntitiesIntersection(true);
            rw3Var.setHintTextColor(-1929379841);
            rw3Var.setTextColor(-1);
            rw3Var.setCursorColor(-1);
            rw3Var.setBackground(null);
            rw3Var.setClipToPadding(false);
            rw3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            rw3Var.setHandlesColor(-1);
            rw3Var.setHighlightColor(822083583);
            rw3Var.setLinkTextColor(-12147733);
            rw3Var.E = -1;
            rw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(rw3Var, k1f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        bj9 bj9Var = new bj9(context);
        this.c = bj9Var;
        m51Var.setImageDrawable(bj9Var);
        if (i == 0) {
            lxb.x(this, bj9Var, nwb.Oe, iwbVar, PorterDuff.Mode.MULTIPLY);
            bj9Var.a(2131232770, false);
            addView(m51Var, k1f.d(48, 48.0f, (kh6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                lxb.x(this, bj9Var, nwb.Oe, iwbVar, PorterDuff.Mode.MULTIPLY);
                bj9Var.a(2131231519, false);
                addView(m51Var, k1f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                lxb.x(this, bj9Var, nwb.f7, iwbVar, PorterDuff.Mode.MULTIPLY);
                bj9Var.a(2131231519, false);
                addView(m51Var, k1f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                lxb.x(this, bj9Var, nwb.Oe, iwbVar, PorterDuff.Mode.MULTIPLY);
                bj9Var.a(2131231519, false);
                addView(m51Var, k1f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            bj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            bj9Var.a(2131231519, false);
            addView(m51Var, k1f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i5, iwbVar), 1, -1);
        hxb M2 = lxb.M(i5);
        m51Var.setBackground(f0);
        lxb.j(m51Var, f0, null, M2, iwbVar);
        m51Var.setOnClickListener(new c0(this, hvaVar, iwbVar, (byte) 28));
        m51Var.setContentDescription(kh6.M0(2131751154, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        bj9 bj9Var = this.c;
        if (i == 1) {
            sw3 sw3Var = this.d;
            if (sw3Var != null) {
                sw3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.V = 1.0f;
            sw3 sw3Var2 = this.d;
            ww3 ww3Var = this.Q;
            if (ww3Var != null) {
                i3 = ((oo6) ww3Var).v0(this.y);
            } else {
                if (this.r <= 0) {
                    if (bm.R1()) {
                        this.r = bm.M(150.0f);
                    } else {
                        this.r = xi7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (bm.R1()) {
                        i4 = bm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = xi7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = bm.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.K) {
                    i2 = bm.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(bm.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sw3Var2.getLayoutParams();
            layoutParams.height = i3;
            sw3Var2.setLayoutParams(layoutParams);
            if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.T = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.R = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.S = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.R);
            } else if (this.Q != null || (!bm.E && !bm.R1())) {
                d();
                l();
            }
            hva hvaVar = this.f;
            if (hvaVar != null) {
                this.x = i3;
                hvaVar.requestLayout();
                bj9Var.a(2131231511, true);
                y();
            }
            r();
            ww3 ww3Var2 = this.Q;
            sw3 sw3Var3 = this.d;
            if (ww3Var2 != null) {
                sw3Var3.setAlpha(1.0f);
                this.V = 1.0f;
                return;
            }
            sw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.L == 0) {
                bj9Var.a(2131232770, true);
            } else {
                bj9Var.a(2131231519, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.Q == null && (bm.D || bm.E)) {
                this.d.setVisibility(8);
                this.V = 0.0f;
            }
        }
        hva hvaVar2 = this.f;
        if (hvaVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.V = 0.0f;
            }
            hvaVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i6 = this.L) == 2 || i6 == 3) && !bm.E && !bm.R1())) {
            if (z) {
                this.s = i;
                xi7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                xi7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            ww3 ww3Var = this.Q;
            if (ww3Var != null) {
                i4 = ((oo6) ww3Var).v0(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.K) {
                    i3 = bm.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(bm.M(200.0f) + i4, bm.q.y);
                }
            }
            if (this.Q != null) {
                i5 = -1;
            } else {
                i5 = bm.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                hva hvaVar = this.f;
                if (hvaVar != null) {
                    this.x = layoutParams.height;
                    hvaVar.requestLayout();
                    y();
                    if (this.b0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.b0 = this.y;
        if (this.Q != null) {
            y();
            return;
        }
        int i7 = this.H;
        boolean z4 = true;
        rw3 rw3Var = this.a;
        if (i7 == i && this.I == z) {
            if (b()) {
                if (rw3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z5 = this.w;
        if (!rw3Var.isFocused() || i <= 0) {
            z4 = false;
        }
        this.w = z4;
        if (z4 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z5 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.N) {
            this.N = false;
            bm.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        if (i != 2 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public boolean b() {
        return this instanceof dd5;
    }

    public final void d() {
        if (this.R != null) {
            ViewTreeObserver viewTreeObserver = this.S;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.S.removeOnPreDrawListener(this.R);
            }
            this.R = null;
            this.S = null;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            sw3 sw3Var = this.d;
            if (sw3Var != null) {
                sw3Var.Q.m1();
            }
            rw3 rw3Var = this.a;
            if (rw3Var != null) {
                int currentTextColor = rw3Var.getCurrentTextColor();
                rw3Var.setTextColor(-1);
                rw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q != null && this.N) {
            this.N = false;
            bm.r(this.W);
            bm.r(this.P);
        }
    }

    public void g() {
        boolean z;
        sw3 sw3Var = this.d;
        if (sw3Var != null && sw3Var.d1 != njc.t0) {
            this.f.removeView(sw3Var);
            sw3Var = null;
            this.d = null;
        }
        if (sw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        if (i != 2 && i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        sw3 sw3Var2 = new sw3(this, this.h, this.J, context, b, z, this.M, this.a0);
        this.d = sw3Var2;
        sw3Var2.c = this.c0;
        sw3Var2.V0 = this.U;
        sw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new uw3(this));
        this.f.addView(this.d);
    }

    public jw3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.V;
    }

    public a54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        ww3 ww3Var = this.Q;
        if (ww3Var != null) {
            return ((oo6) ww3Var).v0(this.y);
        }
        Point point = bm.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.K) {
            i2 = bm.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(bm.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return qm.f();
    }

    public final void k() {
        sw3 sw3Var;
        if (!this.e && (sw3Var = this.d) != null && sw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            sw3 sw3Var2 = this.d;
            if (sw3Var2 != null) {
                sw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        ww3 ww3Var = this.Q;
        rw3 rw3Var = this.a;
        if (ww3Var != null) {
            ((f32) ((oo6) ww3Var).a).j(rw3Var);
        } else {
            bm.w1(rw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            sw3 sw3Var = this.d;
            if (sw3Var != null && sw3Var.getVisibility() == 0 && !this.N) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ly0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new ni2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            } else {
                k();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            sw3 sw3Var2 = this.d;
            if (sw3Var2 != null) {
                sw3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        if (view == this.d) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        sw3 sw3Var = this.d;
        if (sw3Var != null && sw3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        dv7.e().n(this, dv7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        sw3 sw3Var = this.d;
        if (sw3Var != null) {
            sw3Var.A();
        }
        hva hvaVar = this.f;
        if (hvaVar != null) {
            hvaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        if (this.Q != null) {
            boolean z4 = this.w;
            if (this.a.isFocused() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.w = z2;
            if (z2 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z3 = this.w) && z3 != z4 && !this.e) {
                this.x = 0;
                hva hvaVar = this.f;
                if (hvaVar != null) {
                    hvaVar.requestLayout();
                }
            }
            if (this.w) {
                e();
            }
            if (this.f != null) {
                y();
            }
        }
    }

    public void setEmojiViewCacheType(int i) {
        this.c0 = i;
        sw3 sw3Var = this.d;
        if (sw3Var != null) {
            sw3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        rw3 rw3Var = this.a;
        rw3Var.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
        if (this.L == 0) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        int M2 = bm.M(f);
        if (z) {
            if (kh6.a0) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(40.0f);
            }
            rw3Var.setPadding(i2, 0, M, M2);
            return;
        }
        rw3Var.setPadding(0, 0, 0, M2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.a.setFilters(inputFilterArr);
    }

    @Override
    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setKeyboardHost(ww3 ww3Var) {
        this.Q = ww3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(hva hvaVar) {
        hva hvaVar2 = this.f;
        if (hvaVar2 != null) {
            hvaVar2.r.remove(this);
        }
        this.f = hvaVar;
        hvaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        rw3 rw3Var = this.a;
        int inputType = rw3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (rw3Var.getInputType() != i) {
            rw3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.F = true;
        l();
    }

    public final void v() {
        this.F = false;
        if (this.G) {
            this.G = false;
            rw3 rw3Var = this.a;
            rw3Var.requestFocus();
            ww3 ww3Var = this.Q;
            if (ww3Var != null) {
                ((f32) ((oo6) ww3Var).a).w(rw3Var);
            } else {
                bm.H3(rw3Var);
            }
            if (!bm.D && !this.w && !bm.E && !bm.R1()) {
                this.N = true;
                x();
                qw3 qw3Var = this.P;
                bm.r(qw3Var);
                bm.g3(qw3Var, 100L);
            }
        }
    }

    public boolean w(int i) {
        return true;
    }

    public final void y() {
        this.f.getHeight();
    }

    public final void z() {
        int i;
        x();
        boolean z = false;
        if (!bm.D && !this.F) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        rw3 rw3Var = this.a;
        rw3Var.requestFocus();
        ww3 ww3Var = this.Q;
        if (ww3Var != null) {
            ((f32) ((oo6) ww3Var).a).w(rw3Var);
        } else {
            bm.H3(rw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        ww3 ww3Var2 = this.Q;
        qw3 qw3Var = this.P;
        if (ww3Var2 != null) {
            if (rw3Var.isFocused() && ((f32) ((oo6) this.Q).a).G) {
                z = true;
            }
            this.w = z;
            if (!bm.D && !z) {
                this.N = true;
                ed3 ed3Var = this.W;
                bm.r(ed3Var);
                bm.g3(ed3Var, 1500L);
                if (!bm.E && !bm.R1()) {
                    bm.r(qw3Var);
                    bm.g3(qw3Var, 100L);
                }
            }
        } else if (!bm.D && !this.w && !bm.E && !bm.R1()) {
            this.N = true;
            bm.r(qw3Var);
            bm.g3(qw3Var, 100L);
        }
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(vw3 vw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, sw3 sw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public xw3(Context context, rz0 rz0Var, eb2 eb2Var) {
        this(context, rz0Var, eb2Var, 0, false, null);
    }
}
