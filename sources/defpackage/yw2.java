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
public final class yw2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yw2(ae1 ae1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = ae1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        td9 td9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ix2 ix2Var = (ix2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!ix2Var.s) {
                    ix2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = ix2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        fx2 fx2Var = (fx2) entry.getValue();
                        for (int i2 = 0; i2 < fx2Var.g.size(); i2++) {
                            hashMap2.put((String) fx2Var.g.get(i2), fx2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        fx2 fx2Var2 = (fx2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= fx2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) fx2Var2.g.get(i4));
                            if (str2 != null) {
                                fx2Var2.b = str2;
                                hashMap.put(str2, fx2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (e21.a) {
                        ef4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    ix2Var.getMessagesStorage().b1(hashMap, true, false);
                    return;
                }
                return;
            case 1:
                td9 td9Var2 = (td9) this.b;
                Object obj = this.c;
                if (td9Var2 != null) {
                    td9Var2.setOnItemClickListener((hd9) obj);
                    return;
                }
                return;
            case 2:
                u42 u42Var = (u42) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new yw2(u42Var, new ArrayList(), (byte) 3));
                    return;
                }
                String K3 = pl.K3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = u42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    d03 d03Var = (d03) obj2;
                    String str4 = d03Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = pl.K3(d03Var.a).toLowerCase();
                    String str5 = d03Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = pl.K3(d03Var.b).toLowerCase();
                    String str6 = d03Var.c;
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
                    arrayList.add(d03Var);
                    str3 = str;
                }
                pl.e3(new yw2(u42Var, arrayList, (byte) 3));
                return;
            case 3:
                u42 u42Var2 = (u42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                h03 h03Var = (h03) u42Var2.n;
                if (h03Var.f) {
                    u42Var2.e = arrayList3;
                    if (h03Var.e && (td9Var = h03Var.a) != null) {
                        yd9 adapter = td9Var.getAdapter();
                        u42 u42Var3 = h03Var.d;
                        if (adapter != u42Var3) {
                            h03Var.a.setAdapter(u42Var3);
                            h03Var.a.setFastScrollVisible(false);
                        }
                    }
                    u42Var2.f();
                    return;
                }
                return;
            case 4:
                ((u03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                os2 os2Var = ((u03) ((ae1) this.b).f).d;
                String b = b26.b(1024, (String) this.c);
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
                        ((e23) ((z17) os2Var.b).c).a(new pub(os2Var, (byte) 21));
                        return;
                    }
                    return;
                }
            case 6:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                u03 u03Var = (u03) ((ae1) this.b).f;
                Thread currentThread = Thread.currentThread();
                u03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                d23 d23Var = u03Var.n;
                if (d23Var == null || !d23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = u03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    h74 h74Var = new h74(e, j2, map);
                    zga zgaVar = u03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    zgaVar.g(th, currentThread, "error", h74Var, false);
                    return;
                }
                return;
            case 7:
                ((ly0) this.b).dismiss();
                l11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                dw3 dw3Var = (dw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = dw3Var.getText().toString();
                String str8 = "bot";
                str8 = (p23.a(charSequence, "bot") || p23.c(charSequence, treeSet) != null) ? "" : "";
                cw3 cw3Var = dw3Var.d;
                cw3Var.setRightText(str8);
                int M = pl.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                cw3Var.setPadding(0, M, pl.M(f), pl.M(15.0f));
                return;
            case 9:
                kh7.s1(((g33) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((f43) this.b).onResult((r33) this.c);
                return;
            case 11:
                a33 a33Var = (a33) this.c;
                f43 f43Var = ((o33) this.b).f;
                if (f43Var != null) {
                    f43Var.onResult(a33Var);
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            case 12:
                ((f43) this.b).a((s23) this.c);
                return;
            case 13:
                v33 v33Var = (v33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    v33Var.S1 = groupcallstreamrtmpurl.url;
                    v33Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(v33Var.T1);
                    v33Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    v33Var.U1.setSpan(new dub(obj3, 0), 0, v33Var.U1.length(), 0);
                    v33Var.V1.O(false);
                    return;
                }
                return;
            case 14:
                ((n43) this.b).e().a((py4) this.c);
                return;
            case 15:
                ((n43) this.b).e().onResult((ty4) this.c);
                return;
            case 16:
                ((n43) this.b).e().a(((ef9) this.c).a);
                return;
            case 17:
                ((f43) this.b).a(this.c);
                return;
            case 18:
                r33 r33Var = (r33) this.c;
                f43 f43Var2 = ((u43) this.b).f;
                if (f43Var2 != null) {
                    f43Var2.onResult(r33Var);
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((f43) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((f43) this.b, (ef9) this.c);
                return;
            case 21:
                d73 d73Var = (d73) this.b;
                za9 za9Var = (za9) this.c;
                d73Var.l = true;
                d73Var.a.invalidate();
                za9Var.d1 = false;
                za9Var.invalidate();
                d73Var.c(true);
                return;
            case 22:
                l73 l73Var = (l73) this.b;
                qa qaVar = (qa) this.c;
                l73Var.getText().delete(l73Var.getText().getSpanStart(qaVar), l73Var.getText().getSpanEnd(qaVar));
                l73Var.setCursorVisible(true);
                l73Var.setLongClickable(true);
                return;
            case 23:
                p73 p73Var = (p73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(p73Var.c);
                StrictMode.ThreadPolicy threadPolicy = p73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                ib3 ib3Var = (ib3) this.b;
                lm6 lm6Var = (lm6) this.c;
                jb3 jb3Var = ib3Var.Q2;
                Activity parentActivity = jb3Var.getParentActivity();
                ba4 ba4Var = jb3Var.b;
                int m = lm6Var.m();
                if (lm6Var.m() == 1) {
                    j = ((TLRPC.Dialog) lm6Var.n(0)).id;
                } else {
                    j = 0;
                }
                c41.x(parentActivity, ba4Var, m, j, lvb.v0(lvb.wj, ib3Var.H0), lvb.v0(lvb.yj, ib3Var.H0)).j();
                return;
            case 25:
                uc3 uc3Var = (uc3) this.b;
                mr4 mr4Var = (mr4) this.c;
                vc3 vc3Var = uc3Var.d;
                if (vc3Var.F != 0 && !uc3Var.c) {
                    Looper looper = vc3Var.J;
                    looper.getClass();
                    uc3Var.b = vc3Var.b(looper, uc3Var.a, mr4Var, false);
                    vc3Var.y.add(uc3Var);
                    return;
                }
                return;
            case 26:
                jd3 jd3Var = (jd3) this.b;
                Uri uri = (Uri) this.c;
                jd3Var.s = false;
                if (jd3Var.a.equals(jd3Var.y.I) || jd3Var.x) {
                    jd3Var.b(uri);
                    return;
                }
                return;
            case 27:
                e eVar = (e) this.c;
                ze3 ze3Var = (ze3) ((xe3) this.b).c;
                ze3Var.a();
                ze3Var.c();
                int w0 = lvb.w0(null, lvb.q6, false);
                u89 u89Var = ze3Var.d;
                u89Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = lvb.i1();
                dsb dsbVar = ze3Var.e;
                if (i1) {
                    dsbVar.p(ag6.M0(2131745138, null), u89Var, true);
                    dsbVar.x += 2;
                } else {
                    dsbVar.p(ag6.M0(2131745139, null), u89Var, true);
                    dsbVar.x += 2;
                }
                lvb.K1(eVar);
                return;
            case 28:
                ((pf3) ((aj2) this.b).c).i.b((ync) this.c);
                return;
            default:
                Callable callable = (Callable) this.b;
                cg3 cg3Var = (cg3) ((p35) this.c).a;
                try {
                    cg3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    cg3Var.l(e2);
                    return;
                }
        }
    }

    public yw2(ib3 ib3Var, lm6 lm6Var, int i) {
        this.a = (byte) 24;
        this.b = ib3Var;
        this.c = lm6Var;
    }

    public yw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
