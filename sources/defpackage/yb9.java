package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public abstract class yb9 extends FrameLayout implements r28 {
    public final st0 a;
    public final n4d b;
    public final job c;
    public final xb9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final s69 x;

    public yb9(Context context, job jobVar, final fya fyaVar, z6c z6cVar) {
        super(context);
        this.w = new Rect();
        this.c = jobVar;
        Objects.requireNonNull(jobVar);
        this.x = new s69(jobVar, (byte) 8);
        final gya gyaVar = (gya) this;
        st0 st0Var = new st0(gyaVar, context, z6cVar, fyaVar, (byte) 2);
        this.a = st0Var;
        st0Var.setAllowDisallowInterceptTouch(true);
        xb9 xb9Var = new xb9(gyaVar);
        this.d = xb9Var;
        xb9Var.a = jobVar.a();
        st0Var.setAdapter(xb9Var);
        st0Var.setTranslationY(cn.M(42.0f));
        n4d m = st0Var.m(10, true);
        this.b = m;
        m.i(d7c.pi, d7c.A6, d7c.ni, d7c.qi, d7c.m8);
        m.r = 12;
        m.setPreTabClick(new wwc() {
            @Override
            public final Object i(Integer num, Object obj) {
                uob storiesController;
                byte b = r3;
                final fya fyaVar2 = fyaVar;
                gya gyaVar2 = gyaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (gyaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            el.P(fyaVar2.a, fyaVar2.b, fyaVar2.c, new cka(fyaVar2, (byte) 4));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gyaVar2.f) {
                            final int intValue = num.intValue();
                            a1b a1bVar = fyaVar2.d;
                            e eVar = a1bVar.k1;
                            storiesController = a1bVar.getStoriesController();
                            if (storiesController.h(a1bVar.c1)) {
                                d76 K = d76.K(eVar, view);
                                K.Z(new da9(fyaVar2));
                                K.b(2131231776, uo6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                a1bVar.h(new dv8(K, (byte) 18), eVar, a1bVar.c1, intValue);
                                K.b(2131232131, uo6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, uo6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, uo6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        m.setOnTabLongClick(new wwc() {
            @Override
            public final Object i(Integer num, Object obj) {
                uob storiesController;
                byte b = r3;
                final fya fyaVar2 = fyaVar;
                gya gyaVar2 = gyaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (gyaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            el.P(fyaVar2.a, fyaVar2.b, fyaVar2.c, new cka(fyaVar2, (byte) 4));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gyaVar2.f) {
                            final int intValue = num.intValue();
                            a1b a1bVar = fyaVar2.d;
                            e eVar = a1bVar.k1;
                            storiesController = a1bVar.getStoriesController();
                            if (storiesController.h(a1bVar.c1)) {
                                d76 K = d76.K(eVar, view);
                                K.Z(new da9(fyaVar2));
                                K.b(2131231776, uo6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                a1bVar.h(new dv8(K, (byte) 18), eVar, a1bVar.c1, intValue);
                                K.b(2131232131, uo6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, uo6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, uo6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b2) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                return;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                return;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                return;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(m, eff.e(-1, 42, 48));
        e(!jobVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((oob) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        if (this.f && (arrayList = this.h) != null && !arrayList.equals(getAlbumIds())) {
            return true;
        }
        return false;
    }

    public final void b() {
        int i;
        n4d n4dVar = this.b;
        if (n4dVar != null) {
            i = n4dVar.getCurrentTabId();
        } else {
            i = 0;
        }
        job jobVar = this.c;
        boolean a = jobVar.a();
        xb9 xb9Var = this.d;
        xb9Var.a = a;
        this.a.n(true);
        e(!jobVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (xb9Var.i(i2) != -1) {
                cn.h3(new vb9(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (n4dVar != null && i > 0 && jobVar.b(i) == null) {
            n4dVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            n4d n4dVar = this.b;
            n4dVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            a1b a1bVar = ((gya) this).y;
            a1bVar.setReorderSaveShown(z4);
            boolean z5 = true;
            a1bVar.L1(true);
            a1bVar.W0();
            if (!z) {
                cn.r(this.x);
                int currentPosition = n4dVar.getCurrentPosition();
                xb9 xb9Var = this.d;
                int f = xb9Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                job jobVar = this.c;
                if (!z2) {
                    if (z3) {
                        jobVar.e(this.h);
                    }
                } else if (z3) {
                    jobVar.f();
                    jobVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.n(z5);
                int i = xb9Var.i(f);
                n4dVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
            b();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.s && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        if (this.s == z && !z3) {
            return;
        }
        this.s = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.r = f;
            c();
            return;
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.n = ofFloat;
        ofFloat.setDuration(480L);
        this.n.setInterpolator(k93.h);
        this.n.addUpdateListener(new j69(this, (byte) 4));
        this.n.start();
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.r;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        job jobVar = this.c;
        v28.f(jobVar.a).b(this, v28.p3);
        if (this.s != jobVar.h.isEmpty() && this.d.a == jobVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.c.a).n(this, v28.p3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            cn.h3(new vb9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
