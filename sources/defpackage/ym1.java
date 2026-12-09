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
public final class ym1 implements View.OnClickListener {
    public final byte a;
    public final kw1 b;

    public ym1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void onClick(View view) {
        kw1 kw1Var;
        boolean z;
        int i;
        int i2;
        pa7 pa7Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                kw1 kw1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", kw1Var2.r);
                kw1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                kw1 kw1Var3 = this.b;
                fa6.i1(kw1Var3, kw1Var3.S1, kw1Var3.T1, kw1Var3.l6, false);
                return;
            case 2:
                kw1 kw1Var4 = this.b;
                if (kw1Var4.Z3 != null) {
                    kw1Var4.oc(!kw1Var4.Dd.f);
                    return;
                }
                return;
            case 3:
                this.b.Kb(!kw1Var.D0.O);
                return;
            case 4:
                kw1 kw1Var5 = this.b;
                qs1 qs1Var = kw1Var5.X1;
                if (qs1Var != null) {
                    qs1Var.setReversed(true);
                    kw1Var5.X1.getAdapter().l0 = true;
                    kw1Var5.y5();
                }
                kw1Var5.h3.setVisibility(8);
                kw1Var5.i3.setVisibility(8);
                kw1Var5.C3 = true;
                kw1Var5.D3 = null;
                kw1Var5.E3 = null;
                kw1Var5.k0.setSearchFieldHint(kh6.M0(2131745421, null));
                kw1Var5.k0.setSearchFieldCaption(kh6.M0(2131745430, null));
                bm.H3(kw1Var5.k0.getSearchField());
                kw1Var5.k0.o();
                return;
            case 5:
                kw1 kw1Var6 = this.b;
                if (kw1Var6.getParentActivity() != null) {
                    t7 t7Var = kw1Var6.k0;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    kw1Var6.showDialog((vy0) dk.o(kw1Var6.getParentActivity(), new st1(kw1Var6), kw1Var6.Da).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                kw1 kw1Var7 = this.b;
                long j = kw1Var7.l6;
                TLRPC.User user = kw1Var7.f;
                TLRPC.Chat chat = kw1Var7.e;
                TLRPC.EncryptedChat encryptedChat = kw1Var7.h;
                if (kw1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                dk.g0(kw1Var7, j, user, chat, encryptedChat, z2, kw1Var7.s8, new oo1(kw1Var7, (byte) 2), kw1Var7.Da);
                return;
            case 8:
                this.b.y8();
                return;
            case 9:
                kw1 kw1Var8 = this.b;
                if (kw1Var8.r4 != null) {
                    f7c f7cVar = kw1Var8.getMessagesController().j4;
                    long j2 = kw1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = kw1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    f7cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                kw1Var8.Cd();
                kw1Var8.Qc(z);
                kw1Var8.Bd(true);
                return;
            case 10:
                kw1 kw1Var9 = this.b;
                long j3 = kw1Var9.l6;
                if (kw1Var9.h != null) {
                    j3 = kw1Var9.f.id;
                }
                kw1Var9.Wc = false;
                kw1Var9.getMessagesController().f2(j3, kw1Var9.f, kw1Var9.e);
                kw1Var9.Bd(true);
                kw1Var9.Yc(true);
                return;
            case 11:
                kw1 kw1Var10 = this.b;
                kw1Var10.R4 = true;
                if (kw1Var10.j8() && !kw1Var10.x4) {
                    kw1Var10.k((int) kw1Var10.s4, 0, true, 0, true, 0);
                    return;
                }
                int i4 = kw1Var10.Z4;
                if (i4 != 0) {
                    if (!kw1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) k10.g(1, kw1Var10.V4)).intValue()) {
                            i = ((Integer) kw1Var10.V4.get(0)).intValue() + 1;
                            kw1Var10.c5 = true;
                        } else {
                            kw1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    kw1Var10.b5 = i;
                    if (!kw1Var10.c5) {
                        i = -i;
                    }
                    kw1Var10.k(i4, 0, true, 0, true, i);
                    kw1Var10.ed();
                    return;
                }
                return;
            case 12:
                this.b.xa(false);
                return;
            case 13:
                this.b.x8();
                return;
            case 14:
                kw1 kw1Var11 = this.b;
                kw1Var11.showDialog(new ys8((e) kw1Var11, 28, true));
                return;
            case 15:
                kw1 kw1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", kw1Var12.a());
                kw1Var12.presentFragment(new eb2(bundle2));
                return;
            case 16:
                this.b.G8();
                return;
            case 17:
                this.b.N9();
                return;
            case 18:
                this.b.O9();
                return;
            case 19:
                this.b.qa(false);
                return;
            case 20:
                kw1 kw1Var13 = this.b;
                SparseArray[] sparseArrayArr = kw1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (pa7Var == null && sparseArrayArr[i5].size() != 0) {
                        pa7Var = (pa7) kw1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    kw1Var13.p6[i5].clear();
                    kw1Var13.q6[i5].clear();
                }
                kw1Var13.B7();
                if (pa7Var != null && ((i2 = pa7Var.k.id) > 0 || (i2 < 0 && kw1Var13.h != null))) {
                    kw1Var13.ec(pa7Var);
                }
                kw1Var13.id(0, true);
                kw1Var13.Id(false);
                kw1Var13.vd();
                return;
            case 21:
                this.b.M5(true);
                return;
            case 22:
                kw1 kw1Var14 = this.b;
                pa7 pa7Var2 = kw1Var14.v5;
                if (pa7Var2 != null) {
                    kw1Var14.Y9(pa7Var2, false, false);
                    v11.t(kw1Var14.getParentActivity(), Uri.parse(kw1Var14.v5.T0), true, false, false, null, null, false, kw1Var14.getMessagesController().n4.L2.f, false, false);
                    return;
                }
                return;
            case 23:
                kw1 kw1Var15 = this.b;
                if (bm.g(kw1Var15.v5.W0)) {
                    new m41(x21.a(kw1Var15.getParentActivity()), kw1Var15.Da).i(kh6.M0(2131743780, null)).j();
                    return;
                }
                return;
            case 24:
                kw1 kw1Var16 = this.b;
                if (bm.g(kw1Var16.v5.X0)) {
                    new m41(x21.a(kw1Var16.getParentActivity()), kw1Var16.Da).i(kh6.M0(2131743780, null)).j();
                    return;
                }
                return;
            case 25:
                this.b.L8();
                return;
            case 26:
                kw1 kw1Var17 = this.b;
                if (kw1Var17.m1 != null && kw1Var17.getParentActivity() != null) {
                    vy0 h = op9.h(1, null, kw1Var17.m1.getContext(), false);
                    Activity parentActivity = kw1Var17.getParentActivity();
                    iw1 iw1Var = kw1Var17.Da;
                    final mz8 mz8Var = new mz8(parentActivity, (byte) 11);
                    LinearLayout l = lu2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(kh6.M0(2131744844, null));
                    textView.setTypeface(bm.o());
                    int i6 = nwb.G6;
                    lxb.X(textView, i6, iw1Var);
                    textView.setTextSize(1, 20.0f);
                    ic6 ic6Var = new ic6(parentActivity, iw1Var);
                    ic6Var.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description1"), iw1Var, null));
                    lxb.G(ic6Var, nwb.Xc, iw1Var);
                    lxb.X(ic6Var, i6, iw1Var);
                    ic6Var.setTextSize(1, 14.0f);
                    ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var.setOnLinkPressListener(new hc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            mz8 mz8Var2 = mz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                            }
                        }
                    });
                    ic6 ic6Var2 = new ic6(parentActivity, null);
                    ic6Var2.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description2"), iw1Var, null));
                    lxb.X(ic6Var2, i6, iw1Var);
                    ic6Var2.setTextSize(1, 14.0f);
                    ic6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var2.setOnLinkPressListener(new hc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            mz8 mz8Var2 = mz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                            }
                        }
                    });
                    ic6 ic6Var3 = new ic6(parentActivity, null);
                    ic6Var3.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description3"), iw1Var, null));
                    lxb.X(ic6Var3, i6, iw1Var);
                    ic6Var3.setTextSize(1, 14.0f);
                    ic6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var3.setOnLinkPressListener(new hc6() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            mz8 mz8Var2 = mz8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = nwb.Di;
                    paint.setColor(nwb.w0(i7, iw1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    ny0Var.setText(kh6.M0(2131744845, null));
                    lxb.X(ny0Var, i7, iw1Var);
                    int i8 = nwb.h5;
                    pg0 e = ewb.e(nwb.w0(i8, iw1Var), 4.0f);
                    hxb M = lxb.M(i8);
                    hxb e2 = lxb.e(i8);
                    ny0Var.setBackground(e);
                    lxb.j(ny0Var, e, M, e2, iw1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    ic6 ic6Var4 = new ic6(parentActivity, null);
                    ic6Var4.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description4"), iw1Var, null));
                    ic6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    lxb.X(ic6Var4, i6, iw1Var);
                    ic6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(textView);
                    ic6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var, k1f.t(-1, -2, 0, 0, 18, 0, 0));
                    ic6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var2, k1f.t(-1, -2, 0, 0, 24, 0, 0));
                    ic6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var3, k1f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(ny0Var, k1f.t(-2, 34, 1, 22, 14, 22, 0));
                    ic6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var4, k1f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(mz8Var.getContext());
                    scrollView.addView(l);
                    mz8Var.addView(scrollView, k1f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = mz8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                kw1 kw1Var18 = this.b;
                pa7 pa7Var3 = kw1Var18.H5;
                if (pa7Var3 != null) {
                    kw1Var18.k(pa7Var3.f1(), 0, true, 0, true, 0);
                    return;
                }
                return;
            case 28:
                kw1 kw1Var19 = this.b;
                if (kw1Var19.i8()) {
                    str = "";
                }
                kw1Var19.Ba(str);
                return;
            default:
                kw1 kw1Var20 = this.b;
                kw1Var20.i6();
                kw1Var20.N3.m(kw1Var20.l6, kh6.M0(2131752854, null), 18);
                return;
        }
    }
}
