package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class wq9 implements View.OnClickListener {
    public final byte a;
    public final zq9 b;

    public wq9(zq9 zq9Var, byte b) {
        this.a = b;
        this.b = zq9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        wl0 wl0Var;
        wl0 wl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final zq9 zq9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zq9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (zq9Var.O != null && zq9Var.a != null) {
                    List o = zq9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final w57 w57Var = (w57) o.get(indexOf);
                        uz5 J = zq9Var.O.a.q3.J((View) arrayList.get(indexOf));
                        if (w57Var.n) {
                            i = 2131232387;
                            i2 = 2131751389;
                        } else {
                            i = 2131232386;
                            i2 = 2131751113;
                        }
                        J.b(i, jh6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                w57 w57Var2 = w57Var;
                                zq9 zq9Var2 = zq9Var;
                                switch (b2) {
                                    case 0:
                                        vp9 vp9Var = zq9Var2.O;
                                        if (vp9Var != null && (wl0Var3 = zq9Var2.a) != null) {
                                            cq9 cq9Var = vp9Var.a;
                                            oo9 oo9Var = cq9Var.S3;
                                            if (oo9Var != null) {
                                                oo9Var.d();
                                            }
                                            w57Var2.n = !w57Var2.n;
                                            TL_iv.PageBlock Q3 = cq9.Q3(wl0Var3, w57Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = w57Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = w57Var2.n;
                                            }
                                            cq9Var.v4(wl0Var3);
                                            oo9 oo9Var2 = cq9Var.S3;
                                            if (oo9Var2 != null) {
                                                oo9Var2.h();
                                            }
                                            cq9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        vp9 vp9Var2 = zq9Var2.O;
                                        if (vp9Var2 != null && (wl0Var4 = zq9Var2.a) != null) {
                                            vp9Var2.a.u2(wl0Var4, w57Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        J.b(2131232118, jh6.M0(2131751557, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                w57 w57Var2 = w57Var;
                                zq9 zq9Var2 = zq9Var;
                                switch (b2) {
                                    case 0:
                                        vp9 vp9Var = zq9Var2.O;
                                        if (vp9Var != null && (wl0Var3 = zq9Var2.a) != null) {
                                            cq9 cq9Var = vp9Var.a;
                                            oo9 oo9Var = cq9Var.S3;
                                            if (oo9Var != null) {
                                                oo9Var.d();
                                            }
                                            w57Var2.n = !w57Var2.n;
                                            TL_iv.PageBlock Q3 = cq9.Q3(wl0Var3, w57Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = w57Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = w57Var2.n;
                                            }
                                            cq9Var.v4(wl0Var3);
                                            oo9 oo9Var2 = cq9Var.S3;
                                            if (oo9Var2 != null) {
                                                oo9Var2.h();
                                            }
                                            cq9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        vp9 vp9Var2 = zq9Var2.O;
                                        if (vp9Var2 != null && (wl0Var4 = zq9Var2.a) != null) {
                                            vp9Var2.a.u2(wl0Var4, w57Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        J.d0(0.0f, -am.M(38.0f));
                        if (zq9Var.I) {
                            J.u = false;
                            J.v = true;
                            J.s = (short) 0;
                        }
                        J.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vp9 vp9Var = zq9Var.O;
                if (vp9Var != null && (wl0Var = zq9Var.a) != null) {
                    cq9 cq9Var = vp9Var.a;
                    cq9Var.k4 = wl0Var;
                    cq9Var.q3.c(0);
                    return;
                }
                return;
            default:
                vp9 vp9Var2 = zq9Var.O;
                if (vp9Var2 != null && (wl0Var2 = zq9Var.a) != null) {
                    cq9 cq9Var2 = vp9Var2.a;
                    if (cq9.E3(wl0Var2.b)) {
                        oo9 oo9Var = cq9Var2.S3;
                        if (oo9Var != null) {
                            oo9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = cq9.j3(wl0Var2.b);
                        TL_iv.PageBlock pageBlock = wl0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockcollage.items = j3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = j3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        wl0Var2.b = pageblockslideshow;
                        oo9 oo9Var2 = cq9Var2.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.h();
                        }
                        View J1 = cq9Var2.J1(wl0Var2);
                        if (J1 instanceof zq9) {
                            zq9 zq9Var2 = (zq9) J1;
                            ValueAnimator valueAnimator = zq9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                zq9Var2.j0 = null;
                            }
                            if (zq9Var2.getParent() != null) {
                                zq9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = zq9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                zq9Var2.i0 = null;
                            }
                            zq9Var2.a0 = 0;
                            zq9Var2.b0 = 0.0f;
                            zq9Var2.q(true);
                            zq9Var2.requestLayout();
                            zq9Var2.invalidate();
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
