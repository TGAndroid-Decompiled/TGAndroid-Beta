package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class zw2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zw2(ae1 ae1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = ae1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        mc9 mc9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                jx2 jx2Var = (jx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!jx2Var.s) {
                    jx2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = jx2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        gx2 gx2Var = (gx2) entry.getValue();
                        for (int i2 = 0; i2 < gx2Var.g.size(); i2++) {
                            hashMap2.put((String) gx2Var.g.get(i2), gx2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        gx2 gx2Var2 = (gx2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= gx2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) gx2Var2.g.get(i4));
                            if (str2 != null) {
                                gx2Var2.b = str2;
                                hashMap.put(str2, gx2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (e21.a) {
                        ve4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    jx2Var.getMessagesStorage().b1(hashMap, true, false);
                    return;
                }
                return;
            case 1:
                mc9 mc9Var2 = (mc9) this.b;
                Object obj = this.c;
                if (mc9Var2 != null) {
                    mc9Var2.setOnItemClickListener((ac9) obj);
                    return;
                }
                return;
            case 2:
                v42 v42Var = (v42) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new zw2(v42Var, new ArrayList(), (byte) 3));
                    return;
                }
                String K3 = pl.K3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = v42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    e03 e03Var = (e03) obj2;
                    String str4 = e03Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = pl.K3(e03Var.a).toLowerCase();
                    String str5 = e03Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = pl.K3(e03Var.b).toLowerCase();
                    String str6 = e03Var.c;
                    if (str6 == null) {
                        str6 = str3;
                    }
                    if (TextUtils.isEmpty(str6)) {
                        concat = str3;
                    } else {
                        concat = "+".concat(str6);
                    }
                    if (!lowerCase2.startsWith(lowerCase)) {
                        str = str3;
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(K3) && !lowerCase3.contains(" ".concat(K3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(K3) && !lowerCase5.contains(" ".concat(K3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(e03Var);
                    str3 = str;
                }
                pl.e3(new zw2(v42Var, arrayList, (byte) 3));
                return;
            case 3:
                v42 v42Var2 = (v42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                i03 i03Var = (i03) v42Var2.n;
                if (i03Var.f) {
                    v42Var2.e = arrayList3;
                    if (i03Var.e && (mc9Var = i03Var.a) != null) {
                        sc9 adapter = mc9Var.getAdapter();
                        v42 v42Var3 = i03Var.d;
                        if (adapter != v42Var3) {
                            i03Var.a.setAdapter(v42Var3);
                            i03Var.a.setFastScrollVisible(false);
                        }
                    }
                    v42Var2.f();
                    return;
                }
                return;
            case 4:
                ((v03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                os2 os2Var = ((v03) ((ae1) this.b).f).d;
                String b = s16.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) os2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) os2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) os2Var.h).set(b, true);
                        ((f23) ((p17) os2Var.b).c).a(new byb(os2Var, (byte) 16));
                        return;
                    }
                    return;
                }
            case 6:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                v03 v03Var = (v03) ((ae1) this.b).f;
                Thread currentThread = Thread.currentThread();
                v03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                e23 e23Var = v03Var.n;
                if (e23Var == null || !e23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = v03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    i74 i74Var = new i74(e, j2, map);
                    sfa sfaVar = v03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    sfaVar.g(th, currentThread, "error", i74Var, false);
                    return;
                }
                return;
            case 7:
                ((ly0) this.b).dismiss();
                l11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                cw3 cw3Var = (cw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = cw3Var.getText().toString();
                String str8 = "bot";
                str8 = (q23.a(charSequence, "bot") || q23.c(charSequence, treeSet) != null) ? "" : "";
                bw3 bw3Var = cw3Var.d;
                bw3Var.setRightText(str8);
                int M = pl.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                bw3Var.setPadding(0, M, pl.M(f), pl.M(15.0f));
                return;
            case 9:
                ah7.s1(((h33) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((f43) this.b).onResult((s33) this.c);
                return;
            case 11:
                b33 b33Var = (b33) this.c;
                f43 f43Var = ((p33) this.b).f;
                if (f43Var != null) {
                    f43Var.onResult(b33Var);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            case 12:
                ((f43) this.b).a((t23) this.c);
                return;
            case 13:
                w33 w33Var = (w33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    w33Var.S1 = groupcallstreamrtmpurl.url;
                    w33Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w33Var.T1);
                    w33Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    w33Var.U1.setSpan(new qsb(obj3, 0), 0, w33Var.U1.length(), 0);
                    w33Var.V1.O(false);
                    return;
                }
                return;
            case 14:
                ((n43) this.b).e().a((hy4) this.c);
                return;
            case 15:
                ((n43) this.b).e().onResult((ly4) this.c);
                return;
            case 16:
                ((n43) this.b).e().a(((zd9) this.c).a);
                return;
            case 17:
                ((f43) this.b).a(this.c);
                return;
            case 18:
                s33 s33Var = (s33) this.c;
                f43 f43Var2 = ((u43) this.b).f;
                if (f43Var2 != null) {
                    f43Var2.onResult(s33Var);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((f43) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((f43) this.b, (zd9) this.c);
                return;
            case 21:
                e73 e73Var = (e73) this.b;
                s99 s99Var = (s99) this.c;
                e73Var.l = true;
                e73Var.a.invalidate();
                s99Var.d1 = false;
                s99Var.invalidate();
                e73Var.c(true);
                return;
            case 22:
                m73 m73Var = (m73) this.b;
                qa qaVar = (qa) this.c;
                m73Var.getText().delete(m73Var.getText().getSpanStart(qaVar), m73Var.getText().getSpanEnd(qaVar));
                m73Var.setCursorVisible(true);
                m73Var.setLongClickable(true);
                return;
            case 23:
                q73 q73Var = (q73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(q73Var.c);
                StrictMode.ThreadPolicy threadPolicy = q73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                jb3 jb3Var = (jb3) this.b;
                bm6 bm6Var = (bm6) this.c;
                kb3 kb3Var = jb3Var.Q2;
                Activity parentActivity = kb3Var.getParentActivity();
                ca4 ca4Var = kb3Var.b;
                int m = bm6Var.m();
                if (bm6Var.m() == 1) {
                    j = ((TLRPC.Dialog) bm6Var.n(0)).id;
                } else {
                    j = 0;
                }
                c41.x(parentActivity, ca4Var, m, j, wtb.v0(wtb.wj, jb3Var.H0), wtb.v0(wtb.yj, jb3Var.H0)).j();
                return;
            case 25:
                vc3 vc3Var = (vc3) this.b;
                er4 er4Var = (er4) this.c;
                wc3 wc3Var = vc3Var.d;
                if (wc3Var.F != 0 && !vc3Var.c) {
                    Looper looper = wc3Var.J;
                    looper.getClass();
                    vc3Var.b = wc3Var.b(looper, vc3Var.a, er4Var, false);
                    wc3Var.y.add(vc3Var);
                    return;
                }
                return;
            case 26:
                kd3 kd3Var = (kd3) this.b;
                Uri uri = (Uri) this.c;
                kd3Var.s = false;
                if (kd3Var.a.equals(kd3Var.y.I) || kd3Var.x) {
                    kd3Var.b(uri);
                    return;
                }
                return;
            case 27:
                e eVar = (e) this.c;
                af3 af3Var = (af3) ((ye3) this.b).c;
                af3Var.a();
                af3Var.c();
                int w0 = wtb.w0(null, wtb.q6, false);
                l79 l79Var = af3Var.d;
                l79Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = wtb.i1();
                qqb qqbVar = af3Var.e;
                if (i1) {
                    qqbVar.p(qf6.M0(2131745179, null), l79Var, true);
                    qqbVar.x += 2;
                } else {
                    qqbVar.p(qf6.M0(2131745180, null), l79Var, true);
                    qqbVar.x += 2;
                }
                wtb.K1(eVar);
                return;
            case 28:
                ((qf3) ((bj2) this.b).c).i.a((imc) this.c);
                return;
            default:
                Callable callable = (Callable) this.b;
                dg3 dg3Var = (dg3) ((vu2) this.c).a;
                try {
                    dg3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    dg3Var.l(e2);
                    return;
                }
        }
    }

    public zw2(jb3 jb3Var, bm6 bm6Var, int i) {
        this.a = (byte) 24;
        this.b = jb3Var;
        this.c = bm6Var;
    }

    public zw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
