package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_togglePaidReactionPrivacy;
import org.telegram.ui.LaunchActivity;
public final class wbb extends ry0 implements tw7 {
    public final dc4 A1;
    public final fc7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public kf8 F1;
    public int G1;
    public eg6 H1;
    public final gp2[] I1;
    public boolean J1;
    public boolean K1;
    public zv1 L1;
    public View M1;
    public ValueAnimator N1;
    public final k0c h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final lbb o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final l61 s1;
    public final vbb t1;
    public long u1;
    public long v1;
    public final ug6 w1;
    public final pg6 x1;
    public final View y1;
    public final yi2 z1;

    public wbb(android.content.Context r42, final int r43, final long r44, defpackage.zv1 r46, defpackage.fc7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.k0c r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbb.<init>(android.content.Context, int, long, zv1, fc7, java.util.ArrayList, boolean, boolean, long, k0c):void");
    }

    @Override
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void A0(final w8b w8bVar) {
        tf9 tf9Var;
        View view;
        wf9 wf9Var;
        kf8 kf8Var;
        View view2;
        wf9 wf9Var2;
        tf9 tf9Var2;
        fc7 fc7Var;
        lbb lbbVar = this.o1;
        dc4 dc4Var = this.A1;
        fc7 fc7Var2 = this.B1;
        if (fc7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                wf9Var2 = ((yd2) view3).O;
                wf9Var2.getClass();
                tf9Var2 = wf9Var2.l("stars");
            } else if (view3 instanceof im1) {
                wf9Var2 = ((im1) view3).a0;
                wf9Var2.getClass();
                tf9Var2 = wf9Var2.l("stars");
            } else {
                wf9Var2 = null;
                tf9Var2 = null;
            }
            if (tf9Var2 == null && wf9Var2 != null) {
                ac7 s7 = this.L1.s7(fc7Var2);
                if (s7 != null && !s7.e.isEmpty()) {
                    ArrayList arrayList = s7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            fc7Var = (fc7) obj;
                            xb7 e = s7.e(fc7Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            fc7Var = null;
                            break;
                        }
                    }
                    if (fc7Var != null) {
                        view3 = this.L1.K6(fc7Var.i1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof yd2) {
                        wf9Var2 = ((yd2) view3).O;
                        wf9Var2.getClass();
                        tf9Var2 = wf9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (tf9Var2 != null) {
                wf9Var = wf9Var2;
                tf9Var = tf9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            tf9Var = null;
            view = null;
            wf9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        lbbVar.getLocationInWindow(iArr);
        rectF.set(lbbVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        gbb gbbVar = new gbb(this, (byte) 2);
        dc4Var.b0 = gbbVar;
        if (dc4Var.a0) {
            dc4Var.b0 = null;
            gbbVar.run();
        }
        if (tf9Var != null) {
            tf9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        tf9 tf9Var3 = tf9Var;
        pg6[] pg6VarArr = new pg6[1];
        if (this.j1 && (kf8Var = this.F1) != null) {
            pg6VarArr[0] = kf8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final li7 li7Var = new li7(this, pg6VarArr, iArr, rectF2, view, wf9Var, tf9Var3, (byte) 20);
        View view4 = view;
        li7Var.run();
        dc4Var.setPaused(false);
        dc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        dc4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        dc4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        dc4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        dc4Var.setScaleY(rectF3.height() / bm.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                li7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Z1(floatValue, rectF4, rectF5, rectF6);
                wbb wbbVar = wbb.this;
                dc4 dc4Var2 = wbbVar.A1;
                dc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                dc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float V1 = bm.V1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                dc4Var2.setScaleX(V1);
                dc4Var2.setScaleY(V1);
                ex4 ex4Var = dc4Var2.b;
                ex4Var.d = 360.0f * floatValue;
                ex4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        wbbVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    w8b w8bVar2 = w8bVar;
                    if (w8bVar2 != null) {
                        w8bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new obb(this, tf9Var3, view4, pg6VarArr, zArr, rectF2, w8bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ci3((byte) 4));
        this.N1.start();
    }

    public final boolean B0() {
        if (!this.j1) {
            pu0 g = pu0.g(this.i1);
            g.o();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g.l;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if ((obj instanceof TLRPC.Chat) && bf2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void C0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.p1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != B0()) {
            if (!B0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (B0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.n1, changeBounds);
            }
        }
    }

    public final void D0() {
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        mf0 mf0Var = this.r1;
        if (i == 0) {
            ad0Var.f(21);
            int i2 = p0c.W7;
            k0c k0cVar = this.h1;
            ad0Var.h(p0c.u0(i2, k0cVar), p0c.u0(i2, k0cVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(this.u1));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
            return;
        }
        TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(-this.u1));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
    }

    @Override
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.E();
    }

    public final void E0(long j) {
        vbb vbbVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (vbbVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = znc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = qi3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z2 = messageReactor.anonymous;
                    if (z2) {
                        if (messageReactor.my) {
                            n = e;
                        } else {
                            n = (-i2) - i;
                        }
                    }
                    if (!messageReactor.my && n != e) {
                        long j6 = messageReactor.count;
                        ?? obj = new Object();
                        obj.a = z2;
                        obj.b = false;
                        obj.c = n;
                        obj.d = j6;
                        arrayList.add(obj);
                    } else {
                        j3 = messageReactor.count;
                    }
                    i2++;
                    j4 = j5;
                    i = 1;
                }
                j2 = j4;
            } else {
                j2 = 0;
                j3 = 0;
            }
            long j7 = j3 + j;
            if (j7 > j2) {
                if (this.u1 == 2666000) {
                    z = true;
                } else {
                    z = false;
                }
                ?? obj2 = new Object();
                obj2.a = z;
                obj2.b = true;
                obj2.c = e;
                obj2.d = j7;
                arrayList.add(obj2);
            }
            Collections.sort(arrayList, new jla((byte) 9));
            vbbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.D1;
        if (f >= rf0Var.getX() && f <= rf0Var.getX() + rf0Var.getWidth() && f2 >= rf0Var.getY() && f2 <= rf0Var.getY() + rf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.T3) {
            C0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long D1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            fc7 fc7Var = this.B1;
            if (fc7Var != null && ((D1 = fc7Var.D1()) == null || D1.longValue() != this.u1)) {
                fc7Var.V5(this.u1);
                t8b b = t8b.b(fc7Var);
                TLMethod_messages_togglePaidReactionPrivacy tLMethod_messages_togglePaidReactionPrivacy = new TLMethod_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                pk7 u1 = pk7.u1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod_messages_togglePaidReactionPrivacy.peer = u1.l1(j);
                tLMethod_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = pk7.u1(i).l1(this.u1);
                }
                xw7.f(i).k(xw7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_togglePaidReactionPrivacy, new mca(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (u0 = p0c.u0(p0c.b5, this.h1)) != this.F0) {
                this.F0 = u0;
                this.E1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.i1).b(this, xw7.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.i1).n(this, xw7.T3);
    }

    @Override
    public final void z(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        rf0 rf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property3, f3));
    }
}
