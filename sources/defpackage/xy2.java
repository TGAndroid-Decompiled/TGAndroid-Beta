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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class xy2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xy2(ef1 ef1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = ef1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        bn9 bn9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                gz2 gz2Var = (gz2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!gz2Var.s) {
                    gz2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = gz2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        dz2 dz2Var = (dz2) entry.getValue();
                        for (int i2 = 0; i2 < dz2Var.g.size(); i2++) {
                            hashMap2.put((String) dz2Var.g.get(i2), dz2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        dz2 dz2Var2 = (dz2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= dz2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) dz2Var2.g.get(i4));
                            if (str2 != null) {
                                dz2Var2.b = str2;
                                hashMap.put(str2, dz2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (g31.a) {
                        pj4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    gz2Var.getMessagesStorage().d1(hashMap, true, false);
                    return;
                }
                return;
            case 1:
                bn9 bn9Var2 = (bn9) this.b;
                Object obj = this.c;
                if (bn9Var2 != null) {
                    bn9Var2.setOnItemClickListener((pm9) obj);
                    return;
                }
                return;
            case 2:
                b62 b62Var = (b62) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new xy2(b62Var, new ArrayList(), (byte) 3));
                    return;
                }
                String L3 = cm.L3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = b62Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    c23 c23Var = (c23) obj2;
                    String str4 = c23Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = cm.L3(c23Var.a).toLowerCase();
                    String str5 = c23Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = cm.L3(c23Var.b).toLowerCase();
                    String str6 = c23Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(L3) && !lowerCase3.contains(" ".concat(L3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(L3) && !lowerCase5.contains(" ".concat(L3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(c23Var);
                    str3 = str;
                }
                cm.f3(new xy2(b62Var, arrayList, (byte) 3));
                return;
            case 3:
                b62 b62Var2 = (b62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                g23 g23Var = (g23) b62Var2.n;
                if (g23Var.f) {
                    b62Var2.e = arrayList3;
                    if (g23Var.e && (bn9Var = g23Var.a) != null) {
                        gn9 adapter = bn9Var.getAdapter();
                        b62 b62Var3 = g23Var.d;
                        if (adapter != b62Var3) {
                            g23Var.a.setAdapter(b62Var3);
                            g23Var.a.setFastScrollVisible(false);
                        }
                    }
                    b62Var2.f();
                    return;
                }
                return;
            case 4:
                ((t23) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                nu2 nu2Var = ((t23) ((ef1) this.b).f).d;
                String b = o96.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) nu2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) nu2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) nu2Var.h).set(b, true);
                        ((d43) ((p97) nu2Var.b).c).a(new noc(nu2Var, (byte) 6));
                        return;
                    }
                    return;
                }
            case 6:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                t23 t23Var = (t23) ((ef1) this.b).f;
                Thread currentThread = Thread.currentThread();
                t23Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                c43 c43Var = t23Var.n;
                if (c43Var == null || !c43Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = t23Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    cb4 cb4Var = new cb4(e, j2, map);
                    kra kraVar = t23Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    kraVar.g(th, currentThread, "error", cb4Var, false);
                    return;
                }
                return;
            case 7:
                ((jz0) this.b).dismiss();
                l21.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                nz3 nz3Var = (nz3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = nz3Var.getText().toString();
                String str8 = "bot";
                str8 = (q43.a(charSequence, "bot") || q43.c(charSequence, treeSet) != null) ? "" : "";
                mz3 mz3Var = nz3Var.d;
                mz3Var.setRightText(str8);
                int M = cm.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                mz3Var.setPadding(0, M, cm.M(f), cm.M(15.0f));
                return;
            case 9:
                ep7.s1(((g53) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((e63) this.b).onResult((r53) this.c);
                return;
            case 11:
                a53 a53Var = (a53) this.c;
                e63 e63Var = ((o53) this.b).f;
                if (e63Var != null) {
                    e63Var.onResult(a53Var);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            case 12:
                ((e63) this.b).b((t43) this.c);
                return;
            case 13:
                v53 v53Var = (v53) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    v53Var.V1 = groupcallstreamrtmpurl.url;
                    v53Var.W1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(v53Var.W1);
                    v53Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    v53Var.X1.setSpan(new b5c(obj3, 0), 0, v53Var.X1.length(), 0);
                    v53Var.Y1.O(false);
                    return;
                }
                return;
            case 14:
                ((m63) this.b).e().b((r35) this.c);
                return;
            case 15:
                ((m63) this.b).e().onResult((v35) this.c);
                return;
            case 16:
                ((m63) this.b).e().b(((mo9) this.c).a);
                return;
            case 17:
                ((e63) this.b).b(this.c);
                return;
            case 18:
                r53 r53Var = (r53) this.c;
                e63 e63Var2 = ((t63) this.b).f;
                if (e63Var2 != null) {
                    e63Var2.onResult(r53Var);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((e63) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((e63) this.b, (mo9) this.c);
                return;
            case 21:
                c93 c93Var = (c93) this.b;
                hk9 hk9Var = (hk9) this.c;
                c93Var.l = true;
                c93Var.a.invalidate();
                hk9Var.g1 = false;
                hk9Var.invalidate();
                c93Var.c(true);
                return;
            case 22:
                k93 k93Var = (k93) this.b;
                ta taVar = (ta) this.c;
                k93Var.getText().delete(k93Var.getText().getSpanStart(taVar), k93Var.getText().getSpanEnd(taVar));
                k93Var.setCursorVisible(true);
                k93Var.setLongClickable(true);
                return;
            case 23:
                o93 o93Var = (o93) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(o93Var.c);
                StrictMode.ThreadPolicy threadPolicy = o93Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                kd3 kd3Var = (kd3) this.b;
                cu6 cu6Var = (cu6) this.c;
                ld3 ld3Var = kd3Var.T2;
                Activity parentActivity = ld3Var.getParentActivity();
                je4 je4Var = ld3Var.b;
                int m = cu6Var.m();
                if (cu6Var.m() == 1) {
                    j = ((TLRPC.Dialog) cu6Var.n(0)).id;
                } else {
                    j = 0;
                }
                d51.x(parentActivity, je4Var, m, j, j6c.u0(j6c.oj, kd3Var.K0), j6c.u0(j6c.qj, kd3Var.K0)).j();
                return;
            case 25:
                gf3 gf3Var = (gf3) this.b;
                ew4 ew4Var = (ew4) this.c;
                hf3 hf3Var = gf3Var.d;
                if (hf3Var.I != 0 && !gf3Var.c) {
                    Looper looper = hf3Var.M;
                    looper.getClass();
                    gf3Var.b = hf3Var.a(looper, gf3Var.a, ew4Var, false);
                    hf3Var.y.add(gf3Var);
                    return;
                }
                return;
            case 26:
                bg3 bg3Var = (bg3) this.b;
                Uri uri = (Uri) this.c;
                bg3Var.s = false;
                if (bg3Var.a.equals(bg3Var.y.L) || bg3Var.x) {
                    bg3Var.b(uri);
                    return;
                }
                return;
            case 27:
                e eVar = (e) this.c;
                th3 th3Var = (th3) ((rh3) this.b).c;
                th3Var.a();
                th3Var.c();
                int v0 = j6c.v0(null, j6c.k6, false);
                bi9 bi9Var = th3Var.d;
                bi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean i1 = j6c.i1();
                b3c b3cVar = th3Var.e;
                if (i1) {
                    b3cVar.p(on6.M0(2131745064, null), bi9Var, true);
                    b3cVar.y += 2;
                } else {
                    b3cVar.p(on6.M0(2131745065, null), bi9Var, true);
                    b3cVar.y += 2;
                }
                j6c.L1(eVar);
                return;
            case 28:
                ((wi3) this.b).h.k(((vi3) this.c).b.F);
                return;
            default:
                ((zi3) ((yk2) this.b).c).i.b((b1d) this.c);
                return;
        }
    }

    public xy2(kd3 kd3Var, cu6 cu6Var, int i) {
        this.a = (byte) 24;
        this.b = kd3Var;
        this.c = cu6Var;
    }

    public xy2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
