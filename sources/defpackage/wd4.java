package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
public abstract class wd4 extends FrameLayout implements zxb {
    public int E;
    public final cyb a;
    public int b;
    public final kt7 c;
    public final FrameLayout d;
    public final ok2 e;
    public final mi7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public wd4(Context context, kt7 kt7Var, cyb cybVar, mi7 mi7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = kt7Var;
        this.f = mi7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(kt7Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = bm.M(20.0f);
        int i2 = gyb.X5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i2, cybVar));
        ezb M2 = izb.M(i2);
        frameLayout.setBackground(Y);
        r4 r4Var = null;
        izb.j(frameLayout, Y, M2, null, cybVar);
        frameLayout.setElevation(bm.M(4.0f));
        addView(frameLayout, l3f.e(40, 40, 49));
        ok2 ok2Var = new ok2(context);
        this.e = ok2Var;
        float f = ok2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        mk2 mk2Var = ok2Var.a;
        mk2Var.h = f2;
        mk2Var.b.setStrokeWidth(f2);
        mk2Var.q = 7.5f * f;
        mk2Var.a(0);
        mk2Var.r = (int) (10.0f * f);
        mk2Var.s = (int) (5.0f * f);
        ok2Var.invalidateSelf();
        float M3 = bm.M(2.25f);
        mk2Var.h = M3;
        mk2Var.b.setStrokeWidth(M3);
        ok2Var.invalidateSelf();
        this.a = cybVar;
        int u0 = gyb.u0(gyb.xi, cybVar);
        this.b = u0;
        mk2Var.i = new int[]{u0};
        mk2Var.a(0);
        mk2Var.a(0);
        ok2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ok2Var);
        frameLayout.addView(imageView, l3f.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = ki6.M0(2131745982, null);
        v64 v64Var = new v64((et7) this, mi7Var, (byte) 1);
        ArrayList f3 = vrc.f(kt7Var);
        int i3 = 0;
        while (true) {
            if (i3 < f3.size()) {
                if (TextUtils.equals(M0, ((AccessibilityNodeInfo.AccessibilityAction) ((s4) f3.get(i3)).a).getLabel())) {
                    i = ((s4) f3.get(i3)).a();
                    break;
                }
                i3++;
            } else {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = vrc.d;
                    if (i5 >= 32 || i4 != -1) {
                        break;
                    }
                    int i6 = iArr[i5];
                    boolean z2 = true;
                    for (int i7 = 0; i7 < f3.size(); i7++) {
                        if (((s4) f3.get(i7)).a() != i6) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        i4 = i6;
                    }
                    i5++;
                }
                i = i4;
            }
        }
        if (i != -1) {
            s4 s4Var = new s4(null, i, M0, v64Var, null);
            View.AccessibilityDelegate e = vrc.e(kt7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            vrc.l(kt7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = vrc.f(kt7Var);
            int i8 = 0;
            while (true) {
                if (i8 >= f4.size()) {
                    break;
                } else if (((s4) f4.get(i8)).a() == a) {
                    f4.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            vrc.f(kt7Var).add(s4Var);
            vrc.h(0, kt7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.E = -1;
        getParent().requestDisallowInterceptTouchEvent(false);
        if (z) {
            setRefreshing(true);
            this.f.run();
            return;
        }
        setRefreshing(false);
    }

    public final void b() {
        FrameLayout frameLayout = this.d;
        frameLayout.setVisibility(4);
        frameLayout.setTranslationY(-bm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ok2 ok2Var = this.e;
            if (!ok2Var.d.isRunning()) {
                ok2Var.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        this.e.stop();
        this.d.animate().cancel();
        this.c.animate().cancel();
        this.w = false;
        this.x = false;
        this.E = -1;
        if (!this.y) {
            b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.E);
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3 && actionMasked != 5 && actionMasked != 6) {
                    return true;
                }
                a(false);
                return true;
            } else if (findPointerIndex < 0) {
                a(false);
                return true;
            } else {
                this.s = Math.min(bm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / bm.M(48.0f)));
                frameLayout.setTranslationY((this.s - bm.M(40.0f)) / 2.0f);
                kt7 kt7Var = this.c;
                kt7Var.animate().cancel();
                kt7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / bm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                ok2 ok2Var = this.e;
                mk2 mk2Var = ok2Var.a;
                mk2 mk2Var2 = ok2Var.a;
                if (!mk2Var.n) {
                    mk2Var.n = true;
                }
                ok2Var.invalidateSelf();
                if (max != mk2Var2.p) {
                    mk2Var2.p = max;
                }
                ok2Var.invalidateSelf();
                mk2Var2.e = 0.0f;
                mk2Var2.f = 0.8f * max;
                ok2Var.invalidateSelf();
                mk2Var2.g = ds1.j(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - bm.M(72.0f)) / bm.M(80.0f));
                ok2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= bm.M(72.0f)) {
            z = true;
        }
        a(z);
        return true;
    }

    public void setIndicatorTop(int i) {
        FrameLayout frameLayout = this.d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.topMargin == i) {
            return;
        }
        layoutParams.topMargin = i;
        frameLayout.requestLayout();
    }

    public void setRefreshing(boolean z) {
        boolean z2 = this.y;
        this.y = z;
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        kt7 kt7Var = this.c;
        kt7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(bm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            kt7Var.animate().translationY(bm.M(72.0f)).setDuration(180L).start();
            return;
        }
        kt7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-bm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new wy3(this, (byte) 16)).start();
    }

    @Override
    public final void updateColors() {
        ok2 ok2Var = this.e;
        if (ok2Var != null) {
            try {
                int u0 = gyb.u0(gyb.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    mk2 mk2Var = ok2Var.a;
                    mk2Var.i = iArr;
                    mk2Var.a(0);
                    mk2Var.a(0);
                    ok2Var.invalidateSelf();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
