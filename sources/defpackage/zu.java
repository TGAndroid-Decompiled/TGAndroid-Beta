package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SSLCertificateVerifier;
public final class zu implements te, dl3, qk, OnFailureListener, ne3, tv7, zv6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, qi7, sjf, vj0, lx7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        pmb pmbVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((wu1) obj3).S8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((xw2) obj3).y((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                i72 i72Var = (i72) obj3;
                i72Var.y0.b((hgc) obj, i72Var.g0, i72Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                i72Var.d.V(true);
                return;
            case 7:
                xw2 xw2Var = (xw2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                pmb pmbVar2 = (pmb) obj2;
                if (document != null) {
                    pmbVar = document;
                } else {
                    pmbVar = pmbVar2;
                }
                xw2Var.o0(pmbVar, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        ut5 J0 = pm.J0(qbgVar, false);
        int M = pm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((lre) this.b).d;
        int M2 = pm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = pm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(pm.M(16.0f) + i3, pm.M(16.0f), pm.M(16.0f) + i5, pm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return qbg.b;
    }

    @Override
    public final defpackage.wd9 b(int r17, defpackage.i8f r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu.b(int, i8f, int[]):wd9");
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                cw6 cw6Var = (cw6) obj4;
                aw6 aw6Var = (aw6) obj3;
                bw6 bw6Var = (bw6) obj2;
                yjf yjfVar = (yjf) obj;
                HashMap hashMap = cw6Var.V1;
                if (hashMap.containsKey(aw6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        yv6 yv6Var = (yv6) obj5;
                        if (!TextUtils.isEmpty(yv6Var.a) && !yv6Var.a.startsWith("animated_")) {
                            sb.append(yv6Var.a);
                        }
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.lang_code = new ArrayList<>();
                    boolean z = aw6Var.a;
                    String str2 = aw6Var.b;
                    tLMethod.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod.lang_code.add(str2);
                    }
                    tLMethod.emoticon = sb.toString();
                    tLMethod.q = aw6Var.c;
                    tLMethod.limit = 100;
                    if (bw6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = bw6Var.b.intValue();
                    }
                    tLMethod.offset = intValue;
                    hashMap.put(aw6Var, Integer.valueOf(cw6Var.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new tv0(cw6Var, aw6Var, bw6Var, yjfVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                cld G0 = gg7.w1(((q5a) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((yv6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = wx3.c(((yv6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    alb albVar = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(albVar.id)) && (albVar.emoticon.contains(c) || c.contains(albVar.emoticon))) {
                                        if (albVar.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(p99.d(albVar));
                                        hashSet.add(Long.valueOf(albVar.id));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                runnable.run();
                return;
            default:
                HashMap hashMap2 = (HashMap) obj4;
                HashMap hashMap3 = (HashMap) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                Runnable runnable2 = (Runnable) obj;
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String str3 = ((yv6) arrayList.get(i4)).a;
                    ArrayList arrayList6 = (ArrayList) hashMap2.get(str3);
                    if (arrayList6 != null && !arrayList6.isEmpty() && !hashMap3.containsKey(arrayList6)) {
                        hashMap3.put(arrayList6, str3);
                        arrayList5.add(arrayList6);
                    }
                }
                runnable2.run();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                pm.h3(new kx9((l0b) obj4, list, (ye2) obj3, (o7c) obj2, zj0Var, (Activity) obj, (byte) 10));
                return;
            default:
                pm.h3(new iza(list, (rjf) obj4, (p7c) obj3, (jyc) obj2, (Activity) obj));
                return;
        }
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        rd5 rd5Var = (rd5) this.b;
        vv7 vv7Var2 = (vv7) this.c;
        mc5 mc5Var = (mc5) this.d;
        nc5 nc5Var = (nc5) this.e;
        try {
            rd5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        sk.g(rd5Var.L1, rd5Var.K1, 0L, 604800L, 2, vv7Var2, mc5Var, nc5Var);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        wue wueVar = (wue) this.d;
        mqe mqeVar = (mqe) this.e;
        Float f = (Float) obj;
        LinearLayout j = dd8.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, g2i.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, g2i.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(pm.r1("fonts/num.otf"));
        bwe.X(textView, ave.d5, wueVar);
        StringBuilder sb = new StringBuilder("x");
        int i2 = (f.floatValue() > 0.0f ? 1 : (f.floatValue() == 0.0f ? 0 : -1));
        Object obj2 = f;
        if (i2 <= 0) {
            obj2 = "0";
        }
        sb.append(obj2);
        textView.setText(sb.toString());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        j.addView(textView, g2i.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new jqe(mqeVar, j, false);
    }

    @Override
    public final void onFailure(final Exception exc) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 9:
                final z13 z13Var = (z13) obj3;
                final Executor executor = (Executor) obj2;
                final p23 p23Var = (p23) obj;
                exc.getClass();
                fu4 fu4Var = new fu4(z13Var, exc, executor, p23Var) {
                    public final Exception a;
                    public final Executor b;
                    public final p23 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = p23Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object d13Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof pp) {
                            int statusCode = ((pp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                d13Var = new c13(exc2.getMessage());
                            } else if (statusCode == 17) {
                                d13Var = new d13("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                d13Var = new h13(exc2.getMessage());
                            } else if (y23.b.contains(Integer.valueOf(statusCode))) {
                                d13Var = new g13(exc2.getMessage());
                            } else {
                                d13Var = new d13("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof fhf) {
                            d13Var = new d13("API is unsupported", (byte) 3);
                        } else {
                            d13Var = new d13("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new kv2(this.c, d13Var, (byte) 13));
                        return fgf.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a((CancellationSignal) obj4)) {
                    fu4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (p23) obj, exc);
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((l) obj4).P((String) obj3, (String) obj2, (fv) obj);
                return;
            case 4:
                ((wu1) obj4).w9((s8d) obj3, (AtomicBoolean) obj2, (mkb) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.I1;
                kp7 kp7Var = new kp7((e) obj, (LaunchActivity) obj4);
                kp7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    l08 l08Var = kp7Var.l1;
                    if (l08Var != null) {
                        l08Var.getEditText().setText(str4);
                    } else {
                        kp7Var.C1 = str4;
                    }
                    l08 l08Var2 = kp7Var.m1;
                    if (l08Var2 != null) {
                        l08Var2.getEditText().setText(str);
                    } else {
                        kp7Var.D1 = str;
                    }
                }
                kp7Var.show();
                return;
            case 14:
                ((tl6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.x0(true);
                notificationsCustomSettingsActivity.getNotificationsController().f0(notificationsCustomSettingsActivity.s);
                return;
            case 27:
                l6f l6fVar = (l6f) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                l6fVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                l6fVar.h1(true, false);
                j41.b0(l6fVar).U(rf6.J0(hashSet.size(), "TopicsDeleted"), false, new vq4(l6fVar, (byte) 4), new w7b(l6fVar, (ArrayList) obj2, (Runnable) obj, (byte) 19)).j();
                l6fVar.L0();
                bfVar.dismiss();
                return;
            default:
                j2g j2gVar = (j2g) obj4;
                bh2 bh2Var = (bh2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (bh2Var.isEnabled()) {
                    boolean b2 = bh2Var.b();
                    bh2Var.setEnabled(false);
                    t11 h = bfVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new e2g(j2gVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j2gVar.getResourceProvider(), j2gVar.getParentActivity());
                        String M0 = rf6.M0(2131742471, null);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = M0;
                        bfVar2.X = rf6.V(null, null, 2131742275, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(rf6.M0(2131742469, null), new qba((byte) 7));
                        alertDialog$Builder.j(rf6.M0(2131742313, null), new gpf(j2gVar, (byte) 7));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        e2g e2gVar = new e2g(j2gVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new ye2(cVar, e2gVar, (byte) 19));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                y5a y5aVar = (y5a) obj4;
                s8d s8dVar = (s8d) obj3;
                t0c t0cVar = (t0c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    y5aVar.R1 = gg7.w1(y5aVar.a).O0(Long.valueOf(j));
                    y5aVar.U0(s8dVar, t0cVar, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                hba hbaVar = (hba) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                u46 u46Var = (u46) obj;
                if (j != 0) {
                    hbaVar.P(-j, uri, arrayList, u46Var);
                    return;
                } else {
                    u46Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        long j;
        String H;
        long j2;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 1:
                e40 e40Var = (e40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                z77 z77Var = (z77) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((vi7) arrayList.get(0)).a != zhf.h(e40Var.a).e() && charSequence == null && arrayList2 != null) {
                        vi7 vi7Var = (vi7) arrayList.get(0);
                        long j3 = vi7Var.a;
                        Bundle m = os2.m("scrollToTopOnResume", true);
                        if (nth.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (nth.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        wu1 wu1Var = new wu1(m);
                        if (vi7Var.b != 0) {
                            xq4.a(wu1Var, vi7Var);
                        }
                        if (e40Var.y2.v0(wu1Var, true, false)) {
                            wu1Var.tc(arrayList2);
                            if (vi7Var.b != 0) {
                                jl3Var.removeSelfFromStack();
                            }
                        } else {
                            jl3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((vi7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        hba.B(e40Var.a).q0(fba.d(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = e40Var.a;
                    if (arrayList2 != null) {
                        hba.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        hba.B(i4).q0(fba.f(tL_document, null, z77Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, e40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                jl3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    j41 b0 = j41.b0(R);
                    if (arrayList.size() == 1 && ((vi7) arrayList.get(0)).a == zhf.h(e40Var.a).e()) {
                        H = rf6.M0(2131750378, null);
                    } else if (arrayList.size() == 1 && ((vi7) arrayList.get(0)).a > j) {
                        H = rf6.a0(null, null, 2131750377, nth.s(((vi7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((vi7) arrayList.get(0)).a < j) {
                        H = rf6.a0(null, null, 2131750382, nth.s(((vi7) arrayList.get(0)).a));
                    } else {
                        H = rf6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                s8d s8dVar = (s8d) obj3;
                String str = (String) obj2;
                n08 n08Var = (n08) obj;
                cy0 cy0Var = ((xx0) obj4).d;
                long j5 = ((vi7) arrayList.get(0)).a;
                Bundle m2 = os2.m("scrollToTopOnResume", true);
                if (nth.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (nth.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + iif.p(s8dVar) + " " + str);
                Activity activity = cy0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (gg7.w1(cy0Var.L).C(m2, lastFragment, null, null)) {
                        n08Var.dismiss();
                        cy0Var.h0 = true;
                        pm.r(cy0Var.y0);
                        cy0Var.H.f();
                        ws7.f(cy0Var.L).n(cy0Var, 117);
                        ws7.e().n(cy0Var, 274);
                        ws7.f(cy0Var.L).n(cy0Var, 242);
                        if (!cy0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            cy0Var.U0 = true;
                        }
                        co5 co5Var = new co5(new wu1(m2));
                        co5Var.b = true;
                        lastFragment.presentFragment(co5Var);
                    }
                }
                return true;
            default:
                s8d s8dVar2 = (s8d) obj3;
                String str2 = (String) obj2;
                n08 n08Var2 = (n08) obj;
                s12 s12Var = (s12) ((x80) obj4).e;
                long j6 = ((vi7) arrayList.get(0)).a;
                Bundle m3 = os2.m("scrollToTopOnResume", true);
                if (nth.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (nth.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + iif.p(s8dVar2) + " " + str2);
                e eVar = s12Var.n1;
                if (gg7.w1(s12Var.Q2).C(m3, eVar, null, null)) {
                    n08Var2.dismiss();
                    s12Var.V(true);
                    co5 co5Var2 = new co5(new wu1(m3));
                    co5Var2.b = true;
                    eVar.presentFragment(co5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    public zu(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public zu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final Object call() {
        Boolean lambda$setBitrate$38;
        lambda$setBitrate$38 = ((PeerConnection) this.b).lambda$setBitrate$38((Integer) this.c, (Integer) this.d, (Integer) this.e);
        return lambda$setBitrate$38;
    }
}
