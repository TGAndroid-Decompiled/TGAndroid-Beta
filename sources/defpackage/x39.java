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
public abstract class x39 extends FrameLayout implements uv7 {
    public final qs0 a;
    public final sff b;
    public final sdb c;
    public final w39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final qy8 x;

    public x39(Context context, sdb sdbVar, final ewf ewfVar, wie wieVar) {
        super(context);
        this.w = new Rect();
        this.c = sdbVar;
        Objects.requireNonNull(sdbVar);
        this.x = new qy8(sdbVar, (byte) 9);
        final noa noaVar = (noa) this;
        qs0 qs0Var = new qs0(noaVar, context, wieVar, ewfVar, (byte) 2);
        this.a = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        w39 w39Var = new w39(noaVar);
        this.d = w39Var;
        w39Var.a = sdbVar.a();
        qs0Var.setAdapter(w39Var);
        qs0Var.setTranslationY(nm.M(42.0f));
        sff l = qs0Var.l(10, true);
        this.b = l;
        l.i(aje.pi, aje.A6, aje.ni, aje.qi, aje.m8);
        l.r = 12;
        l.setPreTabClick(new x7f() {
            @Override
            public final Object h(Integer num, Object obj) {
                deb storiesController;
                byte b = r3;
                final ewf ewfVar2 = ewfVar;
                noa noaVar2 = noaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (noaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qk.P((Context) ewfVar2.b, (e) ewfVar2.c, (wie) ewfVar2.d, new saa(ewfVar2, (byte) 4));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !noaVar2.f) {
                            uqa uqaVar = (uqa) ewfVar2.e;
                            e eVar = uqaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = uqaVar.getStoriesController();
                            if (storiesController.h(uqaVar.c1)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new f29(ewfVar2));
                                K.b(2131231776, ki6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                uqaVar.h(new ph8(K, (byte) 18), eVar, uqaVar.c1, intValue);
                                K.b(2131232131, ki6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, ki6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, ki6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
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
        l.setOnTabLongClick(new x7f() {
            @Override
            public final Object h(Integer num, Object obj) {
                deb storiesController;
                byte b = r3;
                final ewf ewfVar2 = ewfVar;
                noa noaVar2 = noaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (noaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qk.P((Context) ewfVar2.b, (e) ewfVar2.c, (wie) ewfVar2.d, new saa(ewfVar2, (byte) 4));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !noaVar2.f) {
                            uqa uqaVar = (uqa) ewfVar2.e;
                            e eVar = uqaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = uqaVar.getStoriesController();
                            if (storiesController.h(uqaVar.c1)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new f29(ewfVar2));
                                K.b(2131231776, ki6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                uqaVar.h(new ph8(K, (byte) 18), eVar, uqaVar.c1, intValue);
                                K.b(2131232131, ki6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, ki6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, ki6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b2) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                return;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                return;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                return;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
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
        addView(l, nqh.e(-1, 42, 48));
        e(!sdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((xdb) obj).a));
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
        sff sffVar = this.b;
        if (sffVar != null) {
            i = sffVar.getCurrentTabId();
        } else {
            i = 0;
        }
        sdb sdbVar = this.c;
        boolean a = sdbVar.a();
        w39 w39Var = this.d;
        w39Var.a = a;
        this.a.n(true);
        e(!sdbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (w39Var.i(i2) != -1) {
                nm.i3(new u39(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (sffVar != null && i > 0 && sdbVar.b(i) == null) {
            sffVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            sff sffVar = this.b;
            sffVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            uqa uqaVar = ((noa) this).y;
            uqaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            uqaVar.M1(true);
            uqaVar.X0();
            if (!z) {
                nm.r(this.x);
                int currentPosition = sffVar.getCurrentPosition();
                w39 w39Var = this.d;
                int f = w39Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sdb sdbVar = this.c;
                if (!z2) {
                    if (z3) {
                        sdbVar.e(this.h);
                    }
                } else if (z3) {
                    sdbVar.f();
                    sdbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.n(z5);
                int i = w39Var.i(f);
                sffVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(h63.h);
        this.n.addUpdateListener(new py8(this, (byte) 4));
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
        sdb sdbVar = this.c;
        yv7.f(sdbVar.a).b(this, yv7.p3);
        if (this.s != sdbVar.h.isEmpty() && this.d.a == sdbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.c.a).n(this, yv7.p3);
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
            nm.i3(new u39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
