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
public final class zl1 implements View.OnClickListener {
    public final byte a;
    public final ov1 b;

    public zl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void onClick(View view) {
        ov1 ov1Var;
        boolean z;
        int i;
        int i2;
        z77 z77Var = null;
        String str = null;
        switch (this.a) {
            case 0:
                ov1 ov1Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ov1Var2.r);
                ov1Var2.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 1:
                ov1 ov1Var3 = this.b;
                o76.i1(ov1Var3, ov1Var3.S1, ov1Var3.T1, ov1Var3.l6, false);
                return;
            case 2:
                ov1 ov1Var4 = this.b;
                if (ov1Var4.Z3 != null) {
                    ov1Var4.lc(!ov1Var4.yd.f);
                    return;
                }
                return;
            case 3:
                this.b.Ib(!ov1Var.D0.O);
                return;
            case 4:
                ov1 ov1Var5 = this.b;
                sr1 sr1Var = ov1Var5.X1;
                if (sr1Var != null) {
                    sr1Var.setReversed(true);
                    ov1Var5.X1.getAdapter().l0 = true;
                    ov1Var5.x5();
                }
                ov1Var5.h3.setVisibility(8);
                ov1Var5.i3.setVisibility(8);
                ov1Var5.C3 = true;
                ov1Var5.D3 = null;
                ov1Var5.E3 = null;
                ov1Var5.k0.setSearchFieldHint(ue6.M0(2131745477, null));
                ov1Var5.k0.setSearchFieldCaption(ue6.M0(2131745486, null));
                gl.F3(ov1Var5.k0.getSearchField());
                ov1Var5.k0.o();
                return;
            case 5:
                ov1 ov1Var6 = this.b;
                if (ov1Var6.getParentActivity() != null) {
                    r7 r7Var = ov1Var6.k0;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    ov1Var6.showDialog((yx0) ij.o(ov1Var6.getParentActivity(), new ws1(ov1Var6), ov1Var6.Da).a);
                    return;
                }
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                boolean z2 = false;
                ov1 ov1Var7 = this.b;
                long j = ov1Var7.l6;
                TLRPC.User user = ov1Var7.f;
                TLRPC.Chat chat = ov1Var7.e;
                TLRPC.EncryptedChat encryptedChat = ov1Var7.h;
                if (ov1Var7.c2.getTag(2131296587) != null) {
                    z2 = true;
                }
                ij.g0(ov1Var7, j, user, chat, encryptedChat, z2, ov1Var7.s8, new qn1(ov1Var7, (byte) 2), ov1Var7.Da);
                return;
            case 8:
                this.b.x8();
                return;
            case 9:
                ov1 ov1Var8 = this.b;
                if (ov1Var8.r4 != null) {
                    s3c s3cVar = ov1Var8.getMessagesController().h4;
                    long j2 = ov1Var8.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = ov1Var8.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    s3cVar.z(i3, j2, false);
                } else {
                    z = false;
                }
                ov1Var8.yd();
                ov1Var8.Nc(z);
                ov1Var8.xd(true);
                return;
            case 10:
                ov1 ov1Var9 = this.b;
                long j3 = ov1Var9.l6;
                if (ov1Var9.h != null) {
                    j3 = ov1Var9.f.id;
                }
                ov1Var9.Rc = false;
                ov1Var9.getMessagesController().f2(j3, ov1Var9.f, ov1Var9.e);
                ov1Var9.xd(true);
                ov1Var9.Uc(true);
                return;
            case 11:
                ov1 ov1Var10 = this.b;
                ov1Var10.R4 = true;
                if (ov1Var10.i8() && !ov1Var10.x4) {
                    ov1Var10.J((int) ov1Var10.s4, 0, 0, 0, true, true);
                    return;
                }
                int i4 = ov1Var10.Z4;
                if (i4 != 0) {
                    if (!ov1Var10.V4.isEmpty()) {
                        if (i4 == ((Integer) m00.g(1, ov1Var10.V4)).intValue()) {
                            i = ((Integer) ov1Var10.V4.get(0)).intValue() + 1;
                            ov1Var10.c5 = true;
                        } else {
                            ov1Var10.c5 = false;
                            i = i4 - 1;
                        }
                    } else {
                        i = 0;
                    }
                    ov1Var10.b5 = i;
                    if (!ov1Var10.c5) {
                        i = -i;
                    }
                    ov1Var10.J(i4, 0, 0, i, true, true);
                    ov1Var10.ad();
                    return;
                }
                return;
            case 12:
                this.b.wa(false);
                return;
            case 13:
                this.b.w8();
                return;
            case 14:
                ov1 ov1Var11 = this.b;
                ov1Var11.showDialog(new kp8((e) ov1Var11, 28, true));
                return;
            case 15:
                this.b.F8();
                return;
            case 16:
                ov1 ov1Var12 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ov1Var12.a());
                ov1Var12.presentFragment(new ha2(bundle2));
                return;
            case 17:
                this.b.M9();
                return;
            case 18:
                this.b.N9();
                return;
            case 19:
                this.b.pa(false);
                return;
            case 20:
                ov1 ov1Var13 = this.b;
                SparseArray[] sparseArrayArr = ov1Var13.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (z77Var == null && sparseArrayArr[i5].size() != 0) {
                        z77Var = (z77) ov1Var13.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    ov1Var13.p6[i5].clear();
                    ov1Var13.q6[i5].clear();
                }
                ov1Var13.A7();
                if (z77Var != null && ((i2 = z77Var.k.id) > 0 || (i2 < 0 && ov1Var13.h != null))) {
                    ov1Var13.bc(z77Var);
                }
                ov1Var13.ed(0, true);
                ov1Var13.Ed(false);
                ov1Var13.rd();
                return;
            case 21:
                this.b.L5(true);
                return;
            case 22:
                ov1 ov1Var14 = this.b;
                z77 z77Var2 = ov1Var14.v5;
                if (z77Var2 != null) {
                    ov1Var14.X9(z77Var2, false, false);
                    y01.t(ov1Var14.getParentActivity(), Uri.parse(ov1Var14.v5.T0), true, false, false, null, null, false, ov1Var14.getMessagesController().l4.J2.f, false, false);
                    return;
                }
                return;
            case 23:
                this.b.K8();
                return;
            case 24:
                ov1 ov1Var15 = this.b;
                if (gl.g(ov1Var15.v5.W0)) {
                    new p31(a21.a(ov1Var15.getParentActivity()), ov1Var15.Da).i(ue6.M0(2131743839, null)).j();
                    return;
                }
                return;
            case 25:
                ov1 ov1Var16 = this.b;
                if (gl.g(ov1Var16.v5.X0)) {
                    new p31(a21.a(ov1Var16.getParentActivity()), ov1Var16.Da).i(ue6.M0(2131743839, null)).j();
                    return;
                }
                return;
            case 26:
                ov1 ov1Var17 = this.b;
                if (ov1Var17.m1 != null && ov1Var17.getParentActivity() != null) {
                    yx0 h = jm9.h(1, null, ov1Var17.m1.getContext(), false);
                    Activity parentActivity = ov1Var17.getParentActivity();
                    mv1 mv1Var = ov1Var17.Da;
                    final xv8 xv8Var = new xv8(parentActivity, (byte) 11);
                    LinearLayout l = nf4.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ue6.M0(2131744903, null));
                    textView.setTypeface(gl.o());
                    int i6 = zsb.G6;
                    xtb.X(textView, i6, mv1Var);
                    textView.setTextSize(1, 20.0f);
                    t96 t96Var = new t96(parentActivity, mv1Var);
                    t96Var.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description1"), mv1Var, null));
                    xtb.G(t96Var, zsb.Xc, mv1Var);
                    xtb.X(t96Var, i6, mv1Var);
                    t96Var.setTextSize(1, 14.0f);
                    t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var.setOnLinkPressListener(new s96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xv8 xv8Var2 = xv8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                            }
                        }
                    });
                    t96 t96Var2 = new t96(parentActivity, null);
                    t96Var2.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description2"), mv1Var, null));
                    xtb.X(t96Var2, i6, mv1Var);
                    t96Var2.setTextSize(1, 14.0f);
                    t96Var2.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var2.setOnLinkPressListener(new s96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xv8 xv8Var2 = xv8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                            }
                        }
                    });
                    t96 t96Var3 = new t96(parentActivity, null);
                    t96Var3.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description3"), mv1Var, null));
                    xtb.X(t96Var3, i6, mv1Var);
                    t96Var3.setTextSize(1, 14.0f);
                    t96Var3.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var3.setOnLinkPressListener(new s96() {
                        @Override
                        public final void a(ClickableSpan clickableSpan) {
                            byte b = r2;
                            xv8 xv8Var2 = xv8Var;
                            switch (b) {
                                case 0:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                case 1:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                                default:
                                    clickableSpan.onClick(xv8Var2);
                                    return;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = zsb.Fi;
                    paint.setColor(zsb.v0(i7, mv1Var));
                    paint.setStrokeWidth(gl.M(1.0f));
                    qx0 qx0Var = new qx0(parentActivity, paint);
                    qx0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    qx0Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                    qx0Var.setText(ue6.M0(2131744904, null));
                    xtb.X(qx0Var, i7, mv1Var);
                    int i8 = zsb.h5;
                    rf0 e = rsb.e(zsb.v0(i8, mv1Var), 4.0f);
                    ttb M = xtb.M(i8);
                    ttb e2 = xtb.e(i8);
                    qx0Var.setBackground(e);
                    xtb.j(qx0Var, e, M, e2, mv1Var);
                    qx0Var.setTextSize(1, 14.0f);
                    qx0Var.setGravity(16);
                    t96 t96Var4 = new t96(parentActivity, null);
                    t96Var4.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description4"), mv1Var, null));
                    t96Var4.setLineSpacing(gl.M(2.0f), 1.0f);
                    xtb.X(t96Var4, i6, mv1Var);
                    t96Var4.setTextSize(1, 14.0f);
                    textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(textView);
                    t96Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var, rxe.t(-1, -2, 0, 0, 18, 0, 0));
                    t96Var2.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var2, rxe.t(-1, -2, 0, 0, 24, 0, 0));
                    t96Var3.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var3, rxe.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(qx0Var, rxe.t(-2, 34, 1, 22, 14, 22, 0));
                    t96Var4.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var4, rxe.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(xv8Var.getContext());
                    scrollView.addView(l);
                    xv8Var.addView(scrollView, rxe.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = xv8Var;
                    h.show();
                    return;
                }
                return;
            case 27:
                ov1 ov1Var18 = this.b;
                z77 z77Var3 = ov1Var18.H5;
                if (z77Var3 != null) {
                    ov1Var18.J(z77Var3.e1(), 0, 0, 0, true, true);
                    return;
                }
                return;
            case 28:
                ov1 ov1Var19 = this.b;
                if (ov1Var19.h8()) {
                    str = "";
                }
                ov1Var19.Aa(str);
                return;
            default:
                ov1 ov1Var20 = this.b;
                ov1Var20.h6();
                ov1Var20.N3.m(ov1Var20.l6, ue6.M0(2131752853, null), 18);
                return;
        }
    }
}
