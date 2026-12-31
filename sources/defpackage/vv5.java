package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.OverScroller;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vv5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vv5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        ActionBarLayout actionBarLayout;
        boolean z;
        int i;
        boolean z2;
        int i2;
        t8d t8dVar = null;
        switch (this.a) {
            case 0:
                xv5 xv5Var = (xv5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                if (xv5Var.h) {
                    xv5Var.d = arrayList;
                    xv5Var.e = arrayList2;
                    xv5Var.f();
                    xv5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((s8d) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((qw5) this.b).e2 = true;
                return;
            case 2:
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                lw5 lw5Var = (lw5) ((bn3) this.b).b;
                if (jxbVar == null) {
                    boolean z3 = tLObject instanceof tmd;
                    qw5 qw5Var = lw5Var.c;
                    if (z3) {
                        tmd tmdVar = (tmd) tLObject;
                        lqb lqbVar = qw5Var.m1;
                        if (lqbVar != null) {
                            lqbVar.exported_invite = tmdVar.new_invite;
                        }
                        if (qw5Var.c2 != null) {
                            kxb kxbVar = lqbVar.exported_invite;
                            return;
                        }
                        return;
                    }
                    lqb lqbVar2 = qw5Var.m1;
                    if (lqbVar2 != null) {
                        int i3 = lqbVar2.invitesCount - 1;
                        lqbVar2.invitesCount = i3;
                        if (i3 < 0) {
                            lqbVar2.invitesCount = 0;
                        }
                        wi7.c0(qw5Var.a).C1(qw5Var.m1.invitesCount, qw5Var.Z1);
                    }
                    jt2 jt2Var = qw5Var.c2;
                    if (jt2Var != null) {
                        kxb kxbVar2 = qw5Var.k1;
                        ?? tLObject2 = new TLObject();
                        vg1 vg1Var = (vg1) jt2Var.b;
                        ArrayList arrayList3 = vg1Var.t0;
                        int size = arrayList3.size();
                        kxbVar2.revoked = true;
                        ?? tLObject3 = new TLObject();
                        tLObject3.invite = kxbVar2;
                        tLObject2.action = tLObject3;
                        tLObject2.date = (int) (System.currentTimeMillis() / 1000);
                        tLObject2.user_id = zhf.h(vg1Var.getAccountInstance().a).n;
                        if (new z77(vg1.H0(vg1Var), (snb) tLObject2, vg1Var.s0, vg1Var.r0, vg1Var.f, vg1Var.X, true).U != na2.y) {
                            vg1Var.W0();
                            int size2 = arrayList3.size() - size;
                            if (size2 > 0) {
                                vg1Var.H0.N = true;
                                tg1 tg1Var = vg1Var.I;
                                tg1Var.p(tg1Var.h, size2);
                                vg1Var.g1();
                            }
                            vg1Var.D0.remove(kxbVar2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zw5 zw5Var = (zw5) this.b;
                jxb jxbVar2 = (jxb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                if (jxbVar2 == null) {
                    zw5Var.s2 = (kxb) tLObject4;
                    lqb P0 = gg7.w1(zw5Var.a).P0(zw5Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = zw5Var.s2;
                    }
                    if (zw5Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zw5Var.s2.link));
                        j41.j(zw5Var.j2).j();
                        zw5Var.dismiss();
                    } else {
                        return;
                    }
                }
                zw5Var.r2 = false;
                return;
            case 4:
                b32 b32Var = (b32) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                b32Var.n = null;
                b32Var.d = arrayList4;
                b32Var.e = (ArrayList) this.d;
                sz9 sz9Var = (sz9) b32Var.h;
                sz9Var.f(arrayList4, null);
                zw5 zw5Var2 = (zw5) b32Var.r;
                zw5Var2.E0(b32Var.f - 1);
                b32Var.f();
                if (!sz9Var.e() && b32Var.b() <= 2) {
                    zw5Var2.s1.e(false, true);
                    return;
                }
                return;
            case 5:
                wx5 wx5Var = (wx5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (wx5Var.E != null && overScroller.computeScrollOffset()) {
                    wx5Var.e0 = Math.max(0.0f, Math.min(wx5Var.d0, overScroller.getCurrY()));
                    wx5Var.E.invalidate();
                    wx5Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                b36 b36Var = (b36) this.c;
                jxb jxbVar3 = (jxb) this.d;
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                    if ("APP_VERSION_OUTDATED".equals(jxbVar3.text)) {
                        sk.u0(launchActivity, rf6.M0(2131743233, null), true);
                    } else {
                        launchActivity.G0(sk.K(launchActivity, null, rf6.M0(2131751028, null) + "\n" + jxbVar3.text));
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 7:
                jxb jxbVar4 = (jxb) this.b;
                wu1 wu1Var = (wu1) this.c;
                s8d s8dVar = (s8d) this.d;
                String str2 = LaunchActivity.I1;
                if (jxbVar4 != null) {
                    j41.b0(wu1Var).f0(jxbVar4, false);
                    return;
                } else if (s8dVar != null && !iif.D(s8dVar)) {
                    c50.w(rf6.a0(null, null, 2131747720, iif.k(s8dVar, true)), j41.b0(wu1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 8:
                s8d s8dVar2 = (s8d) this.c;
                String str3 = LaunchActivity.I1;
                gg7.w1(((LaunchActivity) this.b).S).n4(s8dVar2, true, false);
                ((a56) this.d).a(s8dVar2);
                return;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                b36 b36Var2 = (b36) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                String str4 = LaunchActivity.I1;
                try {
                    b36Var2.run();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (tLObject5 instanceof tjd) {
                    tjd tjdVar = (tjd) tLObject5;
                    sk.u0(launchActivity2, tjdVar.message, tjdVar.update_app);
                    return;
                }
                return;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.I1;
                int i4 = iArr[0] - 1;
                iArr[0] = i4;
                if (i4 == 0) {
                    ws7.f(launchActivity3.S).k(334, new Object[0]);
                    launchActivity3.q0(jArr, false);
                    return;
                }
                return;
            case 11:
                zue zueVar = (zue) this.c;
                String str6 = LaunchActivity.I1;
                zueVar.b((File) this.d, zueVar.c);
                pm.h3(new i36((LaunchActivity) this.b, (byte) 2));
                return;
            case 12:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                zue zueVar2 = (zue) this.d;
                String str7 = LaunchActivity.I1;
                if (tLObject6 instanceof mbd) {
                    mbd mbdVar = (mbd) tLObject6;
                    launchActivity4.V0 = zueVar2;
                    launchActivity4.T0 = le4.t(null, mbdVar.document);
                    launchActivity4.U0 = mbdVar;
                    le4.I(zueVar2.I).a0(mbdVar.document, mbdVar, 1, 1);
                    return;
                }
                launchActivity4.j0();
                return;
            case 13:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((il) this.b).b;
                String str10 = LaunchActivity.I1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.z0(true);
                        if (pm.S1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = bwe.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(vci.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ave.Q0(string) != null && !ave.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ave.Q0(string2) != null && ave.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || ave.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    zue Q0 = ave.Q0(str11);
                    StringBuilder sb2 = new StringBuilder("DEBUG_THEME ");
                    if (!z) {
                        str13 = "day";
                    }
                    sb2.append(str13);
                    sb2.append(" (");
                    sb2.append(Q0.k());
                    sb2.append("), style ");
                    sb2.append(str9);
                    Log.i("tmessages", sb2.toString());
                    if ("instant".equals(str9)) {
                        ws7.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        ave.K1(Q0, false, -1, null);
                        return;
                    } else {
                        ws7.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 14:
                p96 p96Var = (p96) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str14 = (String) this.d;
                p96Var.c();
                if (tLObject7 != null) {
                    led ledVar = (led) tLObject7;
                    if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                        sk.u0(p96Var.a, rf6.M0(2131743233, null), true);
                    }
                    j96 j96Var = new j96(p96Var, str14, (byte) 2);
                    if (ledVar.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = ledVar;
                        twoStepVerificationActivity.I = false;
                        p96Var.v(twoStepVerificationActivity, false);
                        j96Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(ledVar.email_unconfirmed_pattern)) {
                        i = 6;
                    } else {
                        i = 5;
                    }
                    nef nefVar = new nef(i, ledVar);
                    nefVar.j0 = j96Var;
                    p96Var.v(nefVar, false);
                    return;
                }
                return;
            case 15:
                ((ws7) this.b).n(((ss7[]) this.c)[0], 262);
                ((b36) this.d).run();
                return;
            case 16:
                p96 p96Var2 = (p96) this.b;
                Runnable runnable = (Runnable) this.d;
                if (p96.m == ((Runnable[]) this.c)[0]) {
                    p96.m = null;
                    p96Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 17:
                p96 p96Var3 = (p96) this.b;
                vv5 vv5Var = (vv5) this.d;
                if (p96.m == ((Runnable[]) this.c)[0]) {
                    p96.m = null;
                    pm.r(vv5Var);
                    p96Var3.c();
                    p96Var3.n();
                    return;
                }
                return;
            case 18:
                n96 n96Var = (n96) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                s8d s8dVar3 = (s8d) this.d;
                if (tLObject8 instanceof kud) {
                    kud kudVar = (kud) tLObject8;
                    n96Var.getMessagesController().o4(kudVar.users, false);
                    n96Var.getMessagesController().h4(kudVar.chats, false);
                    t8dVar = kudVar.full_user;
                }
                t8d t8dVar2 = t8dVar;
                if (t8dVar2 != null && t8dVar2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pei.m(s8dVar3, false, z2, n96Var.getParentActivity(), t8dVar2, n96Var.getAccountInstance());
                return;
            case 19:
                aa6 aa6Var = (aa6) this.b;
                ba6 ba6Var = (ba6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                z96 z96Var = aa6Var.h;
                if (z96Var != null && aa6Var.e == ba6Var) {
                    z96Var.a(clickableSpan);
                    aa6Var.e = null;
                    aa6Var.b.e(true);
                    return;
                }
                return;
            case 20:
                id6 id6Var = (id6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                jxb jxbVar5 = (jxb) this.d;
                int i5 = id6Var.e;
                if (!id6Var.w) {
                    if (tLObject9 instanceof csd) {
                        csd csdVar = (csd) tLObject9;
                        gg7.w1(i5).o4(csdVar.users, false);
                        gg7.w1(i5).h4(csdVar.chats, false);
                        id6Var.s = csdVar.call;
                        ws7.f(i5).k(178, Long.valueOf(id6Var.s.id));
                    } else if (jxbVar5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(jxbVar5.text)) {
                        pm.h3(new gd6(id6Var, (byte) 7));
                    }
                    if (id6Var.L) {
                        Runnable runnable2 = id6Var.N;
                        if (runnable2 != null) {
                            pm.r(runnable2);
                        }
                        gd6 gd6Var = new gd6(id6Var, (byte) 8);
                        id6Var.N = gd6Var;
                        if (id6Var.o()) {
                            i2 = 5000;
                        } else {
                            i2 = 20000;
                        }
                        pm.i3(gd6Var, i2);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i6 = iArr2[0] + 1;
                iArr2[0] = i6;
                if (i6 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 22:
                vg6 vg6Var = (vg6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(vg6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                pm.i3(new vv5(vg6Var, viewGroup, gLSurfaceView, (byte) 23), 100L);
                return;
            case 23:
                vg6 vg6Var2 = (vg6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                vg6Var2.M = true;
                vg6Var2.finishFragment();
                return;
            case 24:
                vg6 vg6Var3 = (vg6) this.b;
                bf[] bfVarArr = (bf[]) this.c;
                mgc mgcVar = (mgc) this.d;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                vg6Var3.P0.c(mgcVar, 4, true, 0, 0L);
                vg6Var3.finishFragment();
                return;
            case 25:
                ih6 ih6Var = (ih6) this.b;
                hh6 hh6Var = (hh6) this.c;
                hh6 hh6Var2 = (hh6) this.d;
                ArrayList arrayList5 = ih6Var.M;
                if (hh6Var != null) {
                    arrayList5.remove(hh6Var);
                }
                arrayList5.add(hh6Var2);
                ih6Var.N.k(hh6Var2.a, hh6Var2);
                ih6.q();
                ws7.e().k(290, new Object[0]);
                return;
            case 26:
                ((tl6) this.b).W1((String) this.c, (ngd) this.d);
                return;
            case 27:
                ((tl6) this.b).F1((Bundle) this.c, (ngd) ((TLObject) this.d), true);
                return;
            case 28:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((m00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            default:
                TLObject tLObject10 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                tl6 tl6Var = ((ej6) this.b).d0;
                if ((tLObject10 instanceof ded) && tl6Var.J == 3) {
                    tl6Var.finishFragment();
                    tl6Var.j0.run();
                    return;
                } else if (tLObject10 instanceof eed) {
                    tl6Var.F1(bundle2, ((eed) tLObject10).sent_code, true);
                    return;
                } else if (tLObject10 instanceof fgd) {
                    tl6Var.S1((fgd) tLObject10, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
