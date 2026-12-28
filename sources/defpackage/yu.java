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
public final class yu implements re, tm3, ok, OnFailureListener, dg3, uy7, py6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, rl7, x7f, bk0, c08 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        frb frbVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((yv1) obj3).S8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((ky2) obj3).x((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                o82 o82Var = (o82) obj3;
                o82Var.y0.a((TLRPC.TL_messageMediaPoll) obj, o82Var.g0, o82Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                o82Var.d.V(true);
                return;
            case 7:
                ky2 ky2Var = (ky2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                frb frbVar2 = (frb) obj2;
                if (document != null) {
                    frbVar = document;
                } else {
                    frbVar = frbVar2;
                }
                ky2Var.q0(frbVar, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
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
                sy6 sy6Var = (sy6) obj4;
                qy6 qy6Var = (qy6) obj3;
                ry6 ry6Var = (ry6) obj2;
                d8f d8fVar = (d8f) obj;
                HashMap hashMap = sy6Var.V1;
                if (hashMap.containsKey(qy6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        oy6 oy6Var = (oy6) obj5;
                        if (!TextUtils.isEmpty(oy6Var.a) && !oy6Var.a.startsWith("animated_")) {
                            sb.append(oy6Var.a);
                        }
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.lang_code = new ArrayList<>();
                    boolean z = qy6Var.a;
                    String str2 = qy6Var.b;
                    tLMethod.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod.lang_code.add(str2);
                    }
                    tLMethod.emoticon = sb.toString();
                    tLMethod.q = qy6Var.c;
                    tLMethod.limit = 100;
                    if (ry6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = ry6Var.b.intValue();
                    }
                    tLMethod.offset = intValue;
                    hashMap.put(qy6Var, Integer.valueOf(sy6Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(sy6Var, qy6Var, ry6Var, d8fVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                cad G0 = gj7.w1(((v9a) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((oy6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = nz3.c(((oy6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    cqb cqbVar = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(cqbVar.id)) && (cqbVar.emoticon.contains(c) || c.contains(cqbVar.emoticon))) {
                                        if (cqbVar.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(id9.d(cqbVar));
                                        hashSet.add(Long.valueOf(cqbVar.id));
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
                    String str3 = ((oy6) arrayList.get(i4)).a;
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
    public final void e(fk0 fk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                nm.h3(new p1a((o5b) obj4, list, (jg2) obj3, (t8c) obj2, fk0Var, (Activity) obj, (byte) 10));
                return;
            default:
                nm.h3(new n4b(list, (w7f) obj4, (u8c) obj3, (uqc) obj2, (Activity) obj));
                return;
        }
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        mg5 mg5Var = (mg5) this.b;
        wy7 wy7Var2 = (wy7) this.c;
        ff5 ff5Var = (ff5) this.d;
        gf5 gf5Var = (gf5) this.e;
        try {
            mg5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qk.g(mg5Var.L1, mg5Var.K1, 0L, 604800L, 2, wy7Var2, ff5Var, gf5Var);
    }

    @Override
    public final defpackage.oh9 g(int r17, defpackage.wwe r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu.g(int, wwe, int[]):oh9");
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        wie wieVar = (wie) this.d;
        nee neeVar = (nee) this.e;
        Float f = (Float) obj;
        LinearLayout j = g59.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, nqh.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, nqh.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(nm.r1("fonts/num.otf"));
        cke.X(textView, aje.d5, wieVar);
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
        j.addView(textView, nqh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new kee(neeVar, j, false);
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
                final m33 m33Var = (m33) obj3;
                final Executor executor = (Executor) obj2;
                final c43 c43Var = (c43) obj;
                exc.getClass();
                uw4 uw4Var = new uw4(m33Var, exc, executor, c43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final c43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = c43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object r23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof np) {
                            int statusCode = ((np) exc2).getStatusCode();
                            if (statusCode == 16) {
                                r23Var = new q23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                r23Var = new r23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                r23Var = new v23(exc2.getMessage());
                            } else if (m43.b.contains(Integer.valueOf(statusCode))) {
                                r23Var = new u23(exc2.getMessage());
                            } else {
                                r23Var = new r23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof k5f) {
                            r23Var = new r23("API is unsupported", (byte) 3);
                        } else {
                            r23Var = new r23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yw2(this.c, r23Var, (byte) 13));
                        return j4f.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a((CancellationSignal) obj4)) {
                    uw4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (c43) obj, exc);
                return;
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        dx5 J0 = nm.J0(g0gVar, false);
        int M = nm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((nfe) this.b).d;
        int M2 = nm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = nm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(nm.M(16.0f) + i3, nm.M(16.0f), nm.M(16.0f) + i5, nm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return g0g.b;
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
                daa daaVar = (daa) obj4;
                qzc qzcVar = (qzc) obj3;
                y2c y2cVar = (y2c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    daaVar.R1 = gj7.w1(daaVar.a).O0(Long.valueOf(j));
                    daaVar.U0(qzcVar, y2cVar, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                vfa vfaVar = (vfa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                b86 b86Var = (b86) obj;
                if (j != 0) {
                    vfaVar.P(-j, uri, arrayList, b86Var);
                    return;
                } else {
                    b86Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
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
                j40 j40Var = (j40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                xa7 xa7Var = (xa7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((wl7) arrayList.get(0)).a != b6f.h(j40Var.a).e() && charSequence == null && arrayList2 != null) {
                        wl7 wl7Var = (wl7) arrayList.get(0);
                        long j3 = wl7Var.a;
                        Bundle m = du2.m("scrollToTopOnResume", true);
                        if (fj3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fj3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        yv1 yv1Var = new yv1(m);
                        if (wl7Var.b != 0) {
                            kt4.a(yv1Var, wl7Var);
                        }
                        if (j40Var.y2.v0(yv1Var, true, false)) {
                            yv1Var.rc(arrayList2);
                            if (wl7Var.b != 0) {
                                zm3Var.removeSelfFromStack();
                            }
                        } else {
                            zm3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((wl7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        vfa.B(j40Var.a).q0(tfa.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = j40Var.a;
                    if (arrayList2 != null) {
                        vfa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        vfa.B(i4).q0(tfa.f(tL_document, null, xa7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, j40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                zm3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    u41 b0 = u41.b0(R);
                    if (arrayList.size() == 1 && ((wl7) arrayList.get(0)).a == b6f.h(j40Var.a).e()) {
                        H = ki6.M0(2131750378, null);
                    } else if (arrayList.size() == 1 && ((wl7) arrayList.get(0)).a > j) {
                        H = ki6.a0(null, null, 2131750377, fj3.s(((wl7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((wl7) arrayList.get(0)).a < j) {
                        H = ki6.a0(null, null, 2131750382, fj3.s(((wl7) arrayList.get(0)).a));
                    } else {
                        H = ki6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                qzc qzcVar = (qzc) obj3;
                String str = (String) obj2;
                g38 g38Var = (g38) obj;
                ny0 ny0Var = ((iy0) obj4).d;
                long j5 = ((wl7) arrayList.get(0)).a;
                Bundle m2 = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fj3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + n6f.p(qzcVar) + " " + str);
                Activity activity = ny0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (gj7.w1(ny0Var.L).C(m2, lastFragment, null, null)) {
                        g38Var.dismiss();
                        ny0Var.h0 = true;
                        nm.r(ny0Var.y0);
                        ny0Var.H.f();
                        yv7.f(ny0Var.L).n(ny0Var, 117);
                        yv7.e().n(ny0Var, 274);
                        yv7.f(ny0Var.L).n(ny0Var, 242);
                        if (!ny0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            ny0Var.U0 = true;
                        }
                        gr5 gr5Var = new gr5(new yv1(m2));
                        gr5Var.b = true;
                        lastFragment.presentFragment(gr5Var);
                    }
                }
                return true;
            default:
                qzc qzcVar2 = (qzc) obj3;
                String str2 = (String) obj2;
                g38 g38Var2 = (g38) obj;
                v22 v22Var = (v22) ((c90) obj4).e;
                long j6 = ((wl7) arrayList.get(0)).a;
                Bundle m3 = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fj3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + n6f.p(qzcVar2) + " " + str2);
                e eVar = v22Var.n1;
                if (gj7.w1(v22Var.Q2).C(m3, eVar, null, null)) {
                    g38Var2.dismiss();
                    v22Var.V(true);
                    gr5 gr5Var2 = new gr5(new yv1(m3));
                    gr5Var2.b = true;
                    eVar.presentFragment(gr5Var2);
                }
                return true;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((l) obj4).P((String) obj3, (String) obj2, (ev) obj);
                return;
            case 4:
                ((yv1) obj4).w9((qzc) obj3, (AtomicBoolean) obj2, (ppb) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.I1;
                ls7 ls7Var = new ls7((e) obj, (LaunchActivity) obj4);
                ls7Var.D0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    e38 e38Var = ls7Var.l1;
                    if (e38Var != null) {
                        e38Var.getEditText().setText(str4);
                    } else {
                        ls7Var.C1 = str4;
                    }
                    e38 e38Var2 = ls7Var.m1;
                    if (e38Var2 != null) {
                        e38Var2.getEditText().setText(str);
                    } else {
                        ls7Var.D1 = str;
                    }
                }
                ls7Var.show();
                return;
            case 14:
                ((po6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 27:
                uue uueVar = (uue) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                uueVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                uueVar.h1(true, false);
                u41.b0(uueVar).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new it4(uueVar, (byte) 4), new pdb(uueVar, (ArrayList) obj2, (Runnable) obj, (byte) 17)).j();
                uueVar.L0();
                zeVar.dismiss();
                return;
            default:
                sqf sqfVar = (sqf) obj4;
                ni2 ni2Var = (ni2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ni2Var.isEnabled()) {
                    boolean b2 = ni2Var.b();
                    ni2Var.setEnabled(false);
                    d21 h = zeVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new nqf(sqfVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar.getResourceProvider(), sqfVar.getParentActivity());
                        String M0 = ki6.M0(2131742508, null);
                        ze zeVar2 = alertDialog$Builder.a;
                        zeVar2.V = M0;
                        zeVar2.X = ki6.V(null, null, 2131742312, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(ki6.M0(2131742506, null), new t6a((byte) 8));
                        alertDialog$Builder.j(ki6.M0(2131742350, null), new fqf(sqfVar, (byte) 1));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        nqf nqfVar = new nqf(sqfVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new jg2(cVar, nqfVar, (byte) 19));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public yu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public yu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
