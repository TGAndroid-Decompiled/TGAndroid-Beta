package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public class y89 extends e {
    public boolean E;
    public boolean F;
    public p89 G;
    public boolean H;
    public final t89 I;
    public int J;
    public final Paint K;
    public float L;
    public final int[] M;
    public final int[] N;
    public LinearGradient O;
    public final Paint P;
    public final Matrix Q;
    public final Paint R;
    public final RectF S;
    public final float[] T;
    public final int[] U;
    public final int[] V;
    public LinearGradient W;
    public int X;
    public int Y;
    public int Z;
    public long a;
    public e89 a0;
    public long b;
    public int b0;
    public w64 c;
    public int c0;
    public m99 d;
    public int d0;
    public c99 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public w89 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final rv9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public o14 y;

    public y89(Bundle bundle) {
        super(bundle);
        this.I = new t89(this, (byte) 0);
        this.K = new Paint();
        this.L = Float.NaN;
        this.M = new int[2];
        this.N = new int[2];
        this.P = new Paint();
        this.Q = new Matrix();
        this.R = new Paint(1);
        this.S = new RectF();
        this.T = new float[2];
        this.U = new int[2];
        this.V = new int[2];
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.h0 = new Paint();
        this.i0 = new RectF();
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new Path();
        this.n0 = new RectF();
        this.p0 = new rv9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void b0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                b0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void e0(e eVar) {
        zb1.k0(eVar.getParentActivity(), 1, new qd(eVar.getCurrentAccount(), eVar, (byte) 13));
    }

    public static LinearGradient k0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float z2 = n4c.z(f, 2.0f, 3.0f, f * f);
            if (!z) {
                z2 = 1.0f - z2;
            }
            iArr[i] = ((int) ((z2 * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            bm.k3(parentActivity, false);
            bm.q3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void c0(AnimatorSet animatorSet) {
        n0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = uv7.f(i).p(null, -1, z);
        this.Y = uv7.e().p(null, -1, z);
        animatorSet.start();
    }

    @Override
    public final boolean canBeginSlide() {
        return false;
    }

    @Override
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        p89 p89Var = this.G;
        if (p89Var != null) {
            p89Var.g();
            this.G = null;
        }
        c99 c99Var = this.e;
        if (c99Var != null) {
            c99Var.l();
            this.e = null;
        }
        super.clearViews();
        m99 m99Var = this.d;
        if (m99Var != null) {
            m99Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.a0 = null;
    }

    @Override
    public final a createActionBar(Context context) {
        return null;
    }

    @Override
    public final android.view.View createView(android.content.Context r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y89.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        m99 m99Var;
        if (this.h != null && (m99Var = this.d) != null && m99Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - bm.M(10.0f)));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
            if (layoutParams.height != max || layoutParams.leftMargin != r2 || layoutParams.rightMargin != width) {
                layoutParams.height = max;
                layoutParams.leftMargin = r2;
                layoutParams.rightMargin = width;
                this.h.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        s35 s35Var = new s35(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!s35Var.j2) {
            s35Var.j2 = true;
            s8b s8bVar = s35Var.m2;
            if (s8bVar != null && (s8bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) s35Var.m2.getParent();
                int indexOfChild = viewGroup.indexOfChild(s35Var.m2);
                viewGroup.removeView(s35Var.m2);
                s8b s8bVar2 = new s8b(s35Var.getContext(), 250, 2);
                s35Var.m2 = s8bVar2;
                viewGroup.addView(s8bVar2, indexOfChild, l3f.c(-1.0f, -1));
            }
            id6 id6Var = s35Var.n2;
            if (id6Var != null) {
                String M0 = ki6.M0(2131750237, null);
                k31 k31Var = s35Var.a2;
                k31Var.setText(M0);
                k31Var.setBreakStrategy(2);
                id6Var.setVisibility(8);
            }
            s35Var.P1.O(false);
        }
        s35Var.show();
    }

    public final void g0() {
        if (this.G == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.k7);
            rectF2.set(this.d.h7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - bm.M(20.0f), (this.f.getHeight() / 2.0f) - bm.M(20.0f), (this.f.getWidth() / 2.0f) + bm.M(20.0f), (this.f.getHeight() / 2.0f) + bm.M(20.0f));
            }
            this.d.setScanHidden(true);
            p89 p89Var = new p89(getParentActivity(), rectF, rectF2, new u89(this, (byte) 0));
            this.G = p89Var;
            p89Var.setButtonLabel(ki6.M0(2131746112, null));
            p89 p89Var2 = this.G;
            p89Var2.setOnGallery(new zz8(this, p89Var2, (byte) 17));
            this.f.addView(this.G, l3f.c(-1.0f, -1));
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0(float f, float f2, boolean z) {
        int i;
        int i2;
        w89 w89Var = this.h;
        if (!z) {
            if (w89Var != null && w89Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            o14 o14Var = this.y;
            if (o14Var != null && o14Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (w89Var == null) {
            if (getParentActivity() != null) {
                w89 w89Var2 = new w89(this, getParentActivity(), this.currentAccount, new v89(this));
                this.h = w89Var2;
                w89Var2.setOutlineProvider(new x89(this, (byte) 0));
                this.h.setClipToOutline(true);
                o14 o14Var2 = new o14(getParentActivity(), new lv8(this, (byte) 2));
                this.y = o14Var2;
                o14Var2.b = this.h;
                this.d.setOnPicksChanged(new t89(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, l3f.e(-1, -1, 48));
                d0();
                this.f.post(new t89(this, (byte) 2));
            } else {
                return;
            }
        }
        d0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = layoutParams.leftMargin;
        int i5 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, l3f.e(-1, -1, 48));
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        if (layoutParams2.height != i3 || layoutParams2.leftMargin != i4 || layoutParams2.rightMargin != i5) {
            layoutParams2.height = i3;
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            this.y.setLayoutParams(layoutParams2);
        }
        this.y.setTranslationY(f);
        this.y.setAlpha(f2);
        this.y.invalidateOutline();
        this.y.invalidate();
        if (this.y.getVisibility() != 0) {
            this.y.setVisibility(0);
        }
        int t0 = this.d.t0();
        k99 k99Var = this.d.n;
        if (k99Var != null) {
            i = k99Var.h;
        } else {
            i = 872415231;
        }
        int i6 = t0 ^ i;
        if (this.h.getTranslationY() != f || i6 != this.J) {
            this.h.setTranslationY(f);
            this.J = i6;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        w89 w89Var3 = this.h;
        m99 m99Var = this.d;
        k99 k99Var2 = m99Var.n;
        if (k99Var2 != null) {
            i2 = k99Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != m99Var.c2) {
            m99Var.c2 = i2;
            m99Var.d2 = (hp2.f(0.13f, -1, m99.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        w89Var3.setHeaderColor(m99Var.d2);
        if (this.h.getVisibility() != 0) {
            w89 w89Var4 = this.h;
            if (w89Var4.K) {
                w89Var4.K = false;
                w89Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.r0) {
            m0();
        }
    }

    public final void i0() {
        m99 m99Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (m99Var = this.d) != null && m99Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.F = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new zz8(this, T0, (byte) 16));
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(String str) {
        m99 m99Var;
        Uri uri;
        if (getParentActivity() != null && (m99Var = this.d) != null && m99Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = bm.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
            } else {
                uri = null;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            if (uri != null) {
                intent.setType("image/*");
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.addFlags(1);
            } else if (!TextUtils.isEmpty(str)) {
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str);
            } else {
                return;
            }
            try {
                getParentActivity().startActivity(Intent.createChooser(intent, ki6.M0(2131748891, null)));
            } catch (ActivityNotFoundException e) {
                cg4.g(e, true);
            }
        }
    }

    public final void l0(Canvas canvas, View view, float f, float f2, float f3) {
        int i;
        if (this.a0 != null && this.d != null) {
            float f4 = this.b0;
            RectF rectF = this.i0;
            rectF.set(f + f4, this.c0 + 0.0f, f2 - f4, f3 - this.d0);
            canvas.save();
            this.m0.rewind();
            this.m0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.m0);
            int[] iArr = this.j0;
            view.getLocationOnScreen(iArr);
            m99 m99Var = this.d;
            int[] iArr2 = this.l0;
            m99Var.getLocationOnScreen(iArr2);
            float max = Math.max(0.01f, view.getScaleX());
            canvas.translate(f, 0.0f);
            float f5 = 1.0f / max;
            canvas.scale(f5, f5);
            float f6 = (rectF.left - f) * max;
            float f7 = (rectF.top - 0.0f) * max;
            float f8 = (rectF.right - f) * max;
            float f9 = (rectF.bottom - 0.0f) * max;
            RectF rectF2 = this.n0;
            rectF2.set(f6, f7, f8, f9);
            m99 m99Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = m99Var2.A1;
            paint.setColor(m99Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.o0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.o0 = paint2;
            }
            k99 k99Var = this.d.n;
            if (k99Var != null) {
                i = k99Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
        }
    }

    public final void m0() {
        w89 w89Var;
        if (this.r0 || (w89Var = this.h) == null) {
            return;
        }
        i89 tabs = w89Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(bm.M(20.0f));
        float[] fArr = psd.a[0];
        int ceil = (int) Math.ceil(bm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new se8(this, tabs, (byte) 19);
        tabs.b = new q89(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new x89(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = bm.M(10.0f);
            int M2 = bm.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        e89 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new r89(this, grid, tabs);
        grid.g3 = new l13(this, grid, (byte) 2);
        o14 o14Var = this.y;
        if (o14Var.U != grid) {
            o14Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.k(new br2(o14Var, (byte) 10));
        }
        int M3 = bm.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, bm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        o0();
        grid.setClipToPadding(false);
        grid.k(new ok1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void n0() {
        if (this.X >= 0) {
            uv7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            uv7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void o0() {
        m99 m99Var;
        float f;
        e89 e89Var = this.a0;
        if (e89Var != null && (m99Var = this.d) != null) {
            if (m99Var.J.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = bm.M(f);
            if (e89Var.getPaddingBottom() != M) {
                e89Var.setPadding(e89Var.getPaddingLeft(), e89Var.getPaddingTop(), e89Var.getPaddingRight(), M);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        p89 p89Var = this.G;
        if (p89Var != null) {
            if (z) {
                p89Var.e();
            }
            return false;
        }
        m99 m99Var = this.d;
        if (m99Var != null) {
            float f = m99Var.l1;
            if (f > 0.5f || m99Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        m99Var.m1 = 0.0f;
                    } else if (m99Var.g1 > 0.5f) {
                        m99Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        long j;
        if (this.d != null && !bm.R1()) {
            this.d.setRevealOpening(z);
            m99 m99Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            m99Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new h29(this, (byte) 5));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new nx(this, z, runnable, (byte) 9));
            bm.f3(new zz8(this, animatorSet, (byte) 15));
            return animatorSet;
        }
        return null;
    }

    @Override
    public final boolean onFragmentCreate() {
        long j;
        long j2;
        boolean z;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            j = bundle.getLong("user_id");
        } else {
            j = 0;
        }
        this.a = j;
        Bundle bundle2 = this.arguments;
        if (bundle2 != null) {
            j2 = bundle2.getLong("chat_id");
        } else {
            j2 = 0;
        }
        this.b = j2;
        Bundle bundle3 = this.arguments;
        if (bundle3 != null && bundle3.getBoolean("immediate") && joa.o() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        n0();
        w64 w64Var = this.c;
        if (w64Var != null) {
            w28 w28Var = (w28) w64Var.a;
            if (w28Var.b.remove(w64Var)) {
                w28Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        p89 p89Var = this.G;
        if (p89Var != null) {
            p89Var.g();
            this.G = null;
        }
        c99 c99Var = this.e;
        if (c99Var != null) {
            c99Var.l();
            this.e = null;
        }
        m99 m99Var = this.d;
        if (m99Var != null) {
            m99Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        p89 p89Var = this.G;
        if (p89Var != null) {
            p89Var.g();
            p89 p89Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(p89Var2);
            }
            if (this.G == p89Var2) {
                this.G = null;
            }
            m99 m99Var = this.d;
            if (m99Var != null) {
                m99Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && Build.VERSION.SDK_INT >= 29 && this.s0 != null) {
            parentActivity.getWindow().setNavigationBarContrastEnforced(this.s0.booleanValue());
            this.s0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 4) {
            if (iArr.length > 0 && iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.F && z) {
                this.F = false;
                i0();
            }
            this.F = false;
        } else if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                g0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746145, null));
            alertDialog$Builder.j(ki6.M0(2131746942, null), new q89(this));
            alertDialog$Builder.g(ki6.M0(2131751731, null), null);
            int i2 = gyb.F5;
            alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        a0();
        if (getParentActivity() != null) {
            bm.k3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            m99 m99Var = this.d;
            if (m99Var != null) {
                m99Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = y79.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && joa.o() == 2) {
                j = Math.max(0L, Math.round(psd.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            t89 t89Var = this.I;
            frameLayout.removeCallbacks(t89Var);
            this.f.postDelayed(t89Var, j + 680);
        }
    }
}
