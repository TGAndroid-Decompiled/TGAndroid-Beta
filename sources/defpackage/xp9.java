package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class xp9 implements View.OnClickListener {
    public final byte a;
    public final aq9 b;

    public xp9(aq9 aq9Var, byte b) {
        this.a = b;
        this.b = aq9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        kl0 kl0Var;
        kl0 kl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final aq9 aq9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = aq9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (aq9Var.O != null && aq9Var.a != null) {
                    List o = aq9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final y47 y47Var = (y47) o.get(indexOf);
                        ny5 C = aq9Var.O.a.p3.C((View) arrayList.get(indexOf));
                        if (y47Var.n) {
                            i = 2131232385;
                            i2 = 2131751387;
                        } else {
                            i = 2131232384;
                            i2 = 2131751111;
                        }
                        C.b(i, ag6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                kl0 kl0Var3;
                                kl0 kl0Var4;
                                byte b2 = r3;
                                y47 y47Var2 = y47Var;
                                aq9 aq9Var2 = aq9Var;
                                switch (b2) {
                                    case 0:
                                        wo9 wo9Var = aq9Var2.O;
                                        if (wo9Var != null && (kl0Var3 = aq9Var2.a) != null) {
                                            dp9 dp9Var = wo9Var.a;
                                            rn9 rn9Var = dp9Var.R3;
                                            if (rn9Var != null) {
                                                rn9Var.d();
                                            }
                                            y47Var2.n = !y47Var2.n;
                                            TL_iv.PageBlock P3 = dp9.P3(kl0Var3, y47Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = y47Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = y47Var2.n;
                                            }
                                            dp9Var.u4(kl0Var3);
                                            rn9 rn9Var2 = dp9Var.R3;
                                            if (rn9Var2 != null) {
                                                rn9Var2.h();
                                            }
                                            dp9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        wo9 wo9Var2 = aq9Var2.O;
                                        if (wo9Var2 != null && (kl0Var4 = aq9Var2.a) != null) {
                                            wo9Var2.a.t2(kl0Var4, y47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        C.b(2131232116, ag6.M0(2131751555, null), new Runnable() {
                            @Override
                            public final void run() {
                                kl0 kl0Var3;
                                kl0 kl0Var4;
                                byte b2 = r3;
                                y47 y47Var2 = y47Var;
                                aq9 aq9Var2 = aq9Var;
                                switch (b2) {
                                    case 0:
                                        wo9 wo9Var = aq9Var2.O;
                                        if (wo9Var != null && (kl0Var3 = aq9Var2.a) != null) {
                                            dp9 dp9Var = wo9Var.a;
                                            rn9 rn9Var = dp9Var.R3;
                                            if (rn9Var != null) {
                                                rn9Var.d();
                                            }
                                            y47Var2.n = !y47Var2.n;
                                            TL_iv.PageBlock P3 = dp9.P3(kl0Var3, y47Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = y47Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = y47Var2.n;
                                            }
                                            dp9Var.u4(kl0Var3);
                                            rn9 rn9Var2 = dp9Var.R3;
                                            if (rn9Var2 != null) {
                                                rn9Var2.h();
                                            }
                                            dp9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        wo9 wo9Var2 = aq9Var2.O;
                                        if (wo9Var2 != null && (kl0Var4 = aq9Var2.a) != null) {
                                            wo9Var2.a.t2(kl0Var4, y47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        C.d0(0.0f, -pl.M(38.0f));
                        if (aq9Var.I) {
                            C.u = false;
                            C.v = true;
                            C.s = (short) 0;
                        }
                        C.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wo9 wo9Var = aq9Var.O;
                if (wo9Var != null && (kl0Var = aq9Var.a) != null) {
                    dp9 dp9Var = wo9Var.a;
                    dp9Var.j4 = kl0Var;
                    dp9Var.p3.c(0);
                    return;
                }
                return;
            default:
                wo9 wo9Var2 = aq9Var.O;
                if (wo9Var2 != null && (kl0Var2 = aq9Var.a) != null) {
                    dp9 dp9Var2 = wo9Var2.a;
                    if (dp9.D3(kl0Var2.b)) {
                        rn9 rn9Var = dp9Var2.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> i3 = dp9.i3(kl0Var2.b);
                        TL_iv.PageBlock pageBlock = kl0Var2.b;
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
                        kl0Var2.b = pageblockslideshow;
                        rn9 rn9Var2 = dp9Var2.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                        }
                        View I1 = dp9Var2.I1(kl0Var2);
                        if (I1 instanceof aq9) {
                            aq9 aq9Var2 = (aq9) I1;
                            ValueAnimator valueAnimator = aq9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                aq9Var2.j0 = null;
                            }
                            if (aq9Var2.getParent() != null) {
                                aq9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = aq9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                aq9Var2.i0 = null;
                            }
                            aq9Var2.a0 = 0;
                            aq9Var2.b0 = 0.0f;
                            aq9Var2.q(true);
                            aq9Var2.requestLayout();
                            aq9Var2.invalidate();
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
