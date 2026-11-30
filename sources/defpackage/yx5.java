package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class yx5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public yx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        privacySettingsActivity.getClass();
        ((AlertDialog$Builder) this.c).a.M0.run();
        Integer num = (Integer) view.getTag();
        if (num.intValue() == 0) {
            i = 30;
        } else if (num.intValue() == 1) {
            i = 90;
        } else if (num.intValue() == 2) {
            i = 182;
        } else if (num.intValue() == 3) {
            i = 365;
        } else if (num.intValue() == 4) {
            i = 548;
        } else if (num.intValue() == 5) {
            i = 730;
        } else {
            i = 0;
        }
        id idVar = new id(3, null, privacySettingsActivity.getParentActivity());
        idVar.j0 = false;
        idVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new yq8(privacySettingsActivity, idVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        nr8 nr8Var = (nr8) this.b;
        p59 p59Var = (p59) this.c;
        boolean z = nr8Var.w;
        nr8Var.w = !z;
        if (!z) {
            p59Var.H(36);
            p59Var.K(69);
        } else {
            p59Var.H(69);
            p59Var.K(99);
        }
        p59Var.start();
    }

    private final void c(View view) {
        RectF rectF = ProfileActivity.Z6;
        w21.e();
        n01.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
    }

    private final void d(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        if (channelParticipant != null) {
            tL_chatBannedRights = channelParticipant.banned_rights;
        } else {
            tL_chatBannedRights = null;
        }
        zd2 zd2Var = new zd2(j, j2, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
        zd2Var.Y0 = new ut8(profileActivity, chat, zd2Var);
        profileActivity.presentFragment(zd2Var);
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        char c;
        char c2;
        String a0;
        int i2;
        int i3;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num;
        p98 p98Var;
        StringBuilder sb;
        int i9;
        long j;
        int i10;
        int i11;
        int i12 = 8;
        boolean z3 = false;
        int i13 = 1;
        switch (this.a) {
            case 0:
                fy5 fy5Var = (fy5) this.b;
                dy5 dy5Var = (dy5) this.c;
                TLRPC.InputPeer j1 = ef7.s1(fy5Var.a).j1(a77.B1(fy5Var.w1));
                if (fy5Var.v1 == 2) {
                    if (fy5Var.w1 != fy5Var.x1) {
                        if (fy5Var.s1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dy5Var.a(j1, z, false, false);
                    }
                } else {
                    fy5Var.y1 = j1;
                }
                fy5Var.dismiss();
                return;
            case 1:
                sz5 sz5Var = (sz5) this.b;
                e eVar = (e) this.c;
                sz5Var.R.dismiss();
                if (sz5Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i14 = sz5Var.d0;
                    if (i14 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i14 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    gk3 gk3Var = new gk3(bundle);
                    gk3Var.E2 = new g44(sz5Var, gk3Var, (byte) 9);
                    eVar.presentFragment(gk3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", sz5Var.d0);
                e61 e61Var = new e61(bundle2);
                e61Var.d = sz5Var.g0;
                e61Var.Y();
                eVar.presentFragment(e61Var);
                return;
            case 2:
                h16[] h16VarArr = (h16[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((ud6[]) this.b)[0] = ((h16) view).getCurrentLocale();
                for (int i15 = 0; i15 < 2; i15++) {
                    h16 h16Var = h16VarArr[i15];
                    if (i15 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h16Var.a.a(z2, true);
                }
                return;
            case 3:
                s66 s66Var = (s66) this.b;
                Context context = (Context) this.c;
                e eVar2 = s66Var.F2;
                int i16 = s66Var.c2;
                if (i16 != 11 && i16 != 34) {
                    if (i16 != 19 && i16 != 32 && !s66Var.k1()) {
                        if (i16 != 18 && i16 != 20 && i16 != 24 && i16 != 25 && i16 != 26 && i16 != 29 && i16 != 22 && i16 != 23 && i16 != 21 && i16 != 27 && i16 != 28 && i16 != 30 && i16 != 35) {
                            if (!wec.h(s66Var.a).p() && !ef7.s1(s66Var.a).M3() && !s66Var.I2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, s66.m1(i16)));
                                    s66Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            s66Var.dismiss();
                            return;
                        }
                        hl.g(s66Var.c1());
                        s66Var.dismiss();
                        return;
                    }
                    yg1 yg1Var = s66Var.X1;
                    if (yg1Var.b) {
                        if (wec.h(s66Var.a).p() && on0.k()) {
                            ym0.i(s66Var.V1, s66Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s66Var.J0, context);
                        alertDialog$Builder.a.S = xd6.M0(2131746753, null);
                        if (s66Var.j1()) {
                            i = 2131746751;
                        } else {
                            i = 2131746752;
                        }
                        alertDialog$Builder.a.U = hl.T2(xd6.M0(i, null));
                        alertDialog$Builder.j(xd6.M0(2131752109, null), new c66(s66Var, (byte) 0));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), new d85((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (yg1Var.a) {
                        if (yg1Var.c == 0) {
                            if (yg1Var.e && on0.k()) {
                                s66Var.a2 = true;
                                s66Var.s2.e0 = false;
                                e eVar3 = s66Var.r1;
                                yg1 yg1Var2 = s66Var.X1;
                                x89 x89Var = new x89(eVar3, yg1Var2.h, yg1Var2.k);
                                x89Var.show();
                                x89Var.I0 = new o1(s66Var, (byte) 24);
                                return;
                            }
                            s66Var.a1();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(s66Var.getContext());
                        de0 de0Var = new de0(s66Var.getContext());
                        de0Var.setRoundRadius(hl.M(30.0f));
                        frameLayout.addView(de0Var, rwe.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(xrb.w0(null, xrb.h5, false));
                        frameLayout.addView(new h66(s66Var.getContext(), paint, s66Var.getContext().getDrawable(2131231132)), rwe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(s66Var.getContext());
                        imageView.setImageResource(2131232064);
                        vsb.s(imageView, xrb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, rwe.e(24, 24, 17));
                        de0 de0Var2 = new de0(s66Var.getContext());
                        de0Var2.setRoundRadius(hl.M(30.0f));
                        frameLayout.addView(de0Var2, rwe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(s66Var.getContext());
                        frameLayout2.addView(frameLayout, rwe.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        vsb.X(textView, xrb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, rwe.t(-1, -2, 0, 24, 80, 24, 0));
                        rb0 rb0Var = new rb0((trb) null);
                        TLRPC.Chat M0 = ef7.s1(s66Var.a).M0(Long.valueOf(-s66Var.X1.c));
                        rb0Var.p(M0);
                        de0Var.g(M0, rb0Var);
                        rb0 rb0Var2 = new rb0((trb) null);
                        TLRPC.Chat M02 = ef7.s1(s66Var.a).M0(Long.valueOf(-s66Var.V1));
                        rb0Var2.p(M02);
                        de0Var2.g(M02, rb0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        jl9.q("ReplaceBoostChannelDescription", null, 2131745989, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(xd6.M0(2131745991, null), new c66(s66Var, (byte) 1));
                        alertDialog$Builder2.g(xd6.M0(2131752562, null), new d85((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i17 = yg1Var.f;
                        if (i17 != 0) {
                            ym0.g(i17);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                jj.x((Context) this.c, xd6.M0(2131750834, null), xd6.M0(2131745230, null), -1L, new s76((c86) this.b, (byte) 0));
                return;
            case 5:
                c86 c86Var = (c86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (c86Var.e == null) {
                    z76 z76Var = c86Var.f;
                    if (z76Var.e.h) {
                        int i18 = -c86Var.N;
                        c86Var.N = i18;
                        hl.B3(i18, z76Var, null);
                        return;
                    }
                    tob tobVar = (tob) view;
                    Switch r4 = tobVar.e;
                    tobVar.setChecked(!r4.h);
                    a86 a86Var = c86Var.r;
                    if (r4.h) {
                        i12 = 0;
                    }
                    a86Var.setVisibility(i12);
                    hl.r(runnableArr[0]);
                    boolean z4 = r4.h;
                    z76 z76Var2 = c86Var.f;
                    if (z4) {
                        z76Var2.setChecked(false);
                        c86Var.f.setCheckBoxIcon(2131232532);
                        c86Var.h.setText(xd6.M0(2131754186, null));
                        v76 v76Var = new v76(c86Var, (byte) 1);
                        runnableArr[0] = v76Var;
                        hl.e3(v76Var, 60L);
                        return;
                    }
                    z76Var2.setCheckBoxIcon(0);
                    c86Var.h.setText(xd6.M0(2131754187, null));
                    v76 v76Var2 = new v76(c86Var, (byte) 2);
                    runnableArr[0] = v76Var2;
                    hl.d3(v76Var2);
                    return;
                }
                return;
            case 6:
                df6 df6Var = (df6) this.b;
                df6Var.A0((ye6) this.c);
                xe6 xe6Var = df6Var.P0;
                if (xe6Var != null) {
                    xe6Var.dismiss();
                    return;
                }
                return;
            case 7:
                nh6 nh6Var = (nh6) this.b;
                Context context2 = (Context) this.c;
                String string = nh6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i19 = lastIndexOf + 1;
                    obj.c = i19;
                    spannableStringBuilder.setSpan(new qqb(obj, 0), indexOf, i19, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = xd6.M0(2131748474, null);
                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131748478, null));
                int i20 = nh6Var.H;
                int i21 = i20 / 86400;
                int i22 = i20 % 86400;
                int i23 = i22 / 3600;
                int i24 = (i22 % 3600) / 60;
                if (i21 == 0 && i23 == 0) {
                    i24 = Math.max(1, i24);
                }
                if (i21 != 0 && i23 != 0) {
                    c = 0;
                    a0 = xd6.a0(null, null, 2131748481, xd6.G(i21, "Days", new Object[0]), xd6.G(i23, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i23 != 0 && i24 != 0) {
                        c2 = 1;
                        a0 = xd6.a0(null, null, 2131748481, xd6.G(i23, "Hours", new Object[0]), xd6.G(i24, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i21 != 0) {
                            a0 = xd6.a0(null, null, 2131748480, xd6.G(i21, "Days", new Object[0]));
                        } else if (i23 != 0) {
                            a0 = xd6.a0(null, null, 2131748480, xd6.G(i21, "Hours", new Object[0]));
                        } else {
                            a0 = xd6.a0(null, null, 2131748480, xd6.G(i24, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = hl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(xd6.M0(2131748482, null), new n25(nh6Var, (byte) 25));
                alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                vh6 vh6Var = (vh6) this.b;
                Context context3 = (Context) this.c;
                ak6 ak6Var = vh6Var.E;
                if (ak6Var.W.getTag() == null) {
                    if (vh6Var.n.has_recovery) {
                        ak6Var.A1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i2 = ((e) ak6Var).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_requestPasswordRecovery, new th6(vh6Var, (byte) 1), 10);
                        return;
                    }
                    hl.u1(vh6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = xd6.M0(2131745790, null);
                    alertDialog$Builder4.a.U = xd6.M0(2131745792, null);
                    alertDialog$Builder4.j(xd6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(xd6.M0(2131745836, null), new n25(vh6Var, (byte) 26));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                dj6 dj6Var = (dj6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = dj6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = dj6Var.s0) != null) {
                    dj6Var.v0.p1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!dj6Var.g0) {
                    bj6 bj6Var = dj6Var.w;
                    if ((bj6Var == null || bj6Var.getVisibility() == 8) && !dj6Var.l0) {
                        if (dj6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = dj6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = dj6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i3 = 1;
                            } catch (Exception e) {
                                i3 = 1;
                                ed4.g(e, true);
                            }
                            dj6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = xd6.M0(2131745790, null);
                            Object[] objArr = new Object[i3];
                            objArr[0] = dj6Var.b;
                            alertDialog$Builder5.a.U = hl.T2(xd6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(xd6.M0(2131751403, null), new g44(dj6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(xd6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(xd6.M0(2131751405, null), new si6(dj6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (dj6Var.v0.W.getTag() == null) {
                            dj6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 10:
                zj6 zj6Var = (zj6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = zj6Var.R;
                if (toast != null) {
                    toast.cancel();
                    zj6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i25 = zj6Var.P;
                if (i25 > 0 && currentTimeMillis - zj6Var.Q > 1500) {
                    i4 = 0;
                    zj6Var.P = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i25;
                }
                int i26 = i5 + 1;
                zj6Var.P = i26;
                zj6Var.Q = currentTimeMillis;
                if (i26 >= 5) {
                    zj6Var.P = i4;
                    zj6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(zj6Var.getContext());
                    alertDialog$Builder6.a.S = xd6.M0(2131745206, null);
                    if (g11.a) {
                        i6 = 2131751596;
                    } else {
                        i6 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{xd6.M0(i6, null), xd6.M0(2131751570, null)}, new r20(zj6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i26 > 1) {
                    Toast makeText = Toast.makeText(context5, xd6.G(5 - i26, "DebugMenuLoginToast", new Object[0]), 0);
                    zj6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                a77 a77Var = (a77) this.c;
                i97 i97Var = ((g97) this.b).d;
                if (!i97Var.c0(a77Var)) {
                    i97Var.getOrCreateStoryViewer().J(i97Var.getParentActivity(), a77Var.l, hab.a(i97Var.f));
                    return;
                }
                return;
            case 12:
                ((ep7) this.b).finishPreviewFragment();
                ((oo7) this.c).run();
                return;
            case 13:
                jz0 jz0Var = (jz0) this.c;
                if (!((pv7) this.b).g2) {
                    jz0Var.run();
                    return;
                }
                return;
            case 14:
                sw7 sw7Var = (sw7) this.b;
                ngc ngcVar = (ngc) this.c;
                d51 d51Var = sw7Var.q1;
                if (d51Var.e0 && !d51Var.R) {
                    hl.u1(sw7Var.n1);
                    ngcVar.a(Long.valueOf(sw7Var.s1));
                    return;
                }
                return;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i7 = 144;
                } else {
                    i7 = 128;
                }
                editTextBoldCursor.setInputType(i7 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i8 = xrb.l6;
                } else {
                    i8 = xrb.H6;
                }
                vsb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).n0(view, (String) this.c);
                return;
            case 17:
                t98 t98Var = (t98) this.b;
                ((agb) t98Var.G1).h(new io8(t98Var.z0.f, 14, false));
                ((nx0) this.c).dismiss();
                return;
            case 18:
                t98 t98Var2 = (t98) this.b;
                xab xabVar = (xab) this.c;
                jgb jgbVar = t98Var2.z0;
                if (xabVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i27 = (xabVar.b.longValue() > 0L ? 1 : (xabVar.b.longValue() == 0L ? 0 : -1));
                    Long l = xabVar.b;
                    if (i27 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (xabVar.e && (num = xabVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        jgbVar.L(new cv1(bundle4));
                        return;
                    }
                    jgbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                w21 Q = new e31(t98Var2.S0, t98Var2.r0).Q(2131624012, 36, xd6.M0(2131744310, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                t98 t98Var3 = ((o98) this.b).x;
                xy3 alert = ((rbb) this.c).getAlert();
                if (alert != null && (p98Var = t98Var3.G1) != null) {
                    ((agb) p98Var).h(alert);
                    t98Var3.j1.a();
                    return;
                }
                return;
            case 20:
                wa8 wa8Var = (wa8) this.b;
                trb trbVar = (trb) this.c;
                ArrayList arrayList = wa8Var.F1;
                ArrayList arrayList2 = wa8Var.G1;
                e eVar4 = wa8Var.s1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = wa8Var.H1;
                if (wa8Var.D1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(wa8Var.getContext());
                    alertDialog$Builder7.a.S = xd6.M0(2131754437, null);
                    alertDialog$Builder7.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{xd6.M0(2131751674, null), xd6.M0(2131754368, null)}, new sa8(wa8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", wv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        gl glVar = (gl) arrayList2.get(size);
                        boolean z5 = glVar.d;
                        int i28 = i13;
                        ?? r7 = glVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = glVar.c(z3);
                            }
                            for (int i29 = z3; i29 < r7.size(); i29++) {
                                sb.insert(lastIndexOf2, ((String) r7.get(i29)) + "\n");
                            }
                        }
                        size--;
                        i13 = i28;
                        z3 = false;
                    }
                    i9 = i13;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        gl glVar2 = (gl) arrayList.get(size2);
                        boolean z6 = glVar2.d;
                        ArrayList arrayList3 = glVar2.a;
                        if (z6) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                    restrictionReason.text = sb.toString();
                    restrictionReason.reason = "";
                    restrictionReason.platform = "";
                    tL_userContact_old2.restriction_reason.add(restrictionReason);
                } else {
                    i9 = 1;
                }
                boolean z7 = eVar4 instanceof cv1;
                if (z7) {
                    cv1 cv1Var = (cv1) eVar4;
                    if (cv1Var.V7()) {
                        jj.J(wa8Var.getContext(), cv1Var.a(), new ma8(wa8Var), trbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((cv1) eVar4).a();
                } else {
                    j = 0;
                }
                jj.X(wa8Var.a, j, i9, new uk7(wa8Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                jw5 jw5Var = (jw5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    jw5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof cv1) {
                        ((cv1) eVar5).X9(photoViewer.S4, false, true);
                    }
                    n01.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ef7.s1(photoViewer.U).l4.J2.f, false, false);
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i30 = photoViewer2.O4;
                    if (i30 >= 0 && i30 < photoViewer2.g7.size()) {
                        Object obj2 = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj2 instanceof uq6) {
                            uq6 uq6Var = (uq6) obj2;
                            if (!uq6Var.b || uq6Var.d()) {
                                uq6Var.z = Boolean.valueOf(!uq6Var.c());
                                photoViewer2.k1.setPhotoState(uq6Var.c());
                                boolean c3 = uq6Var.c();
                                ni5 ni5Var = photoViewer2.l1;
                                if (ni5Var != null) {
                                    ni5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ni5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i10 = 2131746980;
                                    } else {
                                        i10 = 2131746979;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) xd6.M0(i10, null));
                                    if (c3) {
                                        i11 = 2131231874;
                                    } else {
                                        i11 = 2131231876;
                                    }
                                    append.setSpan(new gn2(i11, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ni5 ni5Var2 = photoViewer2.l1;
                                    ni5Var2.r0 = new ug(ni5Var2, (byte) 6);
                                    ni5Var2.d = 3500L;
                                    ni5Var2.w();
                                }
                                qia.d1 = uq6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", qia.d1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            i1c i1cVar = photoViewer2.n1;
                            i1c i1cVar2 = i1cVar;
                            if (i1cVar == null) {
                                ?? r6 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new qbb(textView2, (byte) 29);
                                textView2.setBackgroundDrawable(xrb.b0(hl.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(hl.M(8.0f), hl.M(7.0f), hl.M(8.0f), hl.M(7.0f));
                                textView2.setGravity(16);
                                r6.addView(textView2, rwe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                i1cVar2 = textView2;
                            }
                            i1cVar2.setText(xd6.M0(2131743230, "VideoQualityIsTooLow"));
                            i1c i1cVar3 = photoViewer2.n1;
                            hic hicVar = photoViewer2.k1;
                            qbb qbbVar = i1cVar3.d;
                            if (hicVar != null) {
                                i1cVar3.a = hicVar;
                                i1cVar3.a();
                                i1cVar3.c = true;
                                hl.r(qbbVar);
                                hl.e3(qbbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = i1cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    i1cVar3.b.cancel();
                                    i1cVar3.b = null;
                                }
                                if (i1cVar3.getVisibility() != 0) {
                                    i1cVar3.setAlpha(0.0f);
                                    i1cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = i1cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    i1cVar3.b = listener;
                                    listener.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    photoViewer2.h2(true);
                    photoViewer2.x1(1);
                    return;
                }
                return;
            case 23:
                h72.g0((cv1) this.c, 41026, new uk7((ik8) this.b, (byte) 15), null);
                return;
            case 24:
                ((jw5) this.b).N((jw5) this.c);
                return;
            case 25:
                a(view);
                return;
            case 26:
                b(view);
                return;
            case 27:
                c(view);
                return;
            case 28:
                d(view);
                return;
            default:
                q09 q09Var = (q09) this.b;
                g44 g44Var = (g44) this.c;
                if (q09Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, q09Var.getValue());
                    df6 df6Var2 = (df6) g44Var.b;
                    TLRPC.User user = (TLRPC.User) g44Var.c;
                    if (df6Var2.getLocationController().h(df6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(df6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = xd6.M0(2131745173, null);
                        alertDialog$Builder8.a.U = xd6.M0(2131745174, null);
                        alertDialog$Builder8.j(xd6.M0(2131745175, null), new bf(df6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(xd6.M0(2131752562, null), null);
                        df6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        df6Var2.O.M = true;
                        df6Var2.c.setImageResource(2131232219);
                        df6Var2.q0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        df6Var2.getLocationController().o(max, df6Var2.m0, true);
                        z3 = true;
                    }
                    if (z3) {
                        q09Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
