package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class zs9 implements View.OnClickListener {
    public final byte a;
    public final ct9 b;

    public zs9(ct9 ct9Var, byte b) {
        this.a = b;
        this.b = ct9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        nm0 nm0Var;
        nm0 nm0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final ct9 ct9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ct9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (ct9Var.R != null && ct9Var.a != null) {
                    List o = ct9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final c87 c87Var = (c87) o.get(indexOf);
                        h16 b0 = ct9Var.R.a.s3.b0((View) arrayList.get(indexOf));
                        if (c87Var.n) {
                            i = 2131232392;
                            i2 = 2131751353;
                        } else {
                            i = 2131232391;
                            i2 = 2131751077;
                        }
                        b0.b(i, fj6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                nm0 nm0Var3;
                                nm0 nm0Var4;
                                byte b2 = r3;
                                c87 c87Var2 = c87Var;
                                ct9 ct9Var2 = ct9Var;
                                switch (b2) {
                                    case 0:
                                        yr9 yr9Var = ct9Var2.R;
                                        if (yr9Var != null && (nm0Var3 = ct9Var2.a) != null) {
                                            fs9 fs9Var = yr9Var.a;
                                            uq9 uq9Var = fs9Var.U3;
                                            if (uq9Var != null) {
                                                uq9Var.d();
                                            }
                                            c87Var2.n = !c87Var2.n;
                                            TL_iv.PageBlock S3 = fs9.S3(nm0Var3, c87Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = c87Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = c87Var2.n;
                                            }
                                            fs9Var.x4(nm0Var3);
                                            uq9 uq9Var2 = fs9Var.U3;
                                            if (uq9Var2 != null) {
                                                uq9Var2.h();
                                            }
                                            fs9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        yr9 yr9Var2 = ct9Var2.R;
                                        if (yr9Var2 != null && (nm0Var4 = ct9Var2.a) != null) {
                                            yr9Var2.a.w2(nm0Var4, c87Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        b0.b(2131232123, fj6.M0(2131751521, null), new Runnable() {
                            @Override
                            public final void run() {
                                nm0 nm0Var3;
                                nm0 nm0Var4;
                                byte b2 = r3;
                                c87 c87Var2 = c87Var;
                                ct9 ct9Var2 = ct9Var;
                                switch (b2) {
                                    case 0:
                                        yr9 yr9Var = ct9Var2.R;
                                        if (yr9Var != null && (nm0Var3 = ct9Var2.a) != null) {
                                            fs9 fs9Var = yr9Var.a;
                                            uq9 uq9Var = fs9Var.U3;
                                            if (uq9Var != null) {
                                                uq9Var.d();
                                            }
                                            c87Var2.n = !c87Var2.n;
                                            TL_iv.PageBlock S3 = fs9.S3(nm0Var3, c87Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = c87Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = c87Var2.n;
                                            }
                                            fs9Var.x4(nm0Var3);
                                            uq9 uq9Var2 = fs9Var.U3;
                                            if (uq9Var2 != null) {
                                                uq9Var2.h();
                                            }
                                            fs9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        yr9 yr9Var2 = ct9Var2.R;
                                        if (yr9Var2 != null && (nm0Var4 = ct9Var2.a) != null) {
                                            yr9Var2.a.w2(nm0Var4, c87Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        b0.d0(0.0f, -nm.M(38.0f));
                        if (ct9Var.L) {
                            b0.u = false;
                            b0.v = true;
                            b0.s = (short) 0;
                        }
                        b0.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yr9 yr9Var = ct9Var.R;
                if (yr9Var != null && (nm0Var = ct9Var.a) != null) {
                    fs9 fs9Var = yr9Var.a;
                    fs9Var.m4 = nm0Var;
                    fs9Var.s3.t(0);
                    return;
                }
                return;
            default:
                yr9 yr9Var2 = ct9Var.R;
                if (yr9Var2 != null && (nm0Var2 = ct9Var.a) != null) {
                    fs9 fs9Var2 = yr9Var2.a;
                    if (fs9.G3(nm0Var2.b)) {
                        uq9 uq9Var = fs9Var2.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> l3 = fs9.l3(nm0Var2.b);
                        TL_iv.PageBlock pageBlock = nm0Var2.b;
                        yjc yjcVar = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockcollage.items = l3;
                            pageblockcollage.caption = yjcVar;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = l3;
                            pageblockslideshow2.caption = yjcVar;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        nm0Var2.b = pageblockslideshow;
                        uq9 uq9Var2 = fs9Var2.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                        }
                        View L1 = fs9Var2.L1(nm0Var2);
                        if (L1 instanceof ct9) {
                            ct9 ct9Var2 = (ct9) L1;
                            ValueAnimator valueAnimator = ct9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ct9Var2.m0 = null;
                            }
                            if (ct9Var2.getParent() != null) {
                                ct9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = ct9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ct9Var2.l0 = null;
                            }
                            ct9Var2.d0 = 0;
                            ct9Var2.e0 = 0.0f;
                            ct9Var2.q(true);
                            ct9Var2.requestLayout();
                            ct9Var2.invalidate();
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
