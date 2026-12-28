package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
import org.telegram.ui.m;
public final class vy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (!photoViewer.L0() && !photoViewer.r) {
            int i3 = photoViewer.R4;
            if (i3 >= 0 && i3 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.R4);
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    if (!uu6Var.b || uu6Var.d()) {
                        uu6Var.z = Boolean.valueOf(!uu6Var.c());
                        photoViewer.n1.setPhotoState(uu6Var.c());
                        boolean c = uu6Var.c();
                        ym5 ym5Var = photoViewer.o1;
                        if (ym5Var != null) {
                            ym5Var.f(true);
                            photoViewer.o1 = null;
                        }
                        if (photoViewer.I != null) {
                            photoViewer.o1 = new ym5(photoViewer.I, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746825;
                            } else {
                                i = 2131746824;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) ki6.M0(i, null));
                            if (c) {
                                i2 = 2131231880;
                            } else {
                                i2 = 2131231882;
                            }
                            append.setSpan(new so2(i2, 0), 0, 1, 33);
                            photoViewer.o1.v(append);
                            photoViewer.i0.addView(photoViewer.o1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                            photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                            ym5 ym5Var2 = photoViewer.o1;
                            ym5Var2.u0 = new ni(ym5Var2, (byte) 6);
                            ym5Var2.d = 3500L;
                            ym5Var2.y();
                        }
                        fna.d1 = uu6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", fna.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.n1.getTag() == null) {
                if (photoViewer.u8) {
                    nse nseVar = photoViewer.q1;
                    nse nseVar2 = nseVar;
                    if (nseVar == null) {
                        jl8 jl8Var = photoViewer.i0;
                        ?? textView = new TextView(activity);
                        textView.d = new ghb(textView, (byte) 26);
                        textView.setBackgroundDrawable(aje.Z(nm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(nm.M(8.0f), nm.M(7.0f), nm.M(8.0f), nm.M(7.0f));
                        textView.setGravity(16);
                        jl8Var.addView((View) textView, nqh.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.q1 = textView;
                        nseVar2 = textView;
                    }
                    nseVar2.setText(ki6.M0(2131743032, "VideoQualityIsTooLow"));
                    nse nseVar3 = photoViewer.q1;
                    x9f x9fVar = photoViewer.n1;
                    ghb ghbVar = nseVar3.d;
                    if (x9fVar != null) {
                        nseVar3.a = x9fVar;
                        nseVar3.a();
                        nseVar3.c = true;
                        nm.r(ghbVar);
                        nm.i3(ghbVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = nseVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            nseVar3.b.cancel();
                            nseVar3.b = null;
                        }
                        if (nseVar3.getVisibility() != 0) {
                            nseVar3.setAlpha(0.0f);
                            nseVar3.setVisibility(0);
                            ViewPropertyAnimator listener = nseVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            nseVar3.b = listener;
                            listener.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            photoViewer.i2(true);
            photoViewer.y1(1);
        }
    }

    @Override
    public final void onClick(View view) {
        zie Q0;
        int i;
        int i2;
        boolean z;
        int i3;
        byte b;
        String a0;
        int i4;
        e6d e6dVar;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        xe8 xe8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i10;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                az5 az5Var = (az5) this.b;
                sa9 sa9Var = (sa9) this.c;
                if (!zm3.I4) {
                    zm3.I4 = true;
                    boolean o = aje.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        Q0 = aje.Q0("Night");
                    } else {
                        Q0 = aje.Q0("Blue");
                    }
                    aje.o = 0;
                    aje.v1();
                    aje.x();
                    pa9 pa9Var = az5Var.w;
                    if (!o) {
                        i = pa9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    pa9Var.L(i);
                    sa9Var.d();
                    sa9Var.getLocationInWindow(r1);
                    int[] iArr = {(sa9Var.getMeasuredWidth() / 2) + iArr[0], (sa9Var.getMeasuredHeight() / 2) + iArr[1]};
                    yv7.e().k(280, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), sa9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    sa9Var.setContentDescription(ki6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                g16 g16Var = (g16) this.b;
                ((fk3) this.c).run();
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            case 2:
                ((g16) this.b).v();
                ((ti6) this.c).run();
                return;
            case 3:
                y26 y26Var = (y26) this.b;
                x26 x26Var = (x26) this.c;
                p5c n1 = gj7.w1(y26Var.a).n1(xa7.G1(y26Var.v1));
                if (y26Var.u1 == 2) {
                    if (y26Var.v1 != y26Var.w1) {
                        if (y26Var.r1.size() <= 1) {
                            z3 = false;
                        }
                        x26Var.a(n1, z3, false, false);
                    }
                } else {
                    y26Var.x1 = n1;
                }
                y26Var.dismiss();
                return;
            case 4:
                k46 k46Var = (k46) this.b;
                e eVar = (e) this.c;
                k46Var.U.dismiss();
                if (k46Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i11 = k46Var.g0;
                    if (i11 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i11 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    zm3 zm3Var = new zm3(bundle);
                    zm3Var.H2 = new ix3(k46Var, zm3Var, (byte) 13);
                    eVar.presentFragment(zm3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", k46Var.g0);
                v71 v71Var = new v71(bundle2);
                v71Var.d = k46Var.j0;
                v71Var.h0();
                eVar.presentFragment(v71Var);
                return;
            case 5:
                z56[] z56VarArr = (z56[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                ((hi6[]) this.b)[0] = ((z56) view).getCurrentLocale();
                for (int i12 = 0; i12 < 2; i12++) {
                    z56 z56Var = z56VarArr[i12];
                    if (i12 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z56Var.a.a(z, true);
                }
                return;
            case 6:
                gb6 gb6Var = (gb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = gb6Var.E2;
                int i13 = gb6Var.b2;
                if (i13 != 11 && i13 != 34) {
                    if (i13 != 19 && i13 != 32 && !gb6Var.f1()) {
                        if (i13 != 18 && i13 != 20 && i13 != 24 && i13 != 25 && i13 != 26 && i13 != 29 && i13 != 22 && i13 != 23 && i13 != 21 && i13 != 27 && i13 != 28 && i13 != 30 && i13 != 35) {
                            if (!b6f.h(gb6Var.a).p() && !gj7.w1(gb6Var.a).T3() && !gb6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, gb6.h1(i13)));
                                    gb6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            gb6Var.dismiss();
                            return;
                        }
                        nm.g(gb6Var.X0());
                        gb6Var.dismiss();
                        return;
                    }
                    ji1 ji1Var = gb6Var.W1;
                    if (ji1Var.b) {
                        if (b6f.h(gb6Var.a).p() && mp0.k()) {
                            xo0.i(gb6Var.U1, gb6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gb6Var.K0, context);
                        alertDialog$Builder.a.V = ki6.M0(2131746598, null);
                        if (gb6Var.e1()) {
                            i3 = 2131746596;
                        } else {
                            i3 = 2131746597;
                        }
                        alertDialog$Builder.a.X = nm.X2(ki6.M0(i3, null));
                        alertDialog$Builder.j(ki6.M0(2131752075, null), new ta6(gb6Var, (byte) 0));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), new ua5((byte) 25));
                        alertDialog$Builder.o();
                        return;
                    } else if (ji1Var.a) {
                        if (ji1Var.c == 0) {
                            if (ji1Var.e && mp0.k()) {
                                gb6Var.Z1 = true;
                                gb6Var.r2.h0 = false;
                                e eVar3 = gb6Var.q1;
                                ji1 ji1Var2 = gb6Var.W1;
                                sd9 sd9Var = new sd9(eVar3, ji1Var2.h, ji1Var2.k);
                                sd9Var.show();
                                sd9Var.J0 = new n1(gb6Var, (byte) 25);
                                return;
                            }
                            gb6Var.V0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(gb6Var.getContext());
                        cg0 cg0Var = new cg0(gb6Var.getContext());
                        cg0Var.setRoundRadius(nm.M(30.0f));
                        frameLayout.addView(cg0Var, nqh.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(aje.v0(null, aje.b5, false));
                        frameLayout.addView(new xa6(gb6Var.getContext(), paint, gb6Var.getContext().getDrawable(2131231133)), nqh.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(gb6Var.getContext());
                        imageView.setImageResource(2131232071);
                        cke.s(imageView, aje.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, nqh.e(24, 24, 17));
                        cg0 cg0Var2 = new cg0(gb6Var.getContext());
                        cg0Var2.setRoundRadius(nm.M(30.0f));
                        frameLayout.addView(cg0Var2, nqh.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(gb6Var.getContext());
                        frameLayout2.addView(frameLayout, nqh.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        cke.X(textView, aje.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, nqh.t(-1, -2, 0, 24, 80, 24, 0));
                        sd0 sd0Var = new sd0((wie) null);
                        tub O0 = gj7.w1(gb6Var.a).O0(Long.valueOf(-gb6Var.W1.c));
                        sd0Var.o(O0);
                        cg0Var.g(O0, sd0Var);
                        sd0 sd0Var2 = new sd0((wie) null);
                        tub O02 = gj7.w1(gb6Var.a).O0(Long.valueOf(-gb6Var.U1));
                        sd0Var2.o(O02);
                        cg0Var2.g(O02, sd0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        g59.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                        alertDialog$Builder2.j(ki6.M0(2131745834, null), new ta6(gb6Var, (byte) 1));
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), new ua5((byte) 26));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i14 = ji1Var.f;
                        if (i14 != 0) {
                            xo0.g(i14);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                qk.x((Context) this.c, ki6.M0(2131750800, null), ki6.M0(2131745066, null), -1L, new ic6((sc6) this.b, (byte) 0));
                return;
            case 8:
                int i15 = 8;
                sc6 sc6Var = (sc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (sc6Var.e == null) {
                    pc6 pc6Var = sc6Var.f;
                    if (pc6Var.e.h) {
                        int i16 = -sc6Var.Q;
                        sc6Var.Q = i16;
                        nm.F3(i16, pc6Var, null);
                        return;
                    }
                    xfe xfeVar = (xfe) view;
                    Switch r3 = xfeVar.e;
                    xfeVar.setChecked(!r3.h);
                    qc6 qc6Var = sc6Var.r;
                    if (r3.h) {
                        i15 = 0;
                    }
                    qc6Var.setVisibility(i15);
                    nm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    pc6 pc6Var2 = sc6Var.f;
                    if (z5) {
                        pc6Var2.setChecked(false);
                        sc6Var.f.setCheckBoxIcon(2131232544);
                        sc6Var.h.setText(ki6.M0(2131754154, null));
                        lc6 lc6Var = new lc6(sc6Var, (byte) 1);
                        runnableArr[0] = lc6Var;
                        nm.i3(lc6Var, 60L);
                        return;
                    }
                    pc6Var2.setCheckBoxIcon(0);
                    sc6Var.h.setText(ki6.M0(2131754155, null));
                    lc6 lc6Var2 = new lc6(sc6Var, (byte) 2);
                    runnableArr[0] = lc6Var2;
                    nm.h3(lc6Var2);
                    return;
                }
                return;
            case 9:
                qj6 qj6Var = (qj6) this.b;
                qj6Var.J0((lj6) this.c);
                kj6 kj6Var = qj6Var.S0;
                if (kj6Var != null) {
                    kj6Var.dismiss();
                    return;
                }
                return;
            case 10:
                bm6 bm6Var = (bm6) this.b;
                Context context2 = (Context) this.c;
                String string = bm6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i17 = lastIndexOf + 1;
                    obj.c = i17;
                    spannableStringBuilder.setSpan(new the(obj, 0), indexOf, i17, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = ki6.M0(2131748367, null);
                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131748371, null));
                int i18 = bm6Var.K;
                int i19 = i18 / 86400;
                int i20 = i18 % 86400;
                int i21 = i20 / 3600;
                int i22 = (i20 % 3600) / 60;
                if (i19 == 0 && i21 == 0) {
                    i22 = Math.max(1, i22);
                }
                if (i19 != 0 && i21 != 0) {
                    b = 0;
                    a0 = ki6.a0(null, null, 2131748374, ki6.G(i19, "Days", new Object[0]), ki6.G(i21, "Hours", new Object[0]));
                } else {
                    b = 0;
                    if (i21 != 0 && i22 != 0) {
                        a0 = ki6.a0(null, null, 2131748374, ki6.G(i21, "Hours", new Object[0]), ki6.G(i22, "Minutes", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = ki6.a0(null, null, 2131748373, ki6.G(i19, "Days", new Object[0]));
                    } else if (i21 != 0) {
                        a0 = ki6.a0(null, null, 2131748373, ki6.G(i19, "Hours", new Object[0]));
                    } else {
                        a0 = ki6.a0(null, null, 2131748373, ki6.G(i22, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = nm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(ki6.M0(2131748375, null), new vl6(bm6Var, b));
                alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                jm6 jm6Var = (jm6) this.b;
                Context context3 = (Context) this.c;
                po6 po6Var = jm6Var.H;
                if (po6Var.Z.getTag() == null) {
                    if (jm6Var.n.has_recovery) {
                        po6Var.R1(0, true);
                        hkd hkdVar = new hkd((byte) 17);
                        i4 = ((e) po6Var).currentAccount;
                        ConnectionsManager.getInstance(i4).sendRequest(hkdVar, new hm6(jm6Var, (byte) 1), 10);
                        return;
                    }
                    nm.x1(jm6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.V = ki6.M0(2131745632, null);
                    alertDialog$Builder4.a.X = ki6.M0(2131745634, null);
                    alertDialog$Builder4.j(ki6.M0(2131751964, null), null);
                    alertDialog$Builder4.g(ki6.M0(2131745678, null), new vl6(jm6Var, (byte) 1));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                un6 un6Var = (un6) this.b;
                Context context4 = (Context) this.c;
                po6 po6Var2 = un6Var.y0;
                if (po6Var2.J == 4) {
                    if (!un6Var.j0) {
                        ysa.n0(po6Var2, new sd((byte) 10), true);
                        return;
                    }
                    return;
                }
                Bundle bundle3 = un6Var.u0;
                if (bundle3 != null && (e6dVar = un6Var.v0) != null) {
                    po6Var2.F1(bundle3, e6dVar, true);
                    return;
                } else if (!un6Var.j0) {
                    sn6 sn6Var = un6Var.w;
                    if ((sn6Var == null || sn6Var.getVisibility() == 8) && !un6Var.o0) {
                        if (un6Var.m0 == 0) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = un6Var.d;
                            tLMethod.phone_code_hash = un6Var.c;
                            tLMethod.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tLMethod.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                            un6Var.y0.getConnectionsManager().sendRequest(tLMethod, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = ki6.M0(2131745632, null);
                            alertDialog$Builder5.a.X = nm.X2(ki6.a0(null, null, 2131751368, un6Var.b));
                            alertDialog$Builder5.h(ki6.M0(2131751369, null), new ln6(un6Var, context4, (byte) 0));
                            alertDialog$Builder5.j(ki6.M0(2131751964, null), null);
                            alertDialog$Builder5.g(ki6.M0(2131751371, null), new hn6(un6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (un6Var.y0.Z.getTag() == null) {
                            un6Var.w();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 13:
                oo6 oo6Var = (oo6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = oo6Var.U;
                if (toast != null) {
                    toast.cancel();
                    oo6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i23 = oo6Var.S;
                if (i23 > 0 && currentTimeMillis - oo6Var.T > 1500) {
                    i5 = 0;
                    oo6Var.S = 0;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = i23;
                }
                int i24 = i6 + 1;
                oo6Var.S = i24;
                oo6Var.T = currentTimeMillis;
                if (i24 >= 5) {
                    oo6Var.S = i5;
                    oo6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(oo6Var.getContext());
                    alertDialog$Builder6.a.V = ki6.M0(2131745042, null);
                    if (y21.a) {
                        i7 = 2131751562;
                    } else {
                        i7 = 2131751554;
                    }
                    alertDialog$Builder6.e(new String[]{ki6.M0(i7, null), ki6.M0(2131751536, null)}, new s40(oo6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i24 > 1) {
                    Toast makeText = Toast.makeText(context5, ki6.G(5 - i24, "DebugMenuLoginToast", new Object[0]), 0);
                    oo6Var.U = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                xa7 xa7Var = (xa7) this.c;
                dd7 dd7Var = ((bd7) this.b).d;
                if (!dd7Var.l0(xa7Var)) {
                    dd7Var.getOrCreateStoryViewer().J(dd7Var.getParentActivity(), xa7Var.l, leb.a(dd7Var.f));
                    return;
                }
                return;
            case 15:
                ((st7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                z01 z01Var = (z01) this.c;
                if (!((c18) this.b).f2) {
                    z01Var.run();
                    return;
                }
                return;
            case 17:
                j28 j28Var = (j28) this.b;
                d8f d8fVar = (d8f) this.c;
                v61 v61Var = j28Var.p1;
                if (v61Var.h0 && !v61Var.U) {
                    nm.x1(j28Var.m1);
                    d8fVar.a(Long.valueOf(j28Var.r1));
                    return;
                }
                return;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i8 = 144;
                } else {
                    i8 = 128;
                }
                editTextBoldCursor.setInputType(i8 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i9 = aje.f6;
                } else {
                    i9 = aje.B6;
                }
                cke.s(imageView2, i9, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((m) this.b).w0(view, (String) this.c);
                return;
            case 20:
                bf8 bf8Var = (bf8) this.b;
                ((hkb) bf8Var.u1).h(new lt8(bf8Var.n0.f, 14, false));
                ((dz0) this.c).dismiss();
                return;
            case 21:
                bf8 bf8Var2 = (bf8) this.b;
                bfb bfbVar = (bfb) this.c;
                qkb qkbVar = bf8Var2.n0;
                if (bfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i25 = (bfbVar.b.longValue() > 0L ? 1 : (bfbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = bfbVar.b;
                    if (i25 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (bfbVar.e && (num = bfbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        qkbVar.L(new yv1(bundle4));
                        return;
                    }
                    qkbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                n41 Q = new u41(bf8Var2.G0, bf8Var2.f0).Q(2131624012, 36, ki6.M0(2131744114, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                bf8 bf8Var3 = ((we8) this.b).x;
                e24 alert = ((cgb) this.c).getAlert();
                if (alert != null && (xe8Var = bf8Var3.u1) != null) {
                    ((hkb) xe8Var).h(alert);
                    bf8Var3.X0.a();
                    return;
                }
                return;
            case 23:
                zf8 zf8Var = (zf8) this.b;
                wie wieVar = (wie) this.c;
                ArrayList arrayList = zf8Var.E1;
                ArrayList arrayList2 = zf8Var.F1;
                e eVar4 = zf8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zf8Var.G1;
                if (zf8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zf8Var.getContext());
                    alertDialog$Builder7.a.V = ki6.M0(2131754437, null);
                    alertDialog$Builder7.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ki6.M0(2131751640, null), ki6.M0(2131754368, null)}, new jl0(zf8Var, (byte) 2));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", hx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        mm mmVar = (mm) arrayList2.get(size);
                        boolean z6 = mmVar.d;
                        ?? r4 = mmVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = mmVar.c(z2);
                            }
                            for (int i26 = z2; i26 < r4.size(); i26++) {
                                sb.insert(lastIndexOf2, ((String) r4.get(i26)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    j = 0;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        mm mmVar2 = (mm) arrayList.get(size2);
                        boolean z7 = mmVar2.d;
                        ArrayList arrayList3 = mmVar2.a;
                        if (z7) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    ?? tLObject = new TLObject();
                    tLObject.text = sb.toString();
                    tLObject.reason = "";
                    tLObject.platform = "";
                    tL_userContact_old2.restriction_reason.add(tLObject);
                } else {
                    j = 0;
                }
                boolean z8 = eVar4 instanceof yv1;
                if (z8) {
                    yv1 yv1Var = (yv1) eVar4;
                    if (yv1Var.f8()) {
                        qk.I(zf8Var.getContext(), yv1Var.a(), new uf8(zf8Var), wieVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((yv1) eVar4).a();
                } else {
                    j2 = j;
                }
                qk.X(zf8Var.a, j2, 1, new gb7(zf8Var, (byte) 15));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g16 g16Var2 = (g16) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    g16Var2.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof yv1) {
                        ((yv1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    e21.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, gj7.w1(photoViewer.X).r4.Q2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                o82.v0((yv1) this.c, 41026, new gb7((jp8) this.b, (byte) 16), null);
                return;
            case 27:
                ((g16) this.b).N((g16) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
                Integer num3 = (Integer) view.getTag();
                if (num3.intValue() == 0) {
                    i10 = 30;
                } else if (num3.intValue() == 1) {
                    i10 = 90;
                } else if (num3.intValue() == 2) {
                    i10 = 182;
                } else if (num3.intValue() == 3) {
                    i10 = 365;
                } else if (num3.intValue() == 4) {
                    i10 = 548;
                } else if (num3.intValue() == 5) {
                    i10 = 730;
                } else {
                    i10 = 0;
                }
                ze zeVar = new ze(3, null, privacySettingsActivity.getParentActivity());
                zeVar.m0 = false;
                zeVar.show();
                ?? tLMethod2 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod2.ttl = tLObject2;
                tLObject2.days = i10;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod2, new zv8(privacySettingsActivity, zeVar, tLMethod2, (byte) 1));
                return;
            default:
                lw8 lw8Var = (lw8) this.b;
                pa9 pa9Var2 = (pa9) this.c;
                boolean z9 = lw8Var.w;
                lw8Var.w = !z9;
                if (!z9) {
                    pa9Var2.I(36);
                    pa9Var2.L(69);
                } else {
                    pa9Var2.I(69);
                    pa9Var2.L(99);
                }
                pa9Var2.start();
                return;
        }
    }
}
