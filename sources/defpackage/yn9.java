package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class yn9 implements View.OnClickListener {
    public final byte a;
    public final bo9 b;

    public yn9(bo9 bo9Var, byte b) {
        this.a = b;
        this.b = bo9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        xk0 xk0Var;
        xk0 xk0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final bo9 bo9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (bo9Var.O != null && bo9Var.a != null) {
                    List o = bo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final t37 t37Var = (t37) o.get(indexOf);
                        hx5 A = bo9Var.O.a.p3.A((View) arrayList.get(indexOf));
                        if (t37Var.n) {
                            i = 2131232385;
                            i2 = 2131751387;
                        } else {
                            i = 2131232384;
                            i2 = 2131751111;
                        }
                        A.b(i, ue6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b2 = r3;
                                t37 t37Var2 = t37Var;
                                bo9 bo9Var2 = bo9Var;
                                switch (b2) {
                                    case 0:
                                        xm9 xm9Var = bo9Var2.O;
                                        if (xm9Var != null && (xk0Var3 = bo9Var2.a) != null) {
                                            en9 en9Var = xm9Var.a;
                                            rl9 rl9Var = en9Var.R3;
                                            if (rl9Var != null) {
                                                rl9Var.d();
                                            }
                                            t37Var2.n = !t37Var2.n;
                                            TL_iv.PageBlock P3 = en9.P3(xk0Var3, t37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = t37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = t37Var2.n;
                                            }
                                            en9Var.u4(xk0Var3);
                                            rl9 rl9Var2 = en9Var.R3;
                                            if (rl9Var2 != null) {
                                                rl9Var2.h();
                                            }
                                            en9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        xm9 xm9Var2 = bo9Var2.O;
                                        if (xm9Var2 != null && (xk0Var4 = bo9Var2.a) != null) {
                                            xm9Var2.a.t2(xk0Var4, t37Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        A.b(2131232116, ue6.M0(2131751555, null), new Runnable() {
                            @Override
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b2 = r3;
                                t37 t37Var2 = t37Var;
                                bo9 bo9Var2 = bo9Var;
                                switch (b2) {
                                    case 0:
                                        xm9 xm9Var = bo9Var2.O;
                                        if (xm9Var != null && (xk0Var3 = bo9Var2.a) != null) {
                                            en9 en9Var = xm9Var.a;
                                            rl9 rl9Var = en9Var.R3;
                                            if (rl9Var != null) {
                                                rl9Var.d();
                                            }
                                            t37Var2.n = !t37Var2.n;
                                            TL_iv.PageBlock P3 = en9.P3(xk0Var3, t37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = t37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = t37Var2.n;
                                            }
                                            en9Var.u4(xk0Var3);
                                            rl9 rl9Var2 = en9Var.R3;
                                            if (rl9Var2 != null) {
                                                rl9Var2.h();
                                            }
                                            en9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        xm9 xm9Var2 = bo9Var2.O;
                                        if (xm9Var2 != null && (xk0Var4 = bo9Var2.a) != null) {
                                            xm9Var2.a.t2(xk0Var4, t37Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        A.d0(0.0f, -gl.M(38.0f));
                        if (bo9Var.I) {
                            A.u = false;
                            A.v = true;
                            A.s = (short) 0;
                        }
                        A.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xm9 xm9Var = bo9Var.O;
                if (xm9Var != null && (xk0Var = bo9Var.a) != null) {
                    en9 en9Var = xm9Var.a;
                    en9Var.j4 = xk0Var;
                    en9Var.p3.c(0);
                    return;
                }
                return;
            default:
                xm9 xm9Var2 = bo9Var.O;
                if (xm9Var2 != null && (xk0Var2 = bo9Var.a) != null) {
                    en9 en9Var2 = xm9Var2.a;
                    if (en9.D3(xk0Var2.b)) {
                        rl9 rl9Var = en9Var2.R3;
                        if (rl9Var != null) {
                            rl9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> i3 = en9.i3(xk0Var2.b);
                        TL_iv.PageBlock pageBlock = xk0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockcollage.items = i3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = i3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        xk0Var2.b = pageblockslideshow;
                        rl9 rl9Var2 = en9Var2.R3;
                        if (rl9Var2 != null) {
                            rl9Var2.h();
                        }
                        View I1 = en9Var2.I1(xk0Var2);
                        if (I1 instanceof bo9) {
                            bo9 bo9Var2 = (bo9) I1;
                            ValueAnimator valueAnimator = bo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                bo9Var2.j0 = null;
                            }
                            if (bo9Var2.getParent() != null) {
                                bo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = bo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                bo9Var2.i0 = null;
                            }
                            bo9Var2.a0 = 0;
                            bo9Var2.b0 = 0.0f;
                            bo9Var2.q(true);
                            bo9Var2.requestLayout();
                            bo9Var2.invalidate();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
