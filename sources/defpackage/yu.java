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
public final class yu implements re, um3, ok, OnFailureListener, eg3, a08, wz6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, wm7, obf, bk0, t18 {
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
        ntb ntbVar;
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
                ((my2) obj3).x((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                p82 p82Var = (p82) obj3;
                p82Var.y0.a((TLRPC.TL_messageMediaPoll) obj, p82Var.g0, p82Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                p82Var.d.W(true);
                return;
            case 7:
                my2 my2Var = (my2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                ntb ntbVar2 = (ntb) obj2;
                if (document != null) {
                    ntbVar = document;
                } else {
                    ntbVar = ntbVar2;
                }
                my2Var.p0(ntbVar, this.e, z, i, i2);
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
                zz6 zz6Var = (zz6) obj4;
                xz6 xz6Var = (xz6) obj3;
                yz6 yz6Var = (yz6) obj2;
                ubf ubfVar = (ubf) obj;
                HashMap hashMap = zz6Var.V1;
                if (hashMap.containsKey(xz6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        vz6 vz6Var = (vz6) obj5;
                        if (!TextUtils.isEmpty(vz6Var.a) && !vz6Var.a.startsWith("animated_")) {
                            sb.append(vz6Var.a);
                        }
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.lang_code = new ArrayList<>();
                    boolean z = xz6Var.a;
                    String str2 = xz6Var.b;
                    tLMethod.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod.lang_code.add(str2);
                    }
                    tLMethod.emoticon = sb.toString();
                    tLMethod.q = xz6Var.c;
                    tLMethod.limit = 100;
                    if (yz6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = yz6Var.b.intValue();
                    }
                    tLMethod.offset = intValue;
                    hashMap.put(xz6Var, Integer.valueOf(zz6Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(zz6Var, xz6Var, yz6Var, ubfVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                wcd G0 = mk7.w1(((qba) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((vz6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = oz3.c(((vz6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    ksb ksbVar = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(ksbVar.id)) && (ksbVar.emoticon.contains(c) || c.contains(ksbVar.emoticon))) {
                                        if (ksbVar.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(af9.d(ksbVar));
                                        hashSet.add(Long.valueOf(ksbVar.id));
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
                    String str3 = ((vz6) arrayList.get(i4)).a;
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
                nm.h3(new i3a((h7b) obj4, list, (kg2) obj3, (kbc) obj2, fk0Var, (Activity) obj, (byte) 10));
                return;
            default:
                nm.h3(new g6b(list, (nbf) obj4, (lbc) obj3, (mtc) obj2, (Activity) obj));
                return;
        }
    }

    @Override
    public final void f(c08 c08Var, int i) {
        og5 og5Var = (og5) this.b;
        c08 c08Var2 = (c08) this.c;
        hf5 hf5Var = (hf5) this.d;
        if5 if5Var = (if5) this.e;
        try {
            og5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qk.g(og5Var.L1, og5Var.K1, 0L, 604800L, 2, c08Var2, hf5Var, if5Var);
    }

    @Override
    public final defpackage.gj9 g(int r17, defpackage.a0f r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu.g(int, a0f, int[]):gj9");
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ule uleVar = (ule) this.d;
        jhe jheVar = (jhe) this.e;
        Float f = (Float) obj;
        LinearLayout j = y69.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, euh.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, euh.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, euh.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(nm.r1("fonts/num.otf"));
        ane.X(textView, yle.d5, uleVar);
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
        j.addView(textView, euh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new ghe(jheVar, j, false);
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
                final n33 n33Var = (n33) obj3;
                final Executor executor = (Executor) obj2;
                final d43 d43Var = (d43) obj;
                exc.getClass();
                vw4 vw4Var = new vw4(n33Var, exc, executor, d43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final d43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = d43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object s23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof np) {
                            int statusCode = ((np) exc2).getStatusCode();
                            if (statusCode == 16) {
                                s23Var = new r23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                s23Var = new s23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                s23Var = new w23(exc2.getMessage());
                            } else if (n43.b.contains(Integer.valueOf(statusCode))) {
                                s23Var = new v23(exc2.getMessage());
                            } else {
                                s23Var = new s23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof b9f) {
                            s23Var = new s23("API is unsupported", (byte) 3);
                        } else {
                            s23Var = new s23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new zw2(this.c, s23Var, (byte) 13));
                        return a8f.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a((CancellationSignal) obj4)) {
                    vw4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (d43) obj, exc);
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
                yba ybaVar = (yba) obj4;
                k2d k2dVar = (k2d) obj3;
                p5c p5cVar = (p5c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    ybaVar.R1 = mk7.w1(ybaVar.a).O0(Long.valueOf(j));
                    ybaVar.U0(k2dVar, p5cVar, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                oha ohaVar = (oha) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e86 e86Var = (e86) obj;
                if (j != 0) {
                    ohaVar.P(-j, uri, arrayList, e86Var);
                    return;
                } else {
                    e86Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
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
                dc7 dc7Var = (dc7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((bn7) arrayList.get(0)).a != t9f.h(j40Var.a).e() && charSequence == null && arrayList2 != null) {
                        bn7 bn7Var = (bn7) arrayList.get(0);
                        long j3 = bn7Var.a;
                        Bundle m = eu2.m("scrollToTopOnResume", true);
                        if (gj3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (gj3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        yv1 yv1Var = new yv1(m);
                        if (bn7Var.b != 0) {
                            lt4.a(yv1Var, bn7Var);
                        }
                        if (j40Var.y2.v0(yv1Var, true, false)) {
                            yv1Var.tc(arrayList2);
                            if (bn7Var.b != 0) {
                                an3Var.removeSelfFromStack();
                            }
                        } else {
                            an3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((bn7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        oha.B(j40Var.a).q0(mha.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = j40Var.a;
                    if (arrayList2 != null) {
                        oha.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        oha.B(i4).q0(mha.f(tL_document, null, dc7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, j40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                an3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    v41 b0 = v41.b0(R);
                    if (arrayList.size() == 1 && ((bn7) arrayList.get(0)).a == t9f.h(j40Var.a).e()) {
                        H = fj6.M0(2131750378, null);
                    } else if (arrayList.size() == 1 && ((bn7) arrayList.get(0)).a > j) {
                        H = fj6.a0(null, null, 2131750377, gj3.s(((bn7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((bn7) arrayList.get(0)).a < j) {
                        H = fj6.a0(null, null, 2131750382, gj3.s(((bn7) arrayList.get(0)).a));
                    } else {
                        H = fj6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                k2d k2dVar = (k2d) obj3;
                String str = (String) obj2;
                x48 x48Var = (x48) obj;
                ny0 ny0Var = ((iy0) obj4).d;
                long j5 = ((bn7) arrayList.get(0)).a;
                Bundle m2 = eu2.m("scrollToTopOnResume", true);
                if (gj3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (gj3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + faf.p(k2dVar) + " " + str);
                Activity activity = ny0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (mk7.w1(ny0Var.L).C(m2, lastFragment, null, null)) {
                        x48Var.dismiss();
                        ny0Var.h0 = true;
                        nm.r(ny0Var.y0);
                        ny0Var.H.f();
                        ex7.f(ny0Var.L).n(ny0Var, 117);
                        ex7.e().n(ny0Var, 274);
                        ex7.f(ny0Var.L).n(ny0Var, 242);
                        if (!ny0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            ny0Var.U0 = true;
                        }
                        ir5 ir5Var = new ir5(new yv1(m2));
                        ir5Var.b = true;
                        lastFragment.presentFragment(ir5Var);
                    }
                }
                return true;
            default:
                k2d k2dVar2 = (k2d) obj3;
                String str2 = (String) obj2;
                x48 x48Var2 = (x48) obj;
                w22 w22Var = (w22) ((c90) obj4).e;
                long j6 = ((bn7) arrayList.get(0)).a;
                Bundle m3 = eu2.m("scrollToTopOnResume", true);
                if (gj3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (gj3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + faf.p(k2dVar2) + " " + str2);
                e eVar = w22Var.n1;
                if (mk7.w1(w22Var.Q2).C(m3, eVar, null, null)) {
                    x48Var2.dismiss();
                    w22Var.W(true);
                    ir5 ir5Var2 = new ir5(new yv1(m3));
                    ir5Var2.b = true;
                    eVar.presentFragment(ir5Var2);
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
                ((yv1) obj4).w9((k2d) obj3, (AtomicBoolean) obj2, (wrb) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.I1;
                qt7 qt7Var = new qt7((e) obj, (LaunchActivity) obj4);
                qt7Var.D0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    v48 v48Var = qt7Var.l1;
                    if (v48Var != null) {
                        v48Var.getEditText().setText(str4);
                    } else {
                        qt7Var.C1 = str4;
                    }
                    v48 v48Var2 = qt7Var.m1;
                    if (v48Var2 != null) {
                        v48Var2.getEditText().setText(str);
                    } else {
                        qt7Var.D1 = str;
                    }
                }
                qt7Var.show();
                return;
            case 14:
                ((kp6) obj4).M1((String) obj3, (String) obj2, (String) obj);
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
                xxe xxeVar = (xxe) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                xxeVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                xxeVar.h1(true, false);
                v41.b0(xxeVar).U(fj6.J0(hashSet.size(), "TopicsDeleted"), false, new jt4(xxeVar, (byte) 4), new bfb(xxeVar, (ArrayList) obj2, (Runnable) obj, (byte) 19)).j();
                xxeVar.L0();
                zeVar.dismiss();
                return;
            default:
                luf lufVar = (luf) obj4;
                oi2 oi2Var = (oi2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (oi2Var.isEnabled()) {
                    boolean b2 = oi2Var.b();
                    oi2Var.setEnabled(false);
                    e21 h = zeVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new guf(lufVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lufVar.getResourceProvider(), lufVar.getParentActivity());
                        String M0 = fj6.M0(2131742473, null);
                        ze zeVar2 = alertDialog$Builder.a;
                        zeVar2.V = M0;
                        zeVar2.X = fj6.V(null, null, 2131742277, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(fj6.M0(2131742471, null), new xha((byte) 7));
                        alertDialog$Builder.j(fj6.M0(2131742315, null), new nhf(lufVar, (byte) 6));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        guf gufVar = new guf(lufVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new kg2(cVar, gufVar, (byte) 19));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        ex5 J0 = nm.J0(b4gVar, false);
        int M = nm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((jie) this.b).d;
        int M2 = nm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = nm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(nm.M(16.0f) + i3, nm.M(16.0f), nm.M(16.0f) + i5, nm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return b4g.b;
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
