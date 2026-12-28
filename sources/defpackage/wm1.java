package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wm1 implements View.OnClickListener {
    public final byte a;
    public final yv1 b;

    public wm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void onClick(View view) {
        yv1 yv1Var;
        boolean z;
        int i;
        int i2;
        xa7 xa7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                yv1 yv1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yv1Var2.r);
                yv1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                yv1 yv1Var3 = this.b;
                gb6.j1(yv1Var3, yv1Var3.W1, yv1Var3.X1, yv1Var3.q6, false);
                return;
            case 2:
                yv1 yv1Var4 = this.b;
                if (yv1Var4.d4 != null) {
                    yv1Var4.Cc(!yv1Var4.Pd.f);
                    return;
                }
                return;
            case 3:
                this.b.Wb(!yv1Var.H0.R);
                return;
            case 4:
                yv1 yv1Var5 = this.b;
                js1 js1Var = yv1Var5.b2;
                if (js1Var != null) {
                    js1Var.setReversed(true);
                    yv1Var5.b2.getAdapter().o0 = true;
                    yv1Var5.F5();
                }
                yv1Var5.l3.setVisibility(8);
                yv1Var5.m3.setVisibility(8);
                yv1Var5.G3 = true;
                yv1Var5.H3 = null;
                yv1Var5.I3 = null;
                yv1Var5.o0.setSearchFieldHint(ki6.M0(2131745319, null));
                yv1Var5.o0.setSearchFieldCaption(ki6.M0(2131745328, null));
                nm.J3(yv1Var5.o0.getSearchField());
                yv1Var5.o0.o();
                return;
            case 5:
                yv1 yv1Var6 = this.b;
                if (yv1Var6.getParentActivity() != null) {
                    r7 r7Var = yv1Var6.o0;
                    if (r7Var != null) {
                        nm.x1(r7Var.getSearchField());
                    }
                    yv1Var6.showDialog((dz0) qk.o(yv1Var6.getParentActivity(), new kt1(yv1Var6), yv1Var6.Na).b);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                yv1 yv1Var7 = this.b;
                long j = yv1Var7.q6;
                qzc qzcVar = yv1Var7.f;
                tub tubVar = yv1Var7.e;
                TLRPC.EncryptedChat encryptedChat = yv1Var7.h;
                if (yv1Var7.g2.getTag(2131296587) != null) {
                    z2 = true;
                }
                qk.g0(yv1Var7, j, qzcVar, tubVar, encryptedChat, z2, yv1Var7.y8, new mo1(yv1Var7, (byte) 2), yv1Var7.Na);
                return;
            case 8:
                this.b.J8();
                return;
            case 9:
                yv1 yv1Var8 = this.b;
                if (yv1Var8.v4 != null) {
                    tte tteVar = yv1Var8.getMessagesController().m4;
                    long j2 = yv1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = yv1Var8.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    tteVar.A(i3, j2, false);
                } else {
                    z = false;
                }
                yv1Var8.Td();
                yv1Var8.fd(z);
                yv1Var8.Sd(true);
                return;
            case 10:
                yv1 yv1Var9 = this.b;
                long j3 = yv1Var9.q6;
                if (yv1Var9.h != null) {
                    j3 = yv1Var9.f.id;
                }
                yv1Var9.id = false;
                yv1Var9.getMessagesController().j2(j3, yv1Var9.f, yv1Var9.e);
                yv1Var9.Sd(true);
                yv1Var9.pd(true);
                return;
            case 11:
                yv1 yv1Var10 = this.b;
                yv1Var10.W4 = true;
                if (yv1Var10.u8() && !yv1Var10.B4) {
                    yv1Var10.l((int) yv1Var10.w4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = yv1Var10.e5;
                if (i4 != 0) {
                    if (!yv1Var10.a5.isEmpty()) {
                        if (i4 == ((Integer) h50.g(1, yv1Var10.a5)).intValue()) {
                            i = ((Integer) yv1Var10.a5.get(0)).intValue() + 1;
                            yv1Var10.h5 = true;
                        } else {
                            yv1Var10.h5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    yv1Var10.g5 = i;
                    if (!yv1Var10.h5) {
                        i = -i;
                    }
                    yv1Var10.l(i4, 0, true, 0, true, i);
                    yv1Var10.vd();
                    return;
                }
                return;
            case 12:
                this.b.Ia(false);
                return;
            case 13:
                this.b.I8();
                return;
            case 14:
                yv1 yv1Var11 = this.b;
                yv1Var11.showDialog(new lt8((e) yv1Var11, 28, true));
                return;
            case 15:
                yv1 yv1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", yv1Var12.a());
                yv1Var12.presentFragment(new ab2(bundle2));
                return;
            case 16:
                this.b.R8();
                return;
            case 17:
                this.b.Y9();
                return;
            case 18:
                this.b.Z9();
                return;
            case 19:
                this.b.Ba(false);
                return;
            case 20:
                yv1 yv1Var13 = this.b;
                SparseArray[] sparseArrayArr = yv1Var13.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (xa7Var == null && sparseArrayArr[i5].size() != 0) {
                        xa7Var = (xa7) yv1Var13.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    yv1Var13.u6[i5].clear();
                    yv1Var13.v6[i5].clear();
                }
                yv1Var13.K7();
                if (xa7Var != null && ((i2 = xa7Var.k.id) > 0 || (i2 < 0 && yv1Var13.h != null))) {
                    yv1Var13.sc(xa7Var);
                }
                yv1Var13.zd(0, true);
                yv1Var13.Zd(false);
                yv1Var13.Md();
                return;
            case 21:
                this.b.T5(true);
                return;
            case 22:
                yv1 yv1Var14 = this.b;
                xa7 xa7Var2 = yv1Var14.A5;
                if (xa7Var2 != null) {
                    yv1Var14.ja(xa7Var2, false, false);
                    e21.t(yv1Var14.getParentActivity(), Uri.parse(yv1Var14.A5.T0), true, false, false, null, null, false, yv1Var14.getMessagesController().r4.Q2.f, false, false);
                    return;
                }
                return;
            case 23:
                yv1 yv1Var15 = this.b;
                if (nm.g(yv1Var15.A5.W0)) {
                    new u41(h31.a(yv1Var15.getParentActivity()), yv1Var15.Na).i(ki6.M0(2131743643, null)).j();
                    return;
                }
                return;
            case 24:
                yv1 yv1Var16 = this.b;
                if (nm.g(yv1Var16.A5.X0)) {
                    new u41(h31.a(yv1Var16.getParentActivity()), yv1Var16.Na).i(ki6.M0(2131743643, null)).j();
                    return;
                }
                return;
            case 25:
                yv1 yv1Var17 = this.b;
                if (yv1Var17.q1 != null && yv1Var17.getParentActivity() != null) {
                    dz0 h = g59.h(1, null, yv1Var17.q1.getContext(), false);
                    Activity parentActivity = yv1Var17.getParentActivity();
                    wv1 wv1Var = yv1Var17.Na;
                    final am8 am8Var = new am8(parentActivity, (byte) 16);
                    LinearLayout m = rh4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ki6.M0(2131744707, null));
                    textView.setTypeface(nm.o());
                    int i6 = aje.A6;
                    cke.X(textView, i6, wv1Var);
                    textView.setTextSize(1, 20.0f);
                    kd6 kd6Var = new kd6(parentActivity, wv1Var);
                    kd6Var.setText(nm.M2(ki6.N0("SponsoredMessageInfo2Description1"), wv1Var, null));
                    cke.G(kd6Var, aje.Rc, wv1Var);
                    cke.X(kd6Var, i6, wv1Var);
                    kd6Var.setTextSize(1, 14.0f);
                    kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                    kd6Var.setOnLinkPressListener(new jd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            am8 am8Var2 = am8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                            }
                        }
                    });
                    kd6 kd6Var2 = new kd6(parentActivity, null);
                    kd6Var2.setText(nm.M2(ki6.N0("SponsoredMessageInfo2Description2"), wv1Var, null));
                    cke.X(kd6Var2, i6, wv1Var);
                    kd6Var2.setTextSize(1, 14.0f);
                    kd6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
                    kd6Var2.setOnLinkPressListener(new jd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            am8 am8Var2 = am8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                            }
                        }
                    });
                    kd6 kd6Var3 = new kd6(parentActivity, null);
                    kd6Var3.setText(nm.M2(ki6.N0("SponsoredMessageInfo2Description3"), wv1Var, null));
                    cke.X(kd6Var3, i6, wv1Var);
                    kd6Var3.setTextSize(1, 14.0f);
                    kd6Var3.setLineSpacing(nm.M(2.0f), 1.0f);
                    kd6Var3.setOnLinkPressListener(new jd6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            am8 am8Var2 = am8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(am8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = aje.xi;
                    paint.setColor(aje.u0(i7, wv1Var));
                    paint.setStrokeWidth(nm.M(1.0f));
                    vy0 vy0Var = new vy0(parentActivity, paint);
                    vy0Var.setOnClickListener(new g6(parentActivity, (byte) 17));
                    vy0Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                    vy0Var.setText(ki6.M0(2131744708, null));
                    cke.X(vy0Var, i7, wv1Var);
                    int i8 = aje.b5;
                    wu9 e = sie.e(aje.u0(i8, wv1Var), 4.0f);
                    yje M = cke.M(i8);
                    yje e2 = cke.e(i8);
                    vy0Var.setBackground(e);
                    cke.j(vy0Var, e, M, e2, wv1Var);
                    vy0Var.setTextSize(1, 14.0f);
                    vy0Var.setGravity(16);
                    kd6 kd6Var4 = new kd6(parentActivity, null);
                    kd6Var4.setText(nm.M2(ki6.N0("SponsoredMessageInfo2Description4"), wv1Var, null));
                    kd6Var4.setLineSpacing(nm.M(2.0f), 1.0f);
                    cke.X(kd6Var4, i6, wv1Var);
                    kd6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(textView);
                    kd6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(kd6Var, nqh.t(-1, -2, 0, 0, 18, 0, 0));
                    kd6Var2.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(kd6Var2, nqh.t(-1, -2, 0, 0, 24, 0, 0));
                    kd6Var3.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(kd6Var3, nqh.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(vy0Var, nqh.t(-2, 34, 1, 22, 14, 22, 0));
                    kd6Var4.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(kd6Var4, nqh.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(am8Var.getContext());
                    scrollView.addView(m);
                    am8Var.addView(scrollView, nqh.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = am8Var;
                    h.show();
                    return;
                }
                return;
            case 26:
                this.b.W8();
                return;
            case 27:
                yv1 yv1Var18 = this.b;
                xa7 xa7Var3 = yv1Var18.M5;
                if (xa7Var3 != null) {
                    yv1Var18.l(xa7Var3.j1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                yv1 yv1Var19 = this.b;
                if (yv1Var19.t8()) {
                    str = "";
                }
                yv1Var19.Ma(str);
                return;
            default:
                yv1 yv1Var20 = this.b;
                yv1Var20.o6();
                yv1Var20.R3.m(yv1Var20.q6, ki6.M0(2131752823, null), 18);
                return;
        }
    }
}
