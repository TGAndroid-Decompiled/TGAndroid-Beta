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
public final class whb extends jz0 implements r18 {
    public final hl6 A1;
    public final View B1;
    public final ck2 C1;
    public final tf4 D1;
    public final ug7 E1;
    public final ArrayList F1;
    public final cg0 G1;
    public int H1;
    public mk8 I1;
    public int J1;
    public wk6 K1;
    public final mq2[] L1;
    public boolean M1;
    public boolean N1;
    public zw1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final f6c k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final lhb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final xf0 u1;
    public final f71 v1;
    public final vhb w1;
    public long x1;
    public long y1;
    public final ml6 z1;

    public whb(android.content.Context r42, final int r43, final long r44, defpackage.zw1 r46, defpackage.ug7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.f6c r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.whb.<init>(android.content.Context, int, long, zw1, ug7, java.util.ArrayList, boolean, boolean, long, f6c):void");
    }

    public final boolean A0() {
        if (!this.m1) {
            hv0 g = hv0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && dg2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.s1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != A0()) {
            if (!A0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (A0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    @Override
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.C();
    }

    public final void C0() {
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        xf0 xf0Var = this.u1;
        if (i == 0) {
            ld0Var.f(21);
            int i2 = j6c.W7;
            f6c f6cVar = this.k1;
            ld0Var.h(j6c.u0(i2, f6cVar), j6c.u0(i2, f6cVar));
            xf0Var.g(null, ld0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(this.x1));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-this.x1));
        ld0Var.p(M0);
        xf0Var.g(M0, ld0Var);
    }

    public final void D0(long j) {
        vhb vhbVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (vhbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = ztc.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = gl3.n(messageReactor.peer_id);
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
                if (this.x1 == 2666000) {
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
            Collections.sort(arrayList, new lfa((byte) 11));
            vhbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean P(float f, float f2) {
        cg0 cg0Var = this.G1;
        if (f >= cg0Var.getX() && f <= cg0Var.getX() + cg0Var.getWidth() && f2 >= cg0Var.getY() && f2 <= cg0Var.getY() + cg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            ug7 ug7Var = this.E1;
            if (ug7Var != null && ((A1 = ug7Var.A1()) == null || A1.longValue() != this.x1)) {
                ug7Var.Q5(this.x1);
                teb b = teb.b(ug7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.l1;
                ep7 s1 = ep7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ep7.s1(i).j1(this.x1);
                }
                v18.f(i).k(v18.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new u2a(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = j6c.u0(j6c.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                s0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.l1).b(this, v18.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.l1).n(this, v18.Q3);
    }

    @Override
    public final void y(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        cg0 cg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, property3, f3));
    }

    public final void y0(final web webVar) {
        tk9 tk9Var;
        View view;
        wk9 wk9Var;
        mk8 mk8Var;
        View view2;
        wk9 wk9Var2;
        tk9 tk9Var2;
        ug7 ug7Var;
        lhb lhbVar = this.r1;
        tf4 tf4Var = this.D1;
        ug7 ug7Var2 = this.E1;
        if (ug7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof bf2) {
                wk9Var2 = ((bf2) view3).R;
                wk9Var2.getClass();
                tk9Var2 = wk9Var2.l("stars");
            } else if (view3 instanceof hn1) {
                wk9Var2 = ((hn1) view3).d0;
                wk9Var2.getClass();
                tk9Var2 = wk9Var2.l("stars");
            } else {
                wk9Var2 = null;
                tk9Var2 = null;
            }
            if (tk9Var2 == null && wk9Var2 != null) {
                pg7 y7 = this.O1.y7(ug7Var2);
                if (y7 != null && !y7.e.isEmpty()) {
                    ArrayList arrayList = y7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ug7Var = (ug7) obj;
                            mg7 d = y7.d(ug7Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            ug7Var = null;
                            break;
                        }
                    }
                    if (ug7Var != null) {
                        view3 = this.O1.R6(ug7Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof bf2) {
                        wk9Var2 = ((bf2) view3).R;
                        wk9Var2.getClass();
                        tk9Var2 = wk9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (tk9Var2 != null) {
                wk9Var = wk9Var2;
                tk9Var = tk9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            tk9Var = null;
            view = null;
            wk9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        lhbVar.getLocationInWindow(iArr);
        rectF.set(lhbVar.K.getBounds());
        rectF.inset(-cm.M(3.5f), -cm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        ghb ghbVar = new ghb(this, (byte) 2);
        tf4Var.e0 = ghbVar;
        if (tf4Var.d0) {
            tf4Var.e0 = null;
            ghbVar.run();
        }
        if (tk9Var != null) {
            tk9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        tk9 tk9Var3 = tk9Var;
        hl6[] hl6VarArr = new hl6[1];
        if (this.m1 && (mk8Var = this.I1) != null) {
            hl6VarArr[0] = mk8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final wm7 wm7Var = new wm7(this, hl6VarArr, iArr, rectF2, view, wk9Var, tk9Var3, (byte) 21);
        View view4 = view;
        wm7Var.run();
        tf4Var.setPaused(false);
        tf4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        tf4Var.setTranslationX(rectF3.centerX() - (cm.M(150.0f) / 2.0f));
        tf4Var.setTranslationY(rectF3.centerY() - (cm.M(150.0f) / 2.0f));
        tf4Var.setScaleX(rectF3.width() / cm.M(150.0f));
        tf4Var.setScaleY(rectF3.height() / cm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                wm7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                cm.Y1(floatValue, rectF4, rectF5, rectF6);
                whb whbVar = whb.this;
                tf4 tf4Var2 = whbVar.D1;
                tf4Var2.setTranslationX(rectF6.centerX() - (cm.M(150.0f) / 2.0f));
                tf4Var2.setTranslationY(rectF6.centerY() - (cm.M(150.0f) / 2.0f));
                float U1 = cm.U1(Math.max(rectF6.width() / cm.M(150.0f), rectF6.height() / cm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                tf4Var2.setScaleX(U1);
                tf4Var2.setScaleY(U1);
                b15 b15Var = tf4Var2.b;
                b15Var.d = 360.0f * floatValue;
                b15Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        whbVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    web webVar2 = webVar;
                    if (webVar2 != null) {
                        webVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new ohb(this, tk9Var3, view4, hl6VarArr, zArr, rectF2, webVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new sk3((byte) 4));
        this.Q1.start();
    }

    @Override
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
