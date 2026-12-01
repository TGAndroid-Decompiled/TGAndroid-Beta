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
public final class z4b extends yx0 implements gr7 {
    public final oa4 A1;
    public final z77 B1;
    public final ArrayList C1;
    public final se0 D1;
    public int E1;
    public h98 F1;
    public int G1;
    public dc6 H1;
    public final zn2[] I1;
    public boolean J1;
    public boolean K1;
    public ov1 L1;
    public View M1;
    public ValueAnimator N1;
    public final vsb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final o4b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final ne0 r1;
    public final o51 s1;
    public final y4b t1;
    public long u1;
    public long v1;
    public final sc6 w1;
    public final nc6 x1;
    public final View y1;
    public final qh2 z1;

    public z4b(android.content.Context r42, final int r43, final long r44, defpackage.ov1 r46, defpackage.z77 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.vsb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4b.<init>(android.content.Context, int, long, ov1, z77, java.util.ArrayList, boolean, boolean, long, vsb):void");
    }

    @Override
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            wt0 g = wt0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ae2.V((TLRPC.Chat) obj)) {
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
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ne0 ne0Var = this.r1;
        if (i == 0) {
            bc0Var.f(21);
            int i2 = zsb.c8;
            vsb vsbVar = this.h1;
            bc0Var.h(zsb.v0(i2, vsbVar), zsb.v0(i2, vsbVar));
            ne0Var.g(null, bc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(this.u1));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-this.u1));
        bc0Var.p(M0);
        ne0Var.g(M0, bc0Var);
    }

    public final void D0(long j) {
        y4b y4bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (y4bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = yfc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = bh3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new bsa((byte) 4));
            y4bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final void F() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.F();
    }

    @Override
    public final boolean R(float f, float f2) {
        se0 se0Var = this.D1;
        if (f >= se0Var.getX() && f <= se0Var.getX() + se0Var.getWidth() && f2 >= se0Var.getY() && f2 <= se0Var.getY() + se0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.O3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            z77 z77Var = this.B1;
            if (z77Var != null && ((z1 = z77Var.z1()) == null || z1.longValue() != this.u1)) {
                z77Var.I5(this.u1);
                y1b b = y1b.b(z77Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                fg7 s1 = fg7.s1(i);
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
                    paidreactionprivacypeer.peer = fg7.s1(i).j1(this.u1);
                }
                kr7.f(i).k(kr7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new ou9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (v0 = zsb.v0(zsb.h5, this.h1)) != this.F0) {
                this.F0 = v0;
                this.E1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.i1).b(this, kr7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.i1).n(this, kr7.O3);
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
        se0 se0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property3, f3));
    }

    public final void z0(final b2b b2bVar) {
        i99 i99Var;
        View view;
        l99 l99Var;
        h98 h98Var;
        View view2;
        l99 l99Var2;
        i99 i99Var2;
        z77 z77Var;
        o4b o4bVar = this.o1;
        oa4 oa4Var = this.A1;
        z77 z77Var2 = this.B1;
        if (z77Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yc2) {
                l99Var2 = ((yc2) view3).O;
                l99Var2.getClass();
                i99Var2 = l99Var2.l("stars");
            } else if (view3 instanceof rl1) {
                l99Var2 = ((rl1) view3).F0;
                l99Var2.getClass();
                i99Var2 = l99Var2.l("stars");
            } else {
                l99Var2 = null;
                i99Var2 = null;
            }
            if (i99Var2 == null && l99Var2 != null) {
                u77 t7 = this.L1.t7(z77Var2);
                if (t7 != null && !t7.e.isEmpty()) {
                    ArrayList arrayList = t7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            z77Var = (z77) obj;
                            r77 d = t7.d(z77Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            z77Var = null;
                            break;
                        }
                    }
                    if (z77Var != null) {
                        view3 = this.L1.K6(z77Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof yc2) {
                        l99Var2 = ((yc2) view3).O;
                        l99Var2.getClass();
                        i99Var2 = l99Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (i99Var2 != null) {
                l99Var = l99Var2;
                i99Var = i99Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            i99Var = null;
            view = null;
            l99Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        o4bVar.getLocationInWindow(iArr);
        rectF.set(o4bVar.H.getBounds());
        rectF.inset(-gl.M(3.5f), -gl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        j4b j4bVar = new j4b(this, (byte) 2);
        oa4Var.b0 = j4bVar;
        if (oa4Var.a0) {
            oa4Var.b0 = null;
            j4bVar.run();
        }
        if (i99Var != null) {
            i99Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        i99 i99Var3 = i99Var;
        nc6[] nc6VarArr = new nc6[1];
        if (this.j1 && (h98Var = this.F1) != null) {
            nc6VarArr[0] = h98Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ce7 ce7Var = new ce7(this, nc6VarArr, iArr, rectF2, view, l99Var, i99Var3, (byte) 21);
        View view4 = view;
        ce7Var.run();
        oa4Var.setPaused(false);
        oa4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        oa4Var.setTranslationX(rectF3.centerX() - (gl.M(150.0f) / 2.0f));
        oa4Var.setTranslationY(rectF3.centerY() - (gl.M(150.0f) / 2.0f));
        oa4Var.setScaleX(rectF3.width() / gl.M(150.0f));
        oa4Var.setScaleY(rectF3.height() / gl.M(150.0f));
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
                ce7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                gl.W1(floatValue, rectF4, rectF5, rectF6);
                z4b z4bVar = z4b.this;
                oa4 oa4Var2 = z4bVar.A1;
                oa4Var2.setTranslationX(rectF6.centerX() - (gl.M(150.0f) / 2.0f));
                oa4Var2.setTranslationY(rectF6.centerY() - (gl.M(150.0f) / 2.0f));
                float S1 = gl.S1(Math.max(rectF6.width() / gl.M(150.0f), rectF6.height() / gl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                oa4Var2.setScaleX(S1);
                oa4Var2.setScaleY(S1);
                wu4 wu4Var = oa4Var2.b;
                wu4Var.d = 360.0f * floatValue;
                wu4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        z4bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    b2b b2bVar2 = b2bVar;
                    if (b2bVar2 != null) {
                        b2bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new r4b(this, i99Var3, view4, nc6VarArr, zArr, rectF2, b2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ng3((byte) 4));
        this.N1.start();
    }
}
