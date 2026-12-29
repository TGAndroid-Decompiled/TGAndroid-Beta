package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;
public final class xe7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xe7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        od6 od6Var;
        ule uleVar;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        xv4 xv4Var = (xv4) this.c;
        bw4 bw4Var = (bw4) this.d;
        TextView textView = bw4Var.n;
        od6 od6Var2 = (od6) this.e;
        ule uleVar2 = (ule) this.f;
        dbd dbdVar = xv4Var.k1;
        ukc ukcVar = dbdVar.assigned_to;
        if (ukcVar == null) {
            n = 0;
        } else {
            n = gj3.n(ukcVar);
        }
        tu tuVar = new tu(xv4Var, n, (byte) 15);
        if (bw4Var.w == n) {
            od6Var = od6Var2;
            uleVar = uleVar2;
        } else {
            bw4Var.w = n;
            boolean isLaidOut = bw4Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = bw4Var.s;
            bw4Var.s = null;
            bw4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    od6Var = od6Var2;
                    uleVar = uleVar2;
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(i63.h).withEndAction(new nj4(bw4Var, view, (byte) 20)).start();
                } else {
                    od6Var = od6Var2;
                    uleVar = uleVar2;
                    bw4Var.removeView(view);
                }
            } else {
                od6Var = od6Var2;
                uleVar = uleVar2;
            }
            if (n != 0) {
                TLObject f2 = mk7.w1(this.b).f2(n);
                if (f2 instanceof k2d) {
                    str = faf.k((k2d) f2, true);
                } else if (f2 instanceof bxb) {
                    str = ((bxb) f2).title;
                } else {
                    str = "";
                }
                int M = nm.M(16.0f);
                int M2 = nm.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(bw4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                bw4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = bw4Var.r;
                int[] iArr = bw4Var.P;
                String str2 = str;
                gradientDrawable2.setColor(so2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(bw4Var.r);
                linearLayout.setOnClickListener(new uh3(tuVar, (byte) 23));
                cg0 cg0Var = new cg0(bw4Var.getContext());
                cg0Var.setRoundRadius(M / 2);
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.n(f2);
                cg0Var.g(f2, sd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(cg0Var, layoutParams);
                TextView textView2 = new TextView(bw4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-nm.M(1.0f));
                linearLayout.addView(textView2, euh.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = euh.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                bw4Var.addView(linearLayout, d);
                bw4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            bw4Var.b();
            bw4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = bw4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    bw4Var.s.setScaleX(0.8f);
                    bw4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    bw4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(i63.h).start();
                }
                float f4 = (bw4Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = bw4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    bw4Var.y = f4;
                    bw4Var.h.setTranslationY(bw4Var.x + f4);
                    textView.setTranslationY(f4);
                    bw4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    bw4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new yv4(bw4Var, (byte) 1));
                    bw4Var.H.setDuration(320L);
                    bw4Var.H.setInterpolator(i63.h);
                    bw4Var.H.start();
                }
            }
        }
        if (dbdVar.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        od6 od6Var3 = od6Var;
        od6Var3.setVisibility(i2);
        if (dbdVar.assigned_to == null) {
            i3 = 2131750409;
        } else {
            i3 = 2131750433;
        }
        od6Var3.setText(nm.I2(nm.S2(fj6.M0(i3, null), -1, 0, new al4(xv4Var, (byte) 16), uleVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe7.b():void");
    }

    private final void c() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ze zeVar = (ze) this.f;
        String str = LaunchActivity.I1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                cfd cfdVar = (cfd) tLObject;
                Bundle m = eu2.m("onlySelect", true);
                m.putString("importTitle", cfdVar.title);
                m.putBoolean("allowSwitchAccount", true);
                if (cfdVar.pm) {
                    m.putInt("dialogsType", 12);
                } else if (cfdVar.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ((Set) mk7.w1(i).r4.X3.g).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                m.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = ((Set) mk7.w1(i).r4.W3.g).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                m.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            m.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    PhotoViewer.s0().A(false, true);
                } else if (l.F() && l.u().Z) {
                    l.u().l(false, true);
                }
                rlb.w();
                og5 og5Var = og5.r5;
                if (og5Var != null) {
                    og5Var.dismiss();
                }
                d1a d1aVar = d1a.T0;
                if (d1aVar != null) {
                    d1aVar.dismiss();
                }
                if (nm.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                an3 an3Var = new an3(m);
                an3Var.H2 = launchActivity;
                if (!nm.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof yq6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof yq6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(an3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.a0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.a0 = arrayList;
                }
                arrayList.add(0, launchActivity.b0);
                launchActivity.b0 = null;
                launchActivity.k0(true);
            }
            try {
                zeVar.dismiss();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        m66 m66Var = (m66) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        y1d y1dVar = (y1d) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                m66Var.run();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && y1dVar != null && !y1dVar.chats.isEmpty()) {
                    bxb bxbVar = y1dVar.chats.get(0);
                    bxbVar.left = false;
                    bxbVar.kicked = false;
                    int i = this.b;
                    mk7.w1(i).o4(y1dVar.users, false);
                    mk7.w1(i).h4(y1dVar.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", bxbVar.id);
                    if (arrayList.isEmpty() || mk7.w1(i).C(bundle, (e) h50.g(1, arrayList), null, null)) {
                        yv1 yv1Var = new yv1(bundle);
                        ex7.f(i).k(ex7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(yv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = fj6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                zeVar.X = fj6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                zeVar.X = fj6.M0(2131748718, null);
            } else {
                zeVar.X = fj6.M0(2131748717, null);
            }
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        v41 b0;
        ArrayList<k2d> arrayList;
        ArrayList<bxb> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        m66 m66Var = (m66) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) h50.g(1, ((LaunchActivity) this.c).h0);
        try {
            if (tLObject instanceof n9d) {
                n9d n9dVar = (n9d) tLObject;
                boolean z = n9dVar instanceof o9d;
                if (z) {
                    o9d o9dVar = (o9d) n9dVar;
                    arrayList2 = o9dVar.chats;
                    arrayList = o9dVar.users;
                } else if (n9dVar instanceof p9d) {
                    p9d p9dVar = (p9d) n9dVar;
                    arrayList2 = p9dVar.chats;
                    arrayList = p9dVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                mk7.w1(i).h4(arrayList2, false);
                mk7.w1(i).o4(arrayList, false);
                if (z && ((o9d) n9dVar).peers.isEmpty()) {
                    b0 = v41.b0(eVar);
                } else {
                    ?? d01Var = new d01(eVar, false);
                    d01Var.S1 = -1;
                    d01Var.W1 = "";
                    d01Var.X1 = new ArrayList();
                    d01Var.Z1 = "";
                    d01Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    d01Var.c2 = arrayList3;
                    d01Var.t2 = -1;
                    d01Var.w2 = -5;
                    d01Var.R1 = str;
                    d01Var.T1 = n9dVar;
                    arrayList3.clear();
                    if (z) {
                        o9d o9dVar2 = (o9d) n9dVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = o9dVar2.title;
                        d01Var.W1 = tL_textWithEntities.text;
                        d01Var.X1 = tL_textWithEntities.entities;
                        d01Var.Y1 = o9dVar2.title_noanimate;
                        d01Var.a2 = o9dVar2.peers;
                    } else if (n9dVar instanceof p9d) {
                        p9d p9dVar2 = (p9d) n9dVar;
                        d01Var.a2 = p9dVar2.missing_peers;
                        d01Var.d2 = p9dVar2.already_peers;
                        d01Var.S1 = p9dVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                sj7 sj7Var = (sj7) arrayList4.get(i2);
                                if (sj7Var.a == d01Var.S1) {
                                    d01Var.W1 = sj7Var.b;
                                    d01Var.X1 = sj7Var.c;
                                    d01Var.Y1 = sj7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    d01Var.W0();
                    eVar.showDialog(d01Var);
                    m66Var.run();
                    return;
                }
            } else {
                b0 = v41.b0(eVar);
            }
            m66Var.run();
            return;
        } catch (Exception e) {
            ug4.g(e, true);
            return;
        }
        mob.w(null, 2131747745, b0, null);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((xw7) this.e);
        ((ex7) this.c).n((ww7) this.f, this.b);
    }

    private final void h() {
        j5a j5aVar = (j5a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == j5aVar.I) {
            j5aVar.d = arrayList;
            j5aVar.e = arrayList2;
            j5aVar.L = arrayList3;
            j5aVar.f.f(arrayList, null);
            j5aVar.H = false;
            j5aVar.f();
            j5aVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        ubf ubfVar = (ubf) this.e;
        bqd bqdVar = (bqd) this.f;
        if (!mob.d(psb.boolTrue, (TLObject) this.c)) {
            if (!zArr[0]) {
                zArr[0] = true;
                ubfVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        k2d f = t9f.h(i).f();
        if (f != null) {
            f.emoji_status = bqdVar.emoji_status;
            ex7.f(i).k(ex7.v5, f);
            mk7.w1(i).C5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            ubfVar.a(null);
        }
    }

    private final void j() {
        int i;
        jac jacVar;
        String str;
        String str2;
        yua yuaVar = (yua) this.c;
        int i2 = this.b;
        p pVar = (p) this.f;
        String r = sh4.r((String) this.d, "|", (String) this.e);
        if (!r.equals(yuaVar.X)) {
            yuaVar.X = r;
            Context context = a.b;
            String a = yuaVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = yuaVar.d;
            }
            f51 m = t4.m(i, context, a);
            hac hacVar = null;
            if (!m.b && (jacVar = (jac) m.c) != null) {
                if (yuaVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                jacVar.trigger = str2;
                jacVar.seq = yuaVar.w();
                jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                jacVar.fresh = true;
            } else {
                jacVar = null;
            }
            yuaVar.Z = jacVar;
            h88 q = u4.q(a.b);
            ?? tLObject = new TLObject();
            boolean z = false;
            int i3 = 0;
            if (i2 <= 0 || (((int[]) q.c).length != 0 && !q.b(i2))) {
                int[] iArr = (int[]) q.c;
                i2 = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i2 > 0) {
                tLObject.subscription_id = i2;
                tLObject.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) q.c;
                    if (i3 < iArr2.length) {
                        if (iArr2[i3] == i2) {
                            str = ((String[]) q.d)[i3];
                            break;
                        }
                        i3++;
                    } else {
                        str = null;
                        break;
                    }
                }
                tLObject.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    tLObject.carrier = str;
                }
            } else {
                if (((int[]) q.c).length > 1) {
                    z = true;
                }
                tLObject.ambiguous = z;
                str = (String) q.e;
                tLObject.carrier = str;
            }
            if ((tLObject.flags & 1) != 0 || tLObject.ambiguous || !TextUtils.isEmpty(str)) {
                hacVar = tLObject;
            }
            yuaVar.Y = hacVar;
        }
        nm.h3(new uka(pVar, yuaVar.Y, yuaVar.Z, (byte) 8));
    }

    private final void k() {
        int i;
        ixa ixaVar = (ixa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        dc7 dc7Var = (dc7) this.e;
        pd2 pd2Var = (pd2) this.f;
        int[] iArr = ixaVar.e;
        RLottieNative[] rLottieNativeArr = ixaVar.h1;
        if (ixaVar.Y0) {
            nm.h3(new gxa(ixaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            int i3 = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    i3 = 1;
                } else if (i2 == 1) {
                    i3 = 8;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        i3 = 20;
                    } else {
                        i3 = 2;
                    }
                }
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    pg4.I(t9f.w0);
                    String z2 = nm.z2(pg4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        nm.h3(new hxa(document, i, dc7Var, pd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        ixaVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            nm.h3(new gxa(ixaVar, (byte) 3));
        } else {
            nm.h3(new n19(ixaVar, i, pd2Var, (byte) 14));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe7.run():void");
    }

    public xe7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public xe7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public xe7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public xe7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
