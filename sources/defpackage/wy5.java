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
public final class wy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public wy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.m9;
        if (!photoViewer.L0() && !photoViewer.r) {
            int i3 = photoViewer.R4;
            if (i3 >= 0 && i3 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.R4);
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    if (!bw6Var.b || bw6Var.d()) {
                        bw6Var.z = Boolean.valueOf(!bw6Var.c());
                        photoViewer.n1.setPhotoState(bw6Var.c());
                        boolean c = bw6Var.c();
                        an5 an5Var = photoViewer.o1;
                        if (an5Var != null) {
                            an5Var.f(true);
                            photoViewer.o1 = null;
                        }
                        if (photoViewer.I != null) {
                            photoViewer.o1 = new an5(photoViewer.I, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746792;
                            } else {
                                i = 2131746791;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) fj6.M0(i, null));
                            if (c) {
                                i2 = 2131231880;
                            } else {
                                i2 = 2131231882;
                            }
                            append.setSpan(new to2(i2, 0), 0, 1, 33);
                            photoViewer.o1.v(append);
                            photoViewer.i0.addView(photoViewer.o1, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                            photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                            an5 an5Var2 = photoViewer.o1;
                            an5Var2.u0 = new ni(an5Var2, (byte) 6);
                            an5Var2.d = 3500L;
                            an5Var2.y();
                        }
                        apa.d1 = bw6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", apa.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.n1.getTag() == null) {
                if (photoViewer.y8) {
                    ove oveVar = photoViewer.q1;
                    ove oveVar2 = oveVar;
                    if (oveVar == null) {
                        bn8 bn8Var = photoViewer.i0;
                        ?? textView = new TextView(activity);
                        textView.d = new vib(textView, (byte) 28);
                        textView.setBackgroundDrawable(yle.Z(nm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(nm.M(8.0f), nm.M(7.0f), nm.M(8.0f), nm.M(7.0f));
                        textView.setGravity(16);
                        bn8Var.addView((View) textView, euh.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.q1 = textView;
                        oveVar2 = textView;
                    }
                    oveVar2.setText(fj6.M0(2131742997, "VideoQualityIsTooLow"));
                    ove oveVar3 = photoViewer.q1;
                    sdf sdfVar = photoViewer.n1;
                    vib vibVar = oveVar3.d;
                    if (sdfVar != null) {
                        oveVar3.a = sdfVar;
                        oveVar3.a();
                        oveVar3.c = true;
                        nm.r(vibVar);
                        nm.i3(vibVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = oveVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            oveVar3.b.cancel();
                            oveVar3.b = null;
                        }
                        if (oveVar3.getVisibility() != 0) {
                            oveVar3.setAlpha(0.0f);
                            oveVar3.setVisibility(0);
                            ViewPropertyAnimator listener = oveVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            oveVar3.b = listener;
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
        xle Q0;
        int i;
        int i2;
        boolean z;
        int i3;
        char c;
        String a0;
        int i4;
        y8d y8dVar;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        pg8 pg8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i10;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                bz5 bz5Var = (bz5) this.b;
                lc9 lc9Var = (lc9) this.c;
                if (!an3.I4) {
                    an3.I4 = true;
                    boolean o = yle.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        Q0 = yle.Q0("Night");
                    } else {
                        Q0 = yle.Q0("Blue");
                    }
                    yle.o = 0;
                    yle.v1();
                    yle.x();
                    ic9 ic9Var = bz5Var.w;
                    if (!o) {
                        i = ic9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    ic9Var.L(i);
                    lc9Var.d();
                    lc9Var.getLocationInWindow(r1);
                    int[] iArr = {(lc9Var.getMeasuredWidth() / 2) + iArr[0], (lc9Var.getMeasuredHeight() / 2) + iArr[1]};
                    ex7.e().k(280, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), lc9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    lc9Var.setContentDescription(fj6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                h16 h16Var = (h16) this.b;
                ((gk3) this.c).run();
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
            case 2:
                ((h16) this.b).v();
                ((oj6) this.c).run();
                return;
            case 3:
                z26 z26Var = (z26) this.b;
                y26 y26Var = (y26) this.c;
                g8c n1 = mk7.w1(z26Var.a).n1(dc7.G1(z26Var.v1));
                if (z26Var.u1 == 2) {
                    if (z26Var.v1 != z26Var.w1) {
                        if (z26Var.r1.size() <= 1) {
                            z3 = false;
                        }
                        y26Var.a(n1, z3, false, false);
                    }
                } else {
                    z26Var.x1 = n1;
                }
                z26Var.dismiss();
                return;
            case 4:
                l46 l46Var = (l46) this.b;
                e eVar = (e) this.c;
                l46Var.U.dismiss();
                if (l46Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i11 = l46Var.g0;
                    if (i11 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i11 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    an3 an3Var = new an3(bundle);
                    an3Var.H2 = new jx3(l46Var, an3Var, (byte) 13);
                    eVar.presentFragment(an3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", l46Var.g0);
                w71 w71Var = new w71(bundle2);
                w71Var.d = l46Var.j0;
                w71Var.h0();
                eVar.presentFragment(w71Var);
                return;
            case 5:
                a66[] a66VarArr = (a66[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                ((cj6[]) this.b)[0] = ((a66) view).getCurrentLocale();
                for (int i12 = 0; i12 < 2; i12++) {
                    a66 a66Var = a66VarArr[i12];
                    if (i12 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a66Var.a.a(z, true);
                }
                return;
            case 6:
                kb6 kb6Var = (kb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = kb6Var.E2;
                int i13 = kb6Var.b2;
                if (i13 != 11 && i13 != 34) {
                    if (i13 != 19 && i13 != 32 && !kb6Var.f1()) {
                        if (i13 != 18 && i13 != 20 && i13 != 24 && i13 != 25 && i13 != 26 && i13 != 29 && i13 != 22 && i13 != 23 && i13 != 21 && i13 != 27 && i13 != 28 && i13 != 30 && i13 != 35) {
                            if (!t9f.h(kb6Var.a).p() && !mk7.w1(kb6Var.a).R3() && !kb6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, kb6.h1(i13)));
                                    kb6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            kb6Var.dismiss();
                            return;
                        }
                        nm.g(kb6Var.X0());
                        kb6Var.dismiss();
                        return;
                    }
                    ki1 ki1Var = kb6Var.W1;
                    if (ki1Var.b) {
                        if (t9f.h(kb6Var.a).p() && mp0.k()) {
                            xo0.i(kb6Var.U1, kb6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb6Var.K0, context);
                        alertDialog$Builder.a.V = fj6.M0(2131746565, null);
                        if (kb6Var.e1()) {
                            i3 = 2131746563;
                        } else {
                            i3 = 2131746564;
                        }
                        alertDialog$Builder.a.X = nm.X2(fj6.M0(i3, null));
                        alertDialog$Builder.j(fj6.M0(2131752075, null), new xa6(kb6Var, (byte) 0));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), new wa5((byte) 24));
                        alertDialog$Builder.o();
                        return;
                    } else if (ki1Var.a) {
                        if (ki1Var.c == 0) {
                            if (ki1Var.e && mp0.k()) {
                                kb6Var.Z1 = true;
                                kb6Var.r2.h0 = false;
                                e eVar3 = kb6Var.q1;
                                ki1 ki1Var2 = kb6Var.W1;
                                kf9 kf9Var = new kf9(eVar3, ki1Var2.h, ki1Var2.k);
                                kf9Var.show();
                                kf9Var.J0 = new n1(kb6Var, (byte) 25);
                                return;
                            }
                            kb6Var.V0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(kb6Var.getContext());
                        cg0 cg0Var = new cg0(kb6Var.getContext());
                        cg0Var.setRoundRadius(nm.M(30.0f));
                        frameLayout.addView(cg0Var, euh.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(yle.v0(null, yle.b5, false));
                        frameLayout.addView(new bb6(kb6Var.getContext(), paint, kb6Var.getContext().getDrawable(2131231133)), euh.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(kb6Var.getContext());
                        imageView.setImageResource(2131232071);
                        ane.s(imageView, yle.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, euh.e(24, 24, 17));
                        cg0 cg0Var2 = new cg0(kb6Var.getContext());
                        cg0Var2.setRoundRadius(nm.M(30.0f));
                        frameLayout.addView(cg0Var2, euh.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(kb6Var.getContext());
                        frameLayout2.addView(frameLayout, euh.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        ane.X(textView, yle.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, euh.t(-1, -2, 0, 24, 80, 24, 0));
                        sd0 sd0Var = new sd0((ule) null);
                        bxb O0 = mk7.w1(kb6Var.a).O0(Long.valueOf(-kb6Var.W1.c));
                        sd0Var.o(O0);
                        cg0Var.g(O0, sd0Var);
                        sd0 sd0Var2 = new sd0((ule) null);
                        bxb O02 = mk7.w1(kb6Var.a).O0(Long.valueOf(-kb6Var.U1));
                        sd0Var2.o(O02);
                        cg0Var2.g(O02, sd0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        y69.q("ReplaceBoostChannelDescription", null, 2131745799, new Object[]{O0.title, O02.title}, textView);
                        alertDialog$Builder2.j(fj6.M0(2131745801, null), new xa6(kb6Var, (byte) 1));
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), new wa5((byte) 25));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i14 = ki1Var.f;
                        if (i14 != 0) {
                            xo0.g(i14);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                qk.x((Context) this.c, fj6.M0(2131750800, null), fj6.M0(2131745033, null), -1L, new mc6((wc6) this.b, (byte) 0));
                return;
            case 8:
                int i15 = 8;
                wc6 wc6Var = (wc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (wc6Var.e == null) {
                    tc6 tc6Var = wc6Var.f;
                    if (tc6Var.e.h) {
                        int i16 = -wc6Var.Q;
                        wc6Var.Q = i16;
                        nm.F3(i16, tc6Var, null);
                        return;
                    }
                    tie tieVar = (tie) view;
                    Switch r3 = tieVar.e;
                    tieVar.setChecked(!r3.h);
                    uc6 uc6Var = wc6Var.r;
                    if (r3.h) {
                        i15 = 0;
                    }
                    uc6Var.setVisibility(i15);
                    nm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    tc6 tc6Var2 = wc6Var.f;
                    if (z5) {
                        tc6Var2.setChecked(false);
                        wc6Var.f.setCheckBoxIcon(2131232544);
                        wc6Var.h.setText(fj6.M0(2131754154, null));
                        pc6 pc6Var = new pc6(wc6Var, (byte) 1);
                        runnableArr[0] = pc6Var;
                        nm.i3(pc6Var, 60L);
                        return;
                    }
                    tc6Var2.setCheckBoxIcon(0);
                    wc6Var.h.setText(fj6.M0(2131754155, null));
                    pc6 pc6Var2 = new pc6(wc6Var, (byte) 2);
                    runnableArr[0] = pc6Var2;
                    nm.h3(pc6Var2);
                    return;
                }
                return;
            case 9:
                lk6 lk6Var = (lk6) this.b;
                lk6Var.J0((gk6) this.c);
                fk6 fk6Var = lk6Var.S0;
                if (fk6Var != null) {
                    fk6Var.dismiss();
                    return;
                }
                return;
            case 10:
                vm6 vm6Var = (vm6) this.b;
                Context context2 = (Context) this.c;
                String string = vm6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i17 = lastIndexOf + 1;
                    obj.c = i17;
                    spannableStringBuilder.setSpan(new pke(obj, 0), indexOf, i17, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = fj6.M0(2131748334, null);
                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131748338, null));
                int i18 = vm6Var.K;
                int i19 = i18 / 86400;
                int i20 = i18 % 86400;
                int i21 = i20 / 3600;
                int i22 = (i20 % 3600) / 60;
                if (i19 == 0 && i21 == 0) {
                    i22 = Math.max(1, i22);
                }
                if (i19 != 0 && i21 != 0) {
                    c = 0;
                    a0 = fj6.a0(null, null, 2131748341, fj6.G(i19, "Days", new Object[0]), fj6.G(i21, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i21 != 0 && i22 != 0) {
                        a0 = fj6.a0(null, null, 2131748341, fj6.G(i21, "Hours", new Object[0]), fj6.G(i22, "Minutes", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = fj6.a0(null, null, 2131748340, fj6.G(i19, "Days", new Object[0]));
                    } else if (i21 != 0) {
                        a0 = fj6.a0(null, null, 2131748340, fj6.G(i19, "Hours", new Object[0]));
                    } else {
                        a0 = fj6.a0(null, null, 2131748340, fj6.G(i22, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = nm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(fj6.M0(2131748342, null), new b96(vm6Var, (byte) 2));
                alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                en6 en6Var = (en6) this.b;
                Context context3 = (Context) this.c;
                kp6 kp6Var = en6Var.H;
                if (kp6Var.Z.getTag() == null) {
                    if (en6Var.n.has_recovery) {
                        kp6Var.R1(0, true);
                        cnd cndVar = new cnd((byte) 17);
                        i4 = ((e) kp6Var).currentAccount;
                        ConnectionsManager.getInstance(i4).sendRequest(cndVar, new bn6(en6Var, (byte) 1), 10);
                        return;
                    }
                    nm.x1(en6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.V = fj6.M0(2131745599, null);
                    alertDialog$Builder4.a.X = fj6.M0(2131745601, null);
                    alertDialog$Builder4.j(fj6.M0(2131751964, null), null);
                    alertDialog$Builder4.g(fj6.M0(2131745645, null), new b96(en6Var, (byte) 3));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                po6 po6Var = (po6) this.b;
                Context context4 = (Context) this.c;
                kp6 kp6Var2 = po6Var.y0;
                if (kp6Var2.J == 4) {
                    if (!po6Var.j0) {
                        rua.n0(kp6Var2, new sd((byte) 10), true);
                        return;
                    }
                    return;
                }
                Bundle bundle3 = po6Var.u0;
                if (bundle3 != null && (y8dVar = po6Var.v0) != null) {
                    kp6Var2.F1(bundle3, y8dVar, true);
                    return;
                } else if (!po6Var.j0) {
                    no6 no6Var = po6Var.w;
                    if ((no6Var == null || no6Var.getVisibility() == 8) && !po6Var.o0) {
                        if (po6Var.m0 == 0) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = po6Var.d;
                            tLMethod.phone_code_hash = po6Var.c;
                            tLMethod.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tLMethod.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            po6Var.y0.getConnectionsManager().sendRequest(tLMethod, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = fj6.M0(2131745599, null);
                            alertDialog$Builder5.a.X = nm.X2(fj6.a0(null, null, 2131751368, po6Var.b));
                            alertDialog$Builder5.h(fj6.M0(2131751369, null), new ao6(po6Var, context4, (byte) 1));
                            alertDialog$Builder5.j(fj6.M0(2131751964, null), null);
                            alertDialog$Builder5.g(fj6.M0(2131751371, null), new eo6(po6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (po6Var.y0.Z.getTag() == null) {
                            po6Var.w();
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
                jp6 jp6Var = (jp6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = jp6Var.U;
                if (toast != null) {
                    toast.cancel();
                    jp6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i23 = jp6Var.S;
                if (i23 > 0 && currentTimeMillis - jp6Var.T > 1500) {
                    i5 = 0;
                    jp6Var.S = 0;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = i23;
                }
                int i24 = i6 + 1;
                jp6Var.S = i24;
                jp6Var.T = currentTimeMillis;
                if (i24 >= 5) {
                    jp6Var.S = i5;
                    jp6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(jp6Var.getContext());
                    alertDialog$Builder6.a.V = fj6.M0(2131745009, null);
                    if (z21.a) {
                        i7 = 2131751562;
                    } else {
                        i7 = 2131751554;
                    }
                    alertDialog$Builder6.e(new String[]{fj6.M0(i7, null), fj6.M0(2131751536, null)}, new s40(jp6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i24 > 1) {
                    Toast makeText = Toast.makeText(context5, fj6.G(5 - i24, "DebugMenuLoginToast", new Object[0]), 0);
                    jp6Var.U = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                dc7 dc7Var = (dc7) this.c;
                je7 je7Var = ((he7) this.b).d;
                if (!je7Var.l0(dc7Var)) {
                    je7Var.getOrCreateStoryViewer().J(je7Var.getParentActivity(), dc7Var.l, fgb.a(je7Var.f));
                    return;
                }
                return;
            case 15:
                ((xu7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                a11 a11Var = (a11) this.c;
                if (!((u28) this.b).f2) {
                    a11Var.run();
                    return;
                }
                return;
            case 17:
                b48 b48Var = (b48) this.b;
                ubf ubfVar = (ubf) this.c;
                w61 w61Var = b48Var.p1;
                if (w61Var.h0 && !w61Var.U) {
                    nm.x1(b48Var.m1);
                    ubfVar.a(Long.valueOf(b48Var.r1));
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
                    i9 = yle.f6;
                } else {
                    i9 = yle.B6;
                }
                ane.s(imageView2, i9, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((m) this.b).w0(view, (String) this.c);
                return;
            case 20:
                tg8 tg8Var = (tg8) this.b;
                ((cmb) tg8Var.u1).h(new dv8(tg8Var.n0.f, 14, false));
                ((dz0) this.c).dismiss();
                return;
            case 21:
                tg8 tg8Var2 = (tg8) this.b;
                ugb ugbVar = (ugb) this.c;
                lmb lmbVar = tg8Var2.n0;
                if (ugbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i25 = (ugbVar.b.longValue() > 0L ? 1 : (ugbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = ugbVar.b;
                    if (i25 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (ugbVar.e && (num = ugbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        lmbVar.L(new yv1(bundle4));
                        return;
                    }
                    lmbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                o41 Q = new v41(tg8Var2.G0, tg8Var2.f0).Q(2131624012, 36, fj6.M0(2131744080, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                tg8 tg8Var3 = ((og8) this.b).x;
                f24 alert = ((xhb) this.c).getAlert();
                if (alert != null && (pg8Var = tg8Var3.u1) != null) {
                    ((cmb) pg8Var).h(alert);
                    tg8Var3.X0.a();
                    return;
                }
                return;
            case 23:
                rh8 rh8Var = (rh8) this.b;
                ule uleVar = (ule) this.c;
                ArrayList arrayList = rh8Var.E1;
                ArrayList arrayList2 = rh8Var.F1;
                e eVar4 = rh8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = rh8Var.G1;
                if (rh8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(rh8Var.getContext());
                    alertDialog$Builder7.a.V = fj6.M0(2131754437, null);
                    alertDialog$Builder7.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{fj6.M0(2131751640, null), fj6.M0(2131754368, null)}, new jl0(rh8Var, (byte) 2));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
                        qk.I(rh8Var.getContext(), yv1Var.a(), new mh8(rh8Var), uleVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((yv1) eVar4).a();
                } else {
                    j2 = j;
                }
                qk.X(rh8Var.a, j2, 1, new mc7(rh8Var, (byte) 15));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                h16 h16Var2 = (h16) this.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.V4 != null) {
                    h16Var2.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof yv1) {
                        ((yv1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    f21.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, mk7.w1(photoViewer.X).r4.S2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                p82.v0((yv1) this.c, 41026, new mc7((br8) this.b, (byte) 16), null);
                return;
            case 27:
                ((h16) this.b).N((h16) this.c);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod2, new pc8(privacySettingsActivity, zeVar, (Object) tLMethod2, (byte) 4));
                return;
            default:
                cy8 cy8Var = (cy8) this.b;
                ic9 ic9Var2 = (ic9) this.c;
                boolean z9 = cy8Var.w;
                cy8Var.w = !z9;
                if (!z9) {
                    ic9Var2.I(36);
                    ic9Var2.L(69);
                } else {
                    ic9Var2.I(69);
                    ic9Var2.L(99);
                }
                ic9Var2.start();
                return;
        }
    }
}
