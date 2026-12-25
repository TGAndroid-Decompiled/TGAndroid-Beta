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
public final class yz2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yz2(cg1 cg1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = cg1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        un9 un9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((h03) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                h03 h03Var = (h03) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!h03Var.s) {
                    h03Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = h03Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        e03 e03Var = (e03) entry.getValue();
                        for (int i2 = 0; i2 < e03Var.g.size(); i2++) {
                            hashMap2.put((String) e03Var.g.get(i2), e03Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        e03 e03Var2 = (e03) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= e03Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) e03Var2.g.get(i4));
                            if (str2 != null) {
                                e03Var2.b = str2;
                                hashMap.put(str2, e03Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (e41.a) {
                        rk4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    h03Var.getMessagesStorage().d1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                un9 un9Var2 = (un9) this.b;
                Object obj = this.c;
                if (un9Var2 != null) {
                    un9Var2.setOnItemClickListener((in9) obj);
                    return;
                }
                return;
            case 3:
                w62 w62Var = (w62) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new yz2(w62Var, new ArrayList(), (byte) 4));
                    return;
                }
                String M3 = cn.M3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = w62Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    c33 c33Var = (c33) obj2;
                    String str4 = c33Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = cn.M3(c33Var.a).toLowerCase();
                    String str5 = c33Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = cn.M3(c33Var.b).toLowerCase();
                    String str6 = c33Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(M3) && !lowerCase3.contains(" ".concat(M3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(M3) && !lowerCase5.contains(" ".concat(M3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(c33Var);
                    str3 = str;
                }
                cn.g3(new yz2(w62Var, arrayList, (byte) 4));
                return;
            case 4:
                w62 w62Var2 = (w62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                g33 g33Var = (g33) w62Var2.n;
                if (g33Var.f) {
                    w62Var2.e = arrayList3;
                    if (g33Var.e && (un9Var = g33Var.a) != null) {
                        zn9 adapter = un9Var.getAdapter();
                        w62 w62Var3 = g33Var.d;
                        if (adapter != w62Var3) {
                            g33Var.a.setAdapter(w62Var3);
                            g33Var.a.setFastScrollVisible(false);
                        }
                    }
                    w62Var2.f();
                    return;
                }
                return;
            case 5:
                ((t33) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                yl4 yl4Var = ((t33) ((cg1) this.b).f).d;
                String b = ta6.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) yl4Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) yl4Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) yl4Var.h).set(b, true);
                        ((e53) ((ma7) yl4Var.c).c).a(new ulc(yl4Var, (byte) 11));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                t33 t33Var = (t33) ((cg1) this.b).f;
                Thread currentThread = Thread.currentThread();
                t33Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                d53 d53Var = t33Var.n;
                if (d53Var == null || !d53Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = t33Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    gc4 gc4Var = new gc4(e, j2, map);
                    bsa bsaVar = t33Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    bsaVar.g(th, currentThread, "error", gc4Var, false);
                    return;
                }
                return;
            case 8:
                ((h01) this.b).dismiss();
                k31.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                t04 t04Var = (t04) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = t04Var.getText().toString();
                String str8 = "bot";
                str8 = (q53.a(charSequence, "bot") || q53.c(charSequence, treeSet) != null) ? "" : "";
                s04 s04Var = t04Var.d;
                s04Var.setRightText(str8);
                int M = cn.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                s04Var.setPadding(0, M, cn.M(f), cn.M(15.0f));
                return;
            case 10:
                cq7.w1(((h63) this.b).a).e4((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((g73) this.b).onResult((s63) this.c);
                return;
            case 12:
                b63 b63Var = (b63) this.c;
                g73 g73Var = ((p63) this.b).f;
                if (g73Var != null) {
                    g73Var.onResult(b63Var);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            case 13:
                ((g73) this.b).b((t53) this.c);
                return;
            case 14:
                w63 w63Var = (w63) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    w63Var.V1 = groupcallstreamrtmpurl.url;
                    w63Var.W1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w63Var.W1);
                    w63Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    w63Var.X1.setSpan(new w5c(obj3, 0), 0, w63Var.X1.length(), 0);
                    w63Var.Y1.O(false);
                    return;
                }
                return;
            case 15:
                ((o73) this.b).e().b((t45) this.c);
                return;
            case 16:
                ((o73) this.b).e().onResult((x45) this.c);
                return;
            case 17:
                ((o73) this.b).e().b(((fp9) this.c).a);
                return;
            case 18:
                ((g73) this.b).b(this.c);
                return;
            case 19:
                s63 s63Var = (s63) this.c;
                g73 g73Var2 = ((v73) this.b).f;
                if (g73Var2 != null) {
                    g73Var2.onResult(s63Var);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((g73) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((g73) this.b, (fp9) this.c);
                return;
            case 22:
                ea3 ea3Var = (ea3) this.b;
                bl9 bl9Var = (bl9) this.c;
                ea3Var.l = true;
                ea3Var.a.invalidate();
                bl9Var.g1 = false;
                bl9Var.invalidate();
                ea3Var.c(true);
                return;
            case 23:
                ma3 ma3Var = (ma3) this.b;
                ta taVar = (ta) this.c;
                ma3Var.getText().delete(ma3Var.getText().getSpanStart(taVar), ma3Var.getText().getSpanEnd(taVar));
                ma3Var.setCursorVisible(true);
                ma3Var.setLongClickable(true);
                return;
            case 24:
                qa3 qa3Var = (qa3) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(qa3Var.c);
                StrictMode.ThreadPolicy threadPolicy = qa3Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                me3 me3Var = (me3) this.b;
                jv6 jv6Var = (jv6) this.c;
                ne3 ne3Var = me3Var.T2;
                Activity parentActivity = ne3Var.getParentActivity();
                lf4 lf4Var = ne3Var.b;
                int m = jv6Var.m();
                if (jv6Var.m() == 1) {
                    j = ((TLRPC.Dialog) jv6Var.n(0)).id;
                } else {
                    j = 0;
                }
                b61.x(parentActivity, lf4Var, m, j, d7c.u0(d7c.oj, me3Var.K0), d7c.u0(d7c.qj, me3Var.K0)).j();
                return;
            case 26:
                ig3 ig3Var = (ig3) this.b;
                gx4 gx4Var = (gx4) this.c;
                jg3 jg3Var = ig3Var.d;
                if (jg3Var.I != 0 && !ig3Var.c) {
                    Looper looper = jg3Var.M;
                    looper.getClass();
                    ig3Var.b = jg3Var.a(looper, ig3Var.a, gx4Var, false);
                    jg3Var.y.add(ig3Var);
                    return;
                }
                return;
            case 27:
                dh3 dh3Var = (dh3) this.b;
                Uri uri = (Uri) this.c;
                dh3Var.s = false;
                if (dh3Var.a.equals(dh3Var.y.L) || dh3Var.x) {
                    dh3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                wi3 wi3Var = (wi3) ((ui3) this.b).c;
                wi3Var.a();
                wi3Var.c();
                int v0 = d7c.v0(null, d7c.k6, false);
                vi9 vi9Var = wi3Var.d;
                vi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = d7c.j1();
                w3c w3cVar = wi3Var.e;
                if (j1) {
                    w3cVar.p(uo6.M0(2131745022, null), vi9Var, true);
                    w3cVar.y += 2;
                } else {
                    w3cVar.p(uo6.M0(2131745023, null), vi9Var, true);
                    w3cVar.y += 2;
                }
                d7c.M1(eVar);
                return;
            default:
                ((yj3) this.b).h.k(((xj3) this.c).b.F);
                return;
        }
    }

    public yz2(me3 me3Var, jv6 jv6Var, int i) {
        this.a = (byte) 25;
        this.b = me3Var;
        this.c = jv6Var;
    }

    public yz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
