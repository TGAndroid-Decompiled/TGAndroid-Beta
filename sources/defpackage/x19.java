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
public abstract class x19 extends FrameLayout implements nt7 {
    public final sr0 a;
    public final lqc b;
    public final bdb c;
    public final w19 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final vj8 x;

    public x19(Context context, bdb bdbVar, final cna cnaVar) {
        super(context);
        this.w = new Rect();
        this.c = bdbVar;
        Objects.requireNonNull(bdbVar);
        this.x = new vj8(bdbVar, (byte) 25);
        final dna dnaVar = (dna) this;
        sr0 sr0Var = new sr0(dnaVar, context, cnaVar, (byte) 2);
        this.a = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        w19 w19Var = new w19(dnaVar);
        this.d = w19Var;
        w19Var.a = bdbVar.a();
        sr0Var.setAdapter(w19Var);
        sr0Var.setTranslationY(pl.M(42.0f));
        lqc k = sr0Var.k(10, true);
        this.b = k;
        k.h(lvb.xi, lvb.G6, lvb.vi, lvb.yi, lvb.s8);
        k.r = 12;
        k.setPreTabClick(new zjc() {
            @Override
            public final Object g(Integer num, Object obj) {
                mdb storiesController;
                byte b = r3;
                final cna cnaVar2 = cnaVar;
                dna dnaVar2 = dnaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (dnaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            rj.P(cnaVar2.a, cnaVar2.b, cnaVar2.c, new pl9(cnaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !dnaVar2.f) {
                            final int intValue = num.intValue();
                            bqa bqaVar = cnaVar2.d;
                            e eVar = bqaVar.y1;
                            storiesController = bqaVar.getStoriesController();
                            if (storiesController.h(bqaVar.m1)) {
                                ny5 K = ny5.K(eVar, view);
                                K.Z(new f09(cnaVar2));
                                K.b(2131231770, ag6.M0(2131744396, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                bqaVar.h(new vp8(K, (byte) 17), eVar, bqaVar.m1, intValue);
                                K.b(2131232124, ag6.M0(2131744391, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232805, ag6.M0(2131744388, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ag6.M0(2131744394, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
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
        k.setOnTabLongClick(new zjc() {
            @Override
            public final Object g(Integer num, Object obj) {
                mdb storiesController;
                byte b = r3;
                final cna cnaVar2 = cnaVar;
                dna dnaVar2 = dnaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (dnaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            rj.P(cnaVar2.a, cnaVar2.b, cnaVar2.c, new pl9(cnaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !dnaVar2.f) {
                            final int intValue = num.intValue();
                            bqa bqaVar = cnaVar2.d;
                            e eVar = bqaVar.y1;
                            storiesController = bqaVar.getStoriesController();
                            if (storiesController.h(bqaVar.m1)) {
                                ny5 K = ny5.K(eVar, view);
                                K.Z(new f09(cnaVar2));
                                K.b(2131231770, ag6.M0(2131744396, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                bqaVar.h(new vp8(K, (byte) 17), eVar, bqaVar.m1, intValue);
                                K.b(2131232124, ag6.M0(2131744391, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232805, ag6.M0(2131744388, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, ag6.M0(2131744394, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b2) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                return;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                return;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                return;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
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
        addView(k, j0f.e(-1, 42, 48));
        e(!bdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((gdb) obj).a));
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
        lqc lqcVar = this.b;
        if (lqcVar != null) {
            i = lqcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        bdb bdbVar = this.c;
        boolean a = bdbVar.a();
        w19 w19Var = this.d;
        w19Var.a = a;
        this.a.l(true);
        e(!bdbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (w19Var.i(i2) != -1) {
                pl.f3(new v19(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (lqcVar != null && i > 0 && bdbVar.b(i) == null) {
            lqcVar.e(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            lqc lqcVar = this.b;
            lqcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            bqa bqaVar = ((dna) this).y;
            bqaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            bqaVar.L1(true);
            bqaVar.U0();
            if (!z) {
                pl.r(this.x);
                int currentPosition = lqcVar.getCurrentPosition();
                w19 w19Var = this.d;
                int f = w19Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                bdb bdbVar = this.c;
                if (!z2) {
                    if (z3) {
                        bdbVar.e(this.h);
                    }
                } else if (z3) {
                    bdbVar.f();
                    bdbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = w19Var.i(f);
                lqcVar.f(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(j63.h);
        this.n.addUpdateListener(new pd6(this, (byte) 28));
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
        bdb bdbVar = this.c;
        rt7.f(bdbVar.a).b(this, rt7.m3);
        if (this.s != bdbVar.h.isEmpty() && this.d.a == bdbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.c.a).n(this, rt7.m3);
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
            pl.f3(new v19(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
