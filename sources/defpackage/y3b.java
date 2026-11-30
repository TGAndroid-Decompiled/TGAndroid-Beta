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
public final class y3b extends nx0 implements hq7 {
    public final vb6 A1;
    public final qb6 B1;
    public final View C1;
    public final yg2 D1;
    public final t94 E1;
    public final a77 F1;
    public final ArrayList G1;
    public final ie0 H1;
    public int I1;
    public h88 J1;
    public int K1;
    public fb6 L1;
    public final gn2[] M1;
    public boolean N1;
    public boolean O1;
    public cv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final trb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final n3b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final de0 v1;
    public final d51 w1;
    public final x3b x1;
    public long y1;
    public long z1;

    public y3b(android.content.Context r42, final int r43, final long r44, defpackage.cv1 r46, defpackage.a77 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.trb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3b.<init>(android.content.Context, int, long, cv1, a77, java.util.ArrayList, boolean, boolean, long, trb):void");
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
        ie0 ie0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property3, f3));
    }

    @Override
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final a1b a1bVar) {
        i89 i89Var;
        View view;
        l89 l89Var;
        h88 h88Var;
        View view2;
        l89 l89Var2;
        i89 i89Var2;
        a77 a77Var;
        n3b n3bVar = this.s1;
        t94 t94Var = this.E1;
        a77 a77Var2 = this.F1;
        if (a77Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof fc2) {
                l89Var2 = ((fc2) view3).O;
                l89Var2.getClass();
                i89Var2 = l89Var2.l("stars");
            } else if (view3 instanceof fl1) {
                l89Var2 = ((fl1) view3).F0;
                l89Var2.getClass();
                i89Var2 = l89Var2.l("stars");
            } else {
                l89Var2 = null;
                i89Var2 = null;
            }
            if (i89Var2 == null && l89Var2 != null) {
                v67 t7 = this.P1.t7(a77Var2);
                if (t7 != null && !t7.e.isEmpty()) {
                    ArrayList arrayList = t7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            a77Var = (a77) obj;
                            s67 d = t7.d(a77Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            a77Var = null;
                            break;
                        }
                    }
                    if (a77Var != null) {
                        view3 = this.P1.K6(a77Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof fc2) {
                        l89Var2 = ((fc2) view3).O;
                        l89Var2.getClass();
                        i89Var2 = l89Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (i89Var2 != null) {
                l89Var = l89Var2;
                i89Var = i89Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.J1 == null) {
            return;
        } else {
            i89Var = null;
            view = null;
            l89Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        n3bVar.getLocationInWindow(iArr);
        rectF.set(n3bVar.H.getBounds());
        rectF.inset(-hl.M(3.5f), -hl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        i3b i3bVar = new i3b(this, (byte) 2);
        t94Var.b0 = i3bVar;
        if (t94Var.a0) {
            t94Var.b0 = null;
            i3bVar.run();
        }
        if (i89Var != null) {
            i89Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        i89 i89Var3 = i89Var;
        qb6[] qb6VarArr = new qb6[1];
        if (this.n1 && (h88Var = this.J1) != null) {
            qb6VarArr[0] = h88Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final bd7 bd7Var = new bd7(this, qb6VarArr, iArr, rectF2, view, l89Var, i89Var3, (byte) 21);
        View view4 = view;
        bd7Var.run();
        t94Var.setPaused(false);
        t94Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        t94Var.setTranslationX(rectF3.centerX() - (hl.M(150.0f) / 2.0f));
        t94Var.setTranslationY(rectF3.centerY() - (hl.M(150.0f) / 2.0f));
        t94Var.setScaleX(rectF3.width() / hl.M(150.0f));
        t94Var.setScaleY(rectF3.height() / hl.M(150.0f));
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
                bd7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                hl.W1(floatValue, rectF4, rectF5, rectF6);
                y3b y3bVar = y3b.this;
                t94 t94Var2 = y3bVar.E1;
                t94Var2.setTranslationX(rectF6.centerX() - (hl.M(150.0f) / 2.0f));
                t94Var2.setTranslationY(rectF6.centerY() - (hl.M(150.0f) / 2.0f));
                float S1 = hl.S1(Math.max(rectF6.width() / hl.M(150.0f), rectF6.height() / hl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                t94Var2.setScaleX(S1);
                t94Var2.setScaleY(S1);
                au4 au4Var = t94Var2.b;
                au4Var.d = 360.0f * floatValue;
                au4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        y3bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a1b a1bVar2 = a1bVar;
                    if (a1bVar2 != null) {
                        a1bVar2.run();
                    }
                }
            }
        });
        this.R1.addListener(new q3b(this, i89Var3, view4, qb6VarArr, zArr, rectF2, a1bVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new uf3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            kt0 g = kt0.g(this.m1);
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
                if ((obj instanceof TLRPC.Chat) && gd2.V((TLRPC.Chat) obj)) {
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
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.p = 0.42f;
        long j = this.y1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        de0 de0Var = this.v1;
        if (i == 0) {
            rb0Var.f(21);
            int i2 = xrb.c8;
            trb trbVar = this.l1;
            rb0Var.h(xrb.v0(i2, trbVar), xrb.v0(i2, trbVar));
            de0Var.g(null, rb0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.m1;
        if (i3 >= 0) {
            TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(this.y1));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            return;
        }
        TLRPC.Chat M0 = ef7.s1(i4).M0(Long.valueOf(-this.y1));
        rb0Var.p(M0);
        de0Var.g(M0, rb0Var);
    }

    public final void J0(long j) {
        x3b x3bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (x3bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = wec.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = ig3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new ara((byte) 4));
            x3bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.H1;
        if (f >= ie0Var.getX() && f <= ie0Var.getX() + ie0Var.getWidth() && f2 >= ie0Var.getY() && f2 <= ie0Var.getY() + ie0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.O3) {
            H0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            a77 a77Var = this.F1;
            if (a77Var != null && ((z1 = a77Var.z1()) == null || z1.longValue() != this.y1)) {
                a77Var.I5(this.y1);
                x0b b = x0b.b(a77Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ef7 s1 = ef7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ef7.s1(i).j1(this.y1);
                }
                lq7.f(i).k(lq7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new pt9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.m1).b(this, lq7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.m1).n(this, lq7.O3);
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 < 0 && this.H0 == this.I1 && (v0 = xrb.v0(xrb.h5, this.l1)) != this.H0) {
                this.H0 = v0;
                this.I1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
