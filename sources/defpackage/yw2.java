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
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class yw2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yw2(pe1 pe1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = pe1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        kf9 kf9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((hx2) this.b).a((qzc) this.c);
                return;
            case 1:
                hx2 hx2Var = (hx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!hx2Var.s) {
                    hx2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = hx2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        ex2 ex2Var = (ex2) entry.getValue();
                        for (int i2 = 0; i2 < ex2Var.g.size(); i2++) {
                            hashMap2.put((String) ex2Var.g.get(i2), ex2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        ex2 ex2Var2 = (ex2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= ex2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) ex2Var2.g.get(i4));
                            if (str2 != null) {
                                ex2Var2.b = str2;
                                hashMap.put(str2, ex2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (y21.a) {
                        tg4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    hx2Var.getMessagesStorage().e1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                kf9 kf9Var2 = (kf9) this.b;
                Object obj = this.c;
                if (kf9Var2 != null) {
                    kf9Var2.setOnItemClickListener((ye9) obj);
                    return;
                }
                return;
            case 3:
                t42 t42Var = (t42) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new yw2(t42Var, new ArrayList(), (byte) 4));
                    return;
                }
                String N3 = nm.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = t42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    b03 b03Var = (b03) obj2;
                    String str4 = b03Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = nm.N3(b03Var.a).toLowerCase();
                    String str5 = b03Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = nm.N3(b03Var.b).toLowerCase();
                    String str6 = b03Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(N3) && !lowerCase3.contains(" ".concat(N3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(N3) && !lowerCase5.contains(" ".concat(N3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(b03Var);
                    str3 = str;
                }
                nm.h3(new yw2(t42Var, arrayList, (byte) 4));
                return;
            case 4:
                t42 t42Var2 = (t42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                f03 f03Var = (f03) t42Var2.n;
                if (f03Var.f) {
                    t42Var2.e = arrayList3;
                    if (f03Var.e && (kf9Var = f03Var.a) != null) {
                        of9 adapter = kf9Var.getAdapter();
                        t42 t42Var3 = f03Var.d;
                        if (adapter != t42Var3) {
                            f03Var.a.setAdapter(t42Var3);
                            f03Var.a.setFastScrollVisible(false);
                        }
                    }
                    t42Var2.f();
                    return;
                }
                return;
            case 5:
                ((s03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                ai4 ai4Var = ((s03) ((pe1) this.b).f).d;
                String b = r46.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) ai4Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) ai4Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) ai4Var.h).set(b, true);
                        ((d23) ((w37) ai4Var.c).c).a(new dwe(ai4Var, (byte) 12));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                s03 s03Var = (s03) ((pe1) this.b).f;
                Thread currentThread = Thread.currentThread();
                s03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                c23 c23Var = s03Var.n;
                if (c23Var == null || !c23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = s03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    m84 m84Var = new m84(e, j2, map);
                    lia liaVar = s03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    liaVar.g(th, currentThread, "error", m84Var, false);
                    return;
                }
                return;
            case 8:
                ((dz0) this.b).dismiss();
                e21.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                px3 px3Var = (px3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = px3Var.getText().toString();
                String str8 = "bot";
                str8 = (p23.a(charSequence, "bot") || p23.c(charSequence, treeSet) != null) ? "" : "";
                ox3 ox3Var = px3Var.d;
                ox3Var.setRightText(str8);
                int M = nm.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                ox3Var.setPadding(0, M, nm.M(f), nm.M(15.0f));
                return;
            case 10:
                gj7.w1(((e33) this.b).a).f4((ezc) this.c, false);
                return;
            case 11:
                ((c43) this.b).onResult((p33) this.c);
                return;
            case 12:
                z23 z23Var = (z23) this.c;
                c43 c43Var = ((m33) this.b).f;
                if (c43Var != null) {
                    c43Var.onResult(z23Var);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            case 13:
                ((c43) this.b).r((s23) this.c);
                return;
            case 14:
                t33 t33Var = (t33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof rgd)) {
                    rgd rgdVar = (rgd) tLObject;
                    t33Var.V1 = rgdVar.url;
                    t33Var.W1 = rgdVar.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t33Var.W1);
                    t33Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    t33Var.X1.setSpan(new the(obj3, 0), 0, t33Var.X1.length(), 0);
                    t33Var.Y1.O(false);
                    return;
                }
                return;
            case 15:
                ((k43) this.b).e().r((p05) this.c);
                return;
            case 16:
                ((k43) this.b).e().onResult((t05) this.c);
                return;
            case 17:
                ((k43) this.b).e().r(((ug9) this.c).a);
                return;
            case 18:
                ((c43) this.b).r(this.c);
                return;
            case 19:
                p33 p33Var = (p33) this.c;
                c43 c43Var2 = ((r43) this.b).f;
                if (c43Var2 != null) {
                    c43Var2.onResult(p33Var);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((c43) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((c43) this.b, (ug9) this.c);
                return;
            case 22:
                b73 b73Var = (b73) this.b;
                vc9 vc9Var = (vc9) this.c;
                b73Var.l = true;
                b73Var.a.invalidate();
                vc9Var.g1 = false;
                vc9Var.invalidate();
                b73Var.c(true);
                return;
            case 23:
                j73 j73Var = (j73) this.b;
                ra raVar = (ra) this.c;
                j73Var.getText().delete(j73Var.getText().getSpanStart(raVar), j73Var.getText().getSpanEnd(raVar));
                j73Var.setCursorVisible(true);
                j73Var.setLongClickable(true);
                return;
            case 24:
                n73 n73Var = (n73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(n73Var.c);
                StrictMode.ThreadPolicy threadPolicy = n73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                jb3 jb3Var = (jb3) this.b;
                xo6 xo6Var = (xo6) this.c;
                kb3 kb3Var = jb3Var.T2;
                Activity parentActivity = kb3Var.getParentActivity();
                au0 au0Var = kb3Var.b;
                int m = xo6Var.m();
                if (xo6Var.m() == 1) {
                    j = ((yxb) xo6Var.n(0)).id;
                } else {
                    j = 0;
                }
                u41.x(parentActivity, au0Var, m, j, aje.u0(aje.oj, jb3Var.K0), aje.u0(aje.qj, jb3Var.K0)).j();
                return;
            case 26:
                fd3 fd3Var = (fd3) this.b;
                dt4 dt4Var = (dt4) this.c;
                gd3 gd3Var = fd3Var.d;
                if (gd3Var.I != 0 && !fd3Var.c) {
                    Looper looper = gd3Var.M;
                    looper.getClass();
                    fd3Var.b = gd3Var.c(looper, fd3Var.a, dt4Var, false);
                    gd3Var.y.add(fd3Var);
                    return;
                }
                return;
            case 27:
                ce3 ce3Var = (ce3) this.b;
                Uri uri = (Uri) this.c;
                ce3Var.s = false;
                if (ce3Var.a.equals(ce3Var.y.L) || ce3Var.x) {
                    ce3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                uf3 uf3Var = (uf3) ((sf3) this.b).c;
                uf3Var.a();
                uf3Var.c();
                int v0 = aje.v0(null, aje.k6, false);
                pa9 pa9Var = uf3Var.d;
                pa9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = aje.j1();
                tfe tfeVar = uf3Var.e;
                if (j1) {
                    tfeVar.p(ki6.M0(2131745022, null), pa9Var, true);
                    tfeVar.y += 2;
                } else {
                    tfeVar.p(ki6.M0(2131745023, null), pa9Var, true);
                    tfeVar.y += 2;
                }
                aje.M1(eVar);
                return;
            default:
                ((wg3) this.b).h.k(((vg3) this.c).b.F);
                return;
        }
    }

    public yw2(jb3 jb3Var, xo6 xo6Var, int i) {
        this.a = (byte) 25;
        this.b = jb3Var;
        this.c = xo6Var;
    }

    public yw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
