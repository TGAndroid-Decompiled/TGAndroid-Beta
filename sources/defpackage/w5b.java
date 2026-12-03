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
public final class w5b extends ly0 implements as7 {
    public final jb4 A1;
    public final u87 B1;
    public final ArrayList C1;
    public final gf0 D1;
    public int E1;
    public ba8 F1;
    public int G1;
    public zc6 H1;
    public final no2[] I1;
    public boolean J1;
    public boolean K1;
    public cw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final stb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final l5b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final bf0 r1;
    public final b61 s1;
    public final v5b t1;
    public long u1;
    public long v1;
    public final od6 w1;
    public final jd6 x1;
    public final View y1;
    public final ei2 z1;

    public w5b(android.content.Context r42, final int r43, final long r44, defpackage.cw1 r46, defpackage.u87 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.stb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5b.<init>(android.content.Context, int, long, cw1, u87, java.util.ArrayList, boolean, boolean, long, stb):void");
    }

    public final boolean A0() {
        if (!this.j1) {
            ju0 g = ju0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && oe2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.p1;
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
                TransitionManager.beginDelayedTransition(this.n1, changeBounds);
            }
        }
    }

    public final void C0() {
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        bf0 bf0Var = this.r1;
        if (i == 0) {
            pc0Var.f(21);
            int i2 = wtb.c8;
            stb stbVar = this.h1;
            pc0Var.h(wtb.v0(i2, stbVar), wtb.v0(i2, stbVar));
            bf0Var.g(null, pc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(this.u1));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            return;
        }
        TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-this.u1));
        pc0Var.p(M0);
        bf0Var.g(M0, pc0Var);
    }

    public final void D0(long j) {
        v5b v5bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (v5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = ygc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = vh3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new ysa((byte) 4));
            v5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.E();
    }

    @Override
    public final boolean R(float f, float f2) {
        gf0 gf0Var = this.D1;
        if (f >= gf0Var.getX() && f <= gf0Var.getX() + gf0Var.getWidth() && f2 >= gf0Var.getY() && f2 <= gf0Var.getY() + gf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.O3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            u87 u87Var = this.B1;
            if (u87Var != null && ((A1 = u87Var.A1()) == null || A1.longValue() != this.u1)) {
                u87Var.K5(this.u1);
                v2b b = v2b.b(u87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                ah7 s1 = ah7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ah7.s1(i).j1(this.u1);
                }
                es7.f(i).k(es7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new iv9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (v0 = wtb.v0(wtb.h5, this.h1)) != this.F0) {
                this.F0 = v0;
                this.E1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.i1).b(this, es7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.i1).n(this, es7.O3);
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
        gf0 gf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, property3, f3));
    }

    @Override
    public final boolean z() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void z0(final y2b y2bVar) {
        ea9 ea9Var;
        View view;
        ha9 ha9Var;
        ba8 ba8Var;
        View view2;
        ha9 ha9Var2;
        ea9 ea9Var2;
        u87 u87Var;
        l5b l5bVar = this.o1;
        jb4 jb4Var = this.A1;
        u87 u87Var2 = this.B1;
        if (u87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof md2) {
                ha9Var2 = ((md2) view3).O;
                ha9Var2.getClass();
                ea9Var2 = ha9Var2.l("stars");
            } else if (view3 instanceof fm1) {
                ha9Var2 = ((fm1) view3).F0;
                ha9Var2.getClass();
                ea9Var2 = ha9Var2.l("stars");
            } else {
                ha9Var2 = null;
                ea9Var2 = null;
            }
            if (ea9Var2 == null && ha9Var2 != null) {
                p87 u7 = this.L1.u7(u87Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            u87Var = (u87) obj;
                            m87 d = u7.d(u87Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            u87Var = null;
                            break;
                        }
                    }
                    if (u87Var != null) {
                        view3 = this.L1.L6(u87Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof md2) {
                        ha9Var2 = ((md2) view3).O;
                        ha9Var2.getClass();
                        ea9Var2 = ha9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (ea9Var2 != null) {
                ha9Var = ha9Var2;
                ea9Var = ea9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            ea9Var = null;
            view = null;
            ha9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        l5bVar.getLocationInWindow(iArr);
        rectF.set(l5bVar.H.getBounds());
        rectF.inset(-pl.M(3.5f), -pl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        g5b g5bVar = new g5b(this, (byte) 2);
        jb4Var.b0 = g5bVar;
        if (jb4Var.a0) {
            jb4Var.b0 = null;
            g5bVar.run();
        }
        if (ea9Var != null) {
            ea9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ea9 ea9Var3 = ea9Var;
        jd6[] jd6VarArr = new jd6[1];
        if (this.j1 && (ba8Var = this.F1) != null) {
            jd6VarArr[0] = ba8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final we7 we7Var = new we7(this, jd6VarArr, iArr, rectF2, view, ha9Var, ea9Var3, (byte) 21);
        View view4 = view;
        we7Var.run();
        jb4Var.setPaused(false);
        jb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        jb4Var.setTranslationX(rectF3.centerX() - (pl.M(150.0f) / 2.0f));
        jb4Var.setTranslationY(rectF3.centerY() - (pl.M(150.0f) / 2.0f));
        jb4Var.setScaleX(rectF3.width() / pl.M(150.0f));
        jb4Var.setScaleY(rectF3.height() / pl.M(150.0f));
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
                we7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pl.X1(floatValue, rectF4, rectF5, rectF6);
                w5b w5bVar = w5b.this;
                jb4 jb4Var2 = w5bVar.A1;
                jb4Var2.setTranslationX(rectF6.centerX() - (pl.M(150.0f) / 2.0f));
                jb4Var2.setTranslationY(rectF6.centerY() - (pl.M(150.0f) / 2.0f));
                float T1 = pl.T1(Math.max(rectF6.width() / pl.M(150.0f), rectF6.height() / pl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                jb4Var2.setScaleX(T1);
                jb4Var2.setScaleY(T1);
                rv4 rv4Var = jb4Var2.b;
                rv4Var.d = 360.0f * floatValue;
                rv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        w5bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    y2b y2bVar2 = y2bVar;
                    if (y2bVar2 != null) {
                        y2bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new o5b(this, ea9Var3, view4, jd6VarArr, zArr, rectF2, y2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new hh3((byte) 4));
        this.N1.start();
    }
}
