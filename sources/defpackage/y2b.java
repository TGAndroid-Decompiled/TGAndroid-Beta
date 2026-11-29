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
import org.telegram.ui.LaunchActivity;
public final class y2b extends my0 implements kp7 {
    public final mb6 A1;
    public final hb6 B1;
    public final View C1;
    public final vh2 D1;
    public final la4 E1;
    public final s67 F1;
    public final ArrayList G1;
    public final if0 H1;
    public int I1;
    public k78 J1;
    public int K1;
    public xa6 L1;
    public final do2[] M1;
    public boolean N1;
    public boolean O1;
    public zv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final wqb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final n2b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final df0 v1;
    public final c61 w1;
    public final x2b x1;
    public long y1;
    public long z1;

    public y2b(android.content.Context r42, final int r43, final long r44, defpackage.zv1 r46, defpackage.s67 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.wqb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2b.<init>(android.content.Context, int, long, zv1, s67, java.util.ArrayList, boolean, boolean, long, wqb):void");
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if0 if0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(if0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(if0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(if0Var, property3, f3));
    }

    @Override
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final a0b a0bVar) {
        j79 j79Var;
        View view;
        m79 m79Var;
        k78 k78Var;
        View view2;
        m79 m79Var2;
        j79 j79Var2;
        s67 s67Var;
        n2b n2bVar = this.s1;
        la4 la4Var = this.E1;
        s67 s67Var2 = this.F1;
        if (s67Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof bd2) {
                m79Var2 = ((bd2) view3).O;
                m79Var2.getClass();
                j79Var2 = m79Var2.l("stars");
            } else if (view3 instanceof dm1) {
                m79Var2 = ((dm1) view3).F0;
                m79Var2.getClass();
                j79Var2 = m79Var2.l("stars");
            } else {
                m79Var2 = null;
                j79Var2 = null;
            }
            if (j79Var2 == null && m79Var2 != null) {
                n67 v7 = this.P1.v7(s67Var2);
                if (v7 != null && !v7.e.isEmpty()) {
                    ArrayList arrayList = v7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            s67Var = (s67) obj;
                            k67 d = v7.d(s67Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            s67Var = null;
                            break;
                        }
                    }
                    if (s67Var != null) {
                        view3 = this.P1.L6(s67Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof bd2) {
                        m79Var2 = ((bd2) view3).O;
                        m79Var2.getClass();
                        j79Var2 = m79Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (j79Var2 != null) {
                m79Var = m79Var2;
                j79Var = j79Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.J1 == null) {
            return;
        } else {
            j79Var = null;
            view = null;
            m79Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        n2bVar.getLocationInWindow(iArr);
        rectF.set(n2bVar.H.getBounds());
        rectF.inset(-hm.L(3.5f), -hm.L(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        i2b i2bVar = new i2b(this, (byte) 2);
        la4Var.b0 = i2bVar;
        if (la4Var.a0) {
            la4Var.b0 = null;
            i2bVar.run();
        }
        if (j79Var != null) {
            j79Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        j79 j79Var3 = j79Var;
        hb6[] hb6VarArr = new hb6[1];
        if (this.n1 && (k78Var = this.J1) != null) {
            hb6VarArr[0] = k78Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final vc7 vc7Var = new vc7(this, hb6VarArr, iArr, rectF2, view, m79Var, j79Var3, (byte) 21);
        View view4 = view;
        vc7Var.run();
        la4Var.setPaused(false);
        la4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        la4Var.setTranslationX(rectF3.centerX() - (hm.L(150.0f) / 2.0f));
        la4Var.setTranslationY(rectF3.centerY() - (hm.L(150.0f) / 2.0f));
        la4Var.setScaleX(rectF3.width() / hm.L(150.0f));
        la4Var.setScaleY(rectF3.height() / hm.L(150.0f));
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                vc7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                hm.X1(rectF4, rectF5, floatValue, rectF6);
                y2b y2bVar = y2b.this;
                la4 la4Var2 = y2bVar.E1;
                la4Var2.setTranslationX(rectF6.centerX() - (hm.L(150.0f) / 2.0f));
                la4Var2.setTranslationY(rectF6.centerY() - (hm.L(150.0f) / 2.0f));
                float R1 = hm.R1(Math.max(rectF6.width() / hm.L(150.0f), rectF6.height() / hm.L(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                la4Var2.setScaleX(R1);
                la4Var2.setScaleY(R1);
                au4 au4Var = la4Var2.b;
                au4Var.d = 360.0f * floatValue;
                au4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        y2bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a0b a0bVar2 = a0bVar;
                    if (a0bVar2 != null) {
                        a0bVar2.run();
                    }
                }
            }
        });
        this.R1.addListener(new q2b(this, j79Var3, view4, hb6VarArr, zArr, rectF2, a0bVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new rg3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            ku0 g = ku0.g(this.m1);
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
                if ((obj instanceof TLRPC.Chat) && de2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void H() {
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.H();
    }

    public final void H0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.t1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != G0()) {
            if (!G0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (G0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.r1, changeBounds);
            }
        }
    }

    public final void I0() {
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.p = 0.42f;
        long j = this.y1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        df0 df0Var = this.v1;
        if (i == 0) {
            rc0Var.f(21);
            int i2 = brb.c8;
            wqb wqbVar = this.l1;
            rc0Var.h(brb.v0(i2, wqbVar), brb.v0(i2, wqbVar));
            df0Var.g(null, rc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.m1;
        if (i3 >= 0) {
            TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(this.y1));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-this.y1));
        rc0Var.p(N0);
        df0Var.g(N0, rc0Var);
    }

    public final void J0(long j) {
        x2b x2bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (x2bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = aec.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fh3.n(messageReactor.peer_id);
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
                if (this.y1 == 2666000) {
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
            Collections.sort(arrayList, new bqa((byte) 4));
            x2bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean U(float f, float f2) {
        if0 if0Var = this.H1;
        if (f >= if0Var.getX() && f <= if0Var.getX() + if0Var.getWidth() && f2 >= if0Var.getY() && f2 <= if0Var.getY() + if0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.O3) {
            H0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            s67 s67Var = this.F1;
            if (s67Var != null && ((z1 = s67Var.z1()) == null || z1.longValue() != this.y1)) {
                s67Var.I5(this.y1);
                xza b = xza.b(s67Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ye7 t1 = ye7.t1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = t1.k1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ye7.t1(i).k1(this.y1);
                }
                op7.f(i).k(op7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new qs9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.m1).b(this, op7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.m1).n(this, op7.O3);
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 < 0 && this.H0 == this.I1 && (v0 = brb.v0(brb.h5, this.l1)) != this.H0) {
                this.H0 = v0;
                this.I1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
