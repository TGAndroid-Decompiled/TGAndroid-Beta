package defpackage;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import j$.util.Comparator$CC;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class x3f extends ph0 {
    public static final List W = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List X = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Y = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final uw4 P;
    public final HashMap Q;
    public final HashMap R;
    public final HashSet S;
    public final HashSet T;
    public final HashSet U;
    public final HashSet V;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final mk7 n;
    public final Boolean[] r;
    public final Boolean[] s;
    public final uw4 w;
    public final Set x;
    public final ArrayList y;

    public x3f(mk7 mk7Var) {
        super(mk7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.r = new Boolean[2];
        this.s = new Boolean[2];
        this.w = new uw4(16, 0.75f, true, (byte) 4);
        this.x = DesugarCollections.synchronizedSet(new HashSet());
        this.y = new ArrayList();
        this.H = new HashSet();
        this.I = new HashSet();
        this.J = new HashMap();
        this.K = new HashMap();
        this.L = new HashSet();
        this.M = new HashMap();
        this.N = new HashMap();
        this.O = new HashSet();
        this.P = new uw4(16, 0.75f, true, (byte) 5);
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = new HashSet();
        this.T = new HashSet();
        this.U = new HashSet();
        this.V = new HashSet();
        this.n = mk7Var;
        nm.i3(new axe(this, (byte) 9), 150L);
    }

    public static boolean B(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var != null && (message = dc7Var.k) != null && message.summary_from_language != null && !dc7Var.c4() && !dc7Var.G0 && !dc7Var.E4()) {
            int i = dc7Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(dc7Var.k.message) && dc7Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean C(dc7 dc7Var) {
        if (dc7Var != null && dc7Var.k != null && !dc7Var.c4() && !dc7Var.G0 && !dc7Var.E4() && !(dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = dc7Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(dc7Var.k.message) && !(dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = dc7Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !dc7Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static String I(dc7 dc7Var) {
        return dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
    }

    public static String J(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("_")) {
            String[] split = str.split("_", 2);
            return split[0].toLowerCase() + "-" + split[1].toUpperCase();
        } else if (str.contains("-")) {
            String[] split2 = str.split("-", 2);
            return split2[0].toLowerCase() + "-" + split2[1].toUpperCase();
        } else {
            return str;
        }
    }

    public static String V(int i, String str) {
        if (i == 1) {
            return str.concat("_on_device");
        }
        return str;
    }

    public static String l() {
        String str = fj6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList p() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = X;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = h2f.B0(h2f.H0(obj.a, null, null));
            obj.c = h2f.B0(h2f.T0(obj.a, true));
            if (obj.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(obj.b);
                sb.append(" ");
                String str2 = obj.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                obj.d = sb.toString().toLowerCase();
                arrayList.add(obj);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            final Collator collator = Collator.getInstance(Locale.getDefault());
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(Object obj2, Object obj3) {
                    int compare;
                    compare = collator.compare(((p3f) obj2).b, ((p3f) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new v10((byte) 16)));
        return arrayList;
    }

    public static ArrayList q(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Y;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(fj6.D0().B.f);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(zn9.k0());
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                            String locale = inputMethodSubtype.getLocale();
                            if (locale != null && locale.contains("_")) {
                                locale = locale.split("_")[0];
                            }
                            if (h2f.H0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                ug4.g(e4, true);
            }
            Y = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    ?? obj = new Object();
                    obj.a = str2;
                    if ("no".equals(str2)) {
                        obj.a = "nb";
                    }
                    obj.b = h2f.B0(h2f.H0(obj.a, null, null));
                    obj.c = h2f.B0(h2f.T0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean A(String str) {
        if (!getUserConfig().p() && !LocalTranslate.g()) {
            try {
                return TextUtils.equals(fj6.D0().B.f, str);
            } catch (Exception unused) {
                return false;
            }
        }
        return zn9.k0().contains(str);
    }

    public final boolean D(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        dxb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        l2d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    public final boolean E(defpackage.dc7 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x3f.E(dc7):boolean");
    }

    public final boolean F(long j) {
        if (z(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void G(dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(dc7.E0(dc7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(dc7.E0(dc7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(dc7Var.j1()), dc7Var);
    }

    public final void K() {
        d();
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        hashMap.clear();
        LongSparseArray longSparseArray = this.a;
        for (int size2 = longSparseArray.size() - 1; size2 >= 0; size2--) {
            long keyAt = longSparseArray.keyAt(size2);
            if (((Boolean) longSparseArray.valueAt(size2)).booleanValue()) {
                ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(keyAt), Boolean.valueOf(F(keyAt)));
            }
        }
    }

    public final void L(dc7 dc7Var, String str, j3f j3fVar) {
        x3f x3fVar;
        Throwable th;
        r3f r3fVar;
        int i;
        if (dc7Var != null && dc7Var.j1() >= 0) {
            long E0 = dc7.E0(dc7Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.Q.get(Long.valueOf(E0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.Q;
                                Long valueOf = Long.valueOf(E0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                x3fVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            r3fVar = new r3f();
                            arrayList.add(r3fVar);
                        } else {
                            r3fVar = (r3f) arrayList.get(arrayList.size() - 1);
                        }
                        if (r3fVar.b.contains(Integer.valueOf(dc7Var.j1()))) {
                            return;
                        }
                        TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
                        if (!(r1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        u3f a = u3f.a((TLRPC.TL_messageMediaPoll) r1);
                        u3f u3fVar = dc7Var.k.translatedPoll;
                        try {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a.a;
                            if (tL_textWithEntities != null) {
                                i = tL_textWithEntities.text.length();
                            } else {
                                i = 0;
                            }
                            for (int i2 = 0; i2 < a.b.size(); i2++) {
                                i += ((TLRPC.PollAnswer) a.b.get(i2)).text.text.length();
                            }
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = a.c;
                            if (tL_textWithEntities2 != null) {
                                i += tL_textWithEntities2.text.length();
                            }
                            if (r3fVar.g + i >= 25000 || r3fVar.b.size() + 1 >= 20) {
                                nm.r(r3fVar.a);
                                nm.h3(r3fVar.a);
                                r3fVar = new r3f();
                                arrayList.add(r3fVar);
                            }
                            l3a l3aVar = r3fVar.a;
                            if (l3aVar != null) {
                                nm.r(l3aVar);
                            }
                            this.H.add(Integer.valueOf(dc7Var.j1()));
                            r3fVar.b.add(Integer.valueOf(dc7Var.j1()));
                            ug4.b("pending translation +" + dc7Var.j1() + " poll message");
                            r3fVar.c.add(new Pair(a, u3fVar));
                            r3fVar.d.add(j3fVar);
                            r3fVar.e = str;
                            r3fVar.g = r3fVar.g + i;
                            r3f r3fVar2 = r3fVar;
                            l3a l3aVar2 = new l3a(this, E0, r3fVar2, (byte) 16);
                            r3fVar2.a = l3aVar2;
                            nm.i3(l3aVar2, r3fVar2.f);
                            r3fVar2.f /= 2;
                        } catch (Throwable th3) {
                            x3fVar = this;
                            th = th3;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    x3fVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void M(dc7 dc7Var, String str, ubf ubfVar) {
        int i;
        Long valueOf = Long.valueOf(dc7.E0(dc7Var.k));
        Integer valueOf2 = Integer.valueOf(dc7Var.j1());
        if (str != null) {
            i = 1;
        } else {
            i = 0;
        }
        int hash = Objects.hash(valueOf, valueOf2, Integer.valueOf(i));
        Integer valueOf3 = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf3)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(this.currentAccount).n1(dc7.E0(dc7Var.k));
        tLMethod.id = dc7Var.j1();
        if (str != null) {
            tLMethod.to_lang = J(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new lc((byte) 0), new ap1(this, hash, ubfVar, (byte) 4));
    }

    public final void N(dc7 dc7Var, String str, l3f l3fVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        t3f t3fVar;
        String str2;
        if (dc7Var != null && dc7Var.k != null && dc7Var.j1() >= 0) {
            TLRPC.Message message = dc7Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long E0 = dc7.E0(message);
            if (z) {
                hashMap = this.K;
                hashSet = this.I;
            } else {
                hashMap = this.J;
                hashSet = this.H;
            }
            HashMap hashMap2 = hashMap;
            HashSet hashSet2 = hashSet;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = dc7Var.k;
            if (z) {
                String str3 = message2.voiceTranscription;
                tL_textWithEntities.text = str3;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
            } else {
                tL_textWithEntities.text = message2.message;
                tL_textWithEntities.entities = message2.entities;
            }
            synchronized (this) {
                ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
                if (arrayList == null) {
                    Long valueOf = Long.valueOf(E0);
                    ArrayList arrayList2 = new ArrayList();
                    hashMap2.put(valueOf, arrayList2);
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    t3fVar = new t3f();
                    arrayList.add(t3fVar);
                } else {
                    t3fVar = (t3f) arrayList.get(arrayList.size() - 1);
                }
                if (t3fVar.b.contains(Integer.valueOf(dc7Var.j1()))) {
                    return;
                }
                TLRPC.Message message3 = dc7Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = dc7Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = dc7Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (t3fVar.g + i >= 25000 || t3fVar.b.size() + 1 >= 20) {
                    nm.r(t3fVar.a);
                    nm.h3(t3fVar.a);
                    t3fVar = new t3f();
                    arrayList.add(t3fVar);
                }
                t3f t3fVar2 = t3fVar;
                mu0 mu0Var = t3fVar2.a;
                if (mu0Var != null) {
                    nm.r(mu0Var);
                }
                hashSet2.add(Integer.valueOf(dc7Var.j1()));
                t3fVar2.b.add(Integer.valueOf(dc7Var.j1()));
                ug4.b("pending translation +" + dc7Var.j1() + " message");
                t3fVar2.c.add(tL_textWithEntities);
                t3fVar2.d.add(l3fVar);
                t3fVar2.e = str;
                t3fVar2.g += i;
                mu0 mu0Var2 = new mu0(this, hashMap2, E0, t3fVar2, z, hashSet2, (byte) 11);
                t3fVar2.a = mu0Var2;
                nm.i3(mu0Var2, t3fVar2.f);
                t3fVar2.f /= 2;
            }
        }
    }

    public final void O(dc7 dc7Var, String str, boolean z) {
        boolean z2;
        HashSet hashSet;
        String str2;
        o3f o3fVar;
        boolean z3;
        String str3;
        String str4;
        String str5;
        boolean z4;
        String str6;
        n3f n3fVar;
        String str7;
        int i;
        int intValue;
        int i2;
        int i3;
        Float valueOf = Float.valueOf(1.0f);
        if (dc7Var != null && dc7Var.k != null && dc7Var.j1() >= 0) {
            String I = I(dc7Var);
            HashMap hashMap = this.M;
            if (!hashMap.containsKey(I)) {
                TLRPC.Message message = dc7Var.k;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long E0 = dc7.E0(message);
                int j1 = dc7Var.j1();
                if (z2) {
                    hashSet = this.I;
                } else {
                    hashSet = this.H;
                }
                HashSet hashSet2 = hashSet;
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                TLRPC.Message message2 = dc7Var.k;
                if (z2) {
                    str2 = message2.voiceTranscription;
                    tL_textWithEntities.text = str2;
                } else {
                    String str8 = message2.message;
                    tL_textWithEntities.text = str8;
                    tL_textWithEntities.entities = message2.entities;
                    str2 = str8;
                }
                if (!TextUtils.isEmpty(str2)) {
                    String i4 = LocalTranslate.i(str);
                    if (i4 == null) {
                        U(E0, false);
                        return;
                    }
                    String d = e66.d(tL_textWithEntities.text, tL_textWithEntities.entities);
                    if (!d.isEmpty()) {
                        Long valueOf2 = Long.valueOf(E0);
                        uw4 uw4Var = this.P;
                        o3f o3fVar2 = (o3f) uw4Var.get(valueOf2);
                        if (o3fVar2 == null) {
                            Long valueOf3 = Long.valueOf(E0);
                            o3fVar = new o3f();
                            uw4Var.put(valueOf3, o3fVar);
                        } else {
                            o3fVar = o3fVar2;
                        }
                        HashMap hashMap2 = o3fVar.c;
                        HashMap hashMap3 = o3fVar.b;
                        HashMap hashMap4 = o3fVar.a;
                        ArrayList arrayList = new ArrayList(hashMap4.values());
                        int size = arrayList.size();
                        int i5 = 0;
                        boolean z5 = false;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            n3f n3fVar2 = (n3f) obj;
                            ArrayList arrayList2 = arrayList;
                            if (n3fVar2.d) {
                                arrayList = arrayList2;
                            } else {
                                if (n3fVar2.c) {
                                    i2 = size;
                                    i3 = i5;
                                } else {
                                    n3fVar2.c = true;
                                    i2 = size;
                                    i3 = i5;
                                    LocalTranslate.b(new fh7(n3fVar2, o3fVar, (byte) 19), n3fVar2.a);
                                }
                                arrayList = arrayList2;
                                size = i2;
                                i5 = i3;
                                z5 = true;
                            }
                        }
                        if (z5) {
                            if (!hashMap3.containsKey(Integer.valueOf(j1))) {
                                hashMap3.put(Integer.valueOf(j1), new c81(this, E0, dc7Var, z, (byte) 10));
                                return;
                            }
                            return;
                        }
                        int i6 = j1;
                        boolean z6 = z2;
                        int i7 = 0;
                        if (d.codePointCount(0, d.length()) < 16) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        HashMap hashMap5 = new HashMap();
                        Iterator it = hashMap4.values().iterator();
                        int i8 = 0;
                        String str9 = null;
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            n3f n3fVar3 = (n3f) it.next();
                            int i9 = i6;
                            String str10 = n3fVar3.e;
                            if (str10 == null) {
                                i6 = i9;
                                it = it2;
                            } else {
                                Integer num = (Integer) hashMap5.get(str10);
                                if (num == null) {
                                    intValue = 0;
                                } else {
                                    intValue = num.intValue();
                                }
                                int i10 = intValue + 1;
                                String str11 = d;
                                HashMap hashMap6 = hashMap4;
                                hashMap5.put(n3fVar3.e, Integer.valueOf(i10));
                                i7++;
                                if (i10 > i8) {
                                    str9 = n3fVar3.e;
                                    i8 = i10;
                                }
                                i6 = i9;
                                it = it2;
                                d = str11;
                                hashMap4 = hashMap6;
                            }
                        }
                        int i11 = i6;
                        String str12 = d;
                        HashMap hashMap7 = hashMap4;
                        if (i8 >= 5 && i8 >= i7 * 0.8f) {
                            str3 = str9;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            Character.UnicodeScript b = o3f.b(str12);
                            for (n3f n3fVar4 : hashMap7.values()) {
                                if (str3.equals(n3fVar4.e) && n3fVar4.b == b) {
                                    str4 = str3;
                                    break;
                                }
                            }
                        }
                        str4 = null;
                        if ((str4 != null && z3) || !hashMap2.containsKey(Integer.valueOf(i11)) || (((str5 = (String) hashMap2.get(Integer.valueOf(i11))) != null && (str5.equals(i4) || qi6.b(qi6.o(str5, i4)))) || o3fVar.a(str5))) {
                            if (!z6 && ((i = dc7Var.D) == 0 || i == 19)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            boolean[] zArr = new boolean[1];
                            Runnable[] runnableArr = new Runnable[1];
                            xma xmaVar = new xma(this, I, hashSet2, i11, (byte) 18);
                            o3f o3fVar3 = o3fVar;
                            qz6 qz6Var = new qz6(this, I, dc7Var, (byte) 5);
                            hashMap.put(I, new pg(this, zArr, runnableArr, hashSet2, i11, qz6Var, (byte) 14));
                            String str13 = str4;
                            boolean z7 = z3;
                            x2f x2fVar = new x2f(this, zArr, z7, i4, o3fVar3, str13, z6, i11, xmaVar, dc7Var, tL_textWithEntities, str, z, hashSet2, runnableArr, z4, I, qz6Var, E0);
                            if (z6) {
                                str6 = null;
                                n3fVar = null;
                            } else {
                                n3f n3fVar5 = (n3f) hashMap7.get(Integer.valueOf(i11));
                                str6 = dc7Var.k.originalLanguage;
                                n3fVar = n3fVar5;
                            }
                            if (z7 && str13 != null) {
                                x2fVar.a(str13, valueOf);
                            } else if (n3fVar != null && (str7 = n3fVar.e) != null) {
                                dc7Var.k.originalLanguage = str7;
                                x2fVar.a(str7, Float.valueOf(n3fVar.f));
                            } else if (!TextUtils.isEmpty(str6) && !"und".equals(str6)) {
                                x2fVar.a(str6, valueOf);
                            } else {
                                LocalTranslate.b(new mg2(z6, dc7Var, x2fVar), str12);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void P() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.a;
            if (i >= longSparseArray.size()) {
                break;
            }
            try {
                long keyAt = longSparseArray.keyAt(i);
                if (!z) {
                    sb.append(";");
                } else {
                    z = false;
                }
                String str = (String) this.e.get(Long.valueOf(keyAt));
                String str2 = "null";
                if (str == null) {
                    str = "null";
                }
                String o = o(keyAt);
                if (o != null) {
                    str2 = o;
                }
                sb.append(keyAt);
                sb.append("=");
                sb.append(str);
                sb.append(">");
                sb.append(str2);
                if (!((Boolean) longSparseArray.valueAt(i)).booleanValue()) {
                    sb.append("!");
                }
            } catch (Exception unused) {
            }
            i++;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add("" + it.next());
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        mk7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void Q(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_chat_button");
        this.r[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void R(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_button");
        this.s[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void S(long j, String str) {
        x3f x3fVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(o(j), str)) {
            return;
        }
        if (F(j)) {
            x3fVar = this;
            j2 = j;
            str2 = str;
            nm.i3(new og2(x3fVar, j2, str2, (byte) 9), 150L);
        } else {
            x3fVar = this;
            j2 = j;
            str2 = str;
            synchronized (x3fVar) {
                x3fVar.d.put(Long.valueOf(j2), str2);
            }
        }
        x3fVar.e(j2);
        synchronized (x3fVar) {
            LongSparseArray longSparseArray = x3fVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ex7.f(x3fVar.currentAccount).k(ex7.R1, Long.valueOf(j2), bool);
        h2f.P0(str2);
    }

    public final void T(long j, boolean z, boolean z2) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(j);
        tLMethod.disabled = z;
        getConnectionsManager().sendRequest(tLMethod, null);
        dxb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().U1(P0, true);
        }
        l2d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().r2(c2, true);
        }
        synchronized (this) {
            HashSet hashSet = this.h;
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.a.remove(j);
            } else {
                hashSet.remove(Long.valueOf(j));
            }
        }
        P();
        if (!z2) {
            ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
        }
    }

    public final boolean U(long j, boolean z) {
        boolean F = F(j);
        int i = ex7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!F) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ex7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (F) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ex7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                e(j);
            }
            z2 = false;
        }
        P();
        return z2;
    }

    public final void W(dc7 dc7Var, pk8 pk8Var) {
        if (dc7Var != null && dc7Var.k != null) {
            p31 p31Var = new p31(dc7Var);
            String E0 = h2f.E0();
            TLRPC.Message message = dc7Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, E0)) {
                pk8Var.run();
                return;
            }
            HashSet hashSet = this.V;
            if (hashSet.contains(p31Var)) {
                pk8Var.run();
                return;
            }
            hashSet.add(p31Var);
            z6e z6eVar = new z6e();
            z6eVar.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = dc7Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            z6eVar.text.add(tL_textWithEntities);
            z6eVar.to_lang = J(E0);
            getConnectionsManager().sendRequest(z6eVar, new mf7(this, dc7Var, E0, p31Var, pk8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void X(long j) {
        boolean z;
        if (z(j) && x(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                l2d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    z = c2.translations_disabled;
                } else {
                    z = false;
                }
            }
            synchronized (this) {
                HashSet hashSet = this.h;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    this.a.remove(j);
                } else {
                    hashSet.remove(Long.valueOf(j));
                }
            }
            if (contains != z) {
                P();
                ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
            }
        }
    }

    public final void a(dc7 dc7Var, boolean z, TLRPC.TL_textWithEntities tL_textWithEntities, int i, String str, boolean z2, boolean z3) {
        long E0 = dc7.E0(dc7Var.k);
        TLRPC.Message message = dc7Var.k;
        message.translatedToLanguage = str;
        if (z) {
            message.translatedVoiceTranscription = tL_textWithEntities;
        } else {
            message.translatedText = tL_textWithEntities;
            message.translatedUntranslatedStart = i;
        }
        message.translatedPoll = null;
        if (z2) {
            G(dc7Var);
        }
        if (z3) {
            getMessagesStorage().e2(E0, dc7Var.k);
        }
        ex7.f(this.currentAccount).k(ex7.O1, dc7Var);
        ArrayList arrayList = (ArrayList) this.n.X.f(E0);
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dc7 dc7Var2 = (dc7) arrayList.get(i2);
                if (dc7Var2 != null && dc7Var2.j1() == dc7Var.j1() && dc7Var2 != dc7Var) {
                    if (i < 0) {
                        TLRPC.Message message2 = dc7Var2.k;
                        message2.translatedToLanguage = str;
                        if (z) {
                            message2.translatedVoiceTranscription = tL_textWithEntities;
                        } else {
                            message2.translatedText = tL_textWithEntities;
                            message2.translatedUntranslatedStart = -1;
                        }
                        message2.translatedPoll = null;
                        if (dc7Var2.w6(false)) {
                            ex7.f(this.currentAccount).k(2, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean b(TLRPC.Message message) {
        boolean z;
        int i;
        boolean z2;
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                q3f q3fVar = (q3f) this.w.get(dc7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(dc7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                if (q3fVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                if (q3fVar == null) {
                    i = 0;
                } else {
                    i = q3fVar.a;
                }
                sb.append(i);
                sb.append(" has=");
                if (message.translatedText != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(o(dc7.E0(message)));
                sb.append(" translating=");
                sb.append(F(dc7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (q3fVar != null && q3fVar.a == message.edit_date && ((message.translatedText == null || !q3fVar.c.equals(message.translatedToLanguage)) && q3fVar.c.equals(o(dc7.E0(message))))) {
                    message.translatedText = q3fVar.d;
                    message.translatedToLanguage = q3fVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = q3fVar.b;
                    }
                    getMessagesStorage().e2(dc7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(defpackage.dc7 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x3f.c(dc7, java.lang.String):boolean");
    }

    public final void d() {
        ArrayList arrayList = new ArrayList(this.M.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.M.clear();
        synchronized (this) {
            for (ArrayList arrayList2 : this.J.values()) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        t3f t3fVar = (t3f) obj2;
                        nm.r(t3fVar.a);
                        if (t3fVar.h != -1) {
                            getConnectionsManager().cancelRequest(t3fVar.h, true);
                            ArrayList arrayList3 = t3fVar.b;
                            int size3 = arrayList3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                this.H.remove((Integer) obj3);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList4 : this.K.values()) {
                if (arrayList4 != null) {
                    int size4 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        t3f t3fVar2 = (t3f) obj4;
                        nm.r(t3fVar2.a);
                        if (t3fVar2.h != -1) {
                            getConnectionsManager().cancelRequest(t3fVar2.h, true);
                            ArrayList arrayList5 = t3fVar2.b;
                            int size5 = arrayList5.size();
                            int i5 = 0;
                            while (i5 < size5) {
                                Object obj5 = arrayList5.get(i5);
                                i5++;
                                this.I.remove((Integer) obj5);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList6 : this.Q.values()) {
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size6) {
                        Object obj6 = arrayList6.get(i6);
                        i6++;
                        r3f r3fVar = (r3f) obj6;
                        nm.r(r3fVar.a);
                        if (r3fVar.h != -1) {
                            getConnectionsManager().cancelRequest(r3fVar.h, true);
                            ArrayList arrayList7 = r3fVar.b;
                            int size7 = arrayList7.size();
                            int i7 = 0;
                            while (i7 < size7) {
                                Object obj7 = arrayList7.get(i7);
                                i7++;
                                this.H.remove((Integer) obj7);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList8 : this.R.values()) {
                if (arrayList8 != null) {
                    int size8 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size8) {
                        Object obj8 = arrayList8.get(i8);
                        i8++;
                        s3f s3fVar = (s3f) obj8;
                        nm.r(s3fVar.a);
                        if (s3fVar.f != -1) {
                            getConnectionsManager().cancelRequest(s3fVar.f, true);
                            ArrayList arrayList9 = s3fVar.b;
                            int size9 = arrayList9.size();
                            int i9 = 0;
                            while (i9 < size9) {
                                Object obj9 = arrayList9.get(i9);
                                i9++;
                                this.H.remove((Integer) obj9);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(long j) {
        Runnable runnable;
        String str = j + "_";
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.startsWith(str) && (runnable = (Runnable) hashMap.remove(str2)) != null) {
                runnable.run();
            }
        }
        synchronized (this) {
            ArrayList arrayList2 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    t3f t3fVar = (t3f) obj2;
                    nm.r(t3fVar.a);
                    if (t3fVar.h != -1) {
                        getConnectionsManager().cancelRequest(t3fVar.h, true);
                        ArrayList arrayList3 = t3fVar.b;
                        int size3 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList3.get(i3);
                            i3++;
                            this.H.remove((Integer) obj3);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList4 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList4 != null) {
                int size4 = arrayList4.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    t3f t3fVar2 = (t3f) obj4;
                    nm.r(t3fVar2.a);
                    if (t3fVar2.h != -1) {
                        getConnectionsManager().cancelRequest(t3fVar2.h, true);
                        ArrayList arrayList5 = t3fVar2.b;
                        int size5 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            this.I.remove((Integer) obj5);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList6 = (ArrayList) this.Q.get(Long.valueOf(j));
            if (arrayList6 != null) {
                int size6 = arrayList6.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    r3f r3fVar = (r3f) obj6;
                    nm.r(r3fVar.a);
                    if (r3fVar.h != -1) {
                        getConnectionsManager().cancelRequest(r3fVar.h, true);
                        ArrayList arrayList7 = r3fVar.b;
                        int size7 = arrayList7.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList7.get(i7);
                            i7++;
                            this.H.remove((Integer) obj7);
                        }
                    }
                }
                this.Q.remove(Long.valueOf(j));
            }
            ArrayList arrayList8 = (ArrayList) this.R.get(Long.valueOf(j));
            if (arrayList8 != null) {
                int size8 = arrayList8.size();
                int i8 = 0;
                while (i8 < size8) {
                    Object obj8 = arrayList8.get(i8);
                    i8++;
                    s3f s3fVar = (s3f) obj8;
                    nm.r(s3fVar.a);
                    if (s3fVar.f != -1) {
                        getConnectionsManager().cancelRequest(s3fVar.f, true);
                        ArrayList arrayList9 = s3fVar.b;
                        int size9 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size9) {
                            Object obj9 = arrayList9.get(i9);
                            i9++;
                            this.H.remove((Integer) obj9);
                        }
                    }
                }
                this.R.remove(Long.valueOf(j));
            }
        }
    }

    public final void f(long j) {
        if (z(j)) {
            g(j);
        }
    }

    public final void g(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.b(new e3f(this, j, (byte) 1));
    }

    public final void h(dc7 dc7Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            long E0 = dc7.E0(message);
            Long valueOf = Long.valueOf(E0);
            HashMap hashMap = this.c;
            w3f w3fVar = (w3f) hashMap.get(valueOf);
            if (w3fVar == null) {
                Long valueOf2 = Long.valueOf(E0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                w3fVar = obj;
            }
            HashSet hashSet2 = w3fVar.c;
            HashSet hashSet3 = w3fVar.a;
            HashSet hashSet4 = w3fVar.b;
            boolean z2 = true;
            if (C(dc7Var) && ((str2 = dc7Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!C(dc7Var) || (str = dc7Var.k.originalLanguage) == null || "und".equals(str) || A(dc7Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(dc7Var.j1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(dc7Var.j1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(E0), dc7Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean u = u(E0);
            if (u) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (u) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (u) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(E0));
                    hashMap.remove(Long.valueOf(E0));
                    nm.i3(new e3f(this, E0, (byte) 0), 450L);
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && A(str)) {
                    e(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            P();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                ex7.f(this.currentAccount).k(ex7.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void j(defpackage.dc7 r15, boolean r16, final boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x3f.j(dc7, boolean, boolean):void");
    }

    public final void k() {
        d();
        mk7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.P.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void m(dc7 dc7Var, wq2 wq2Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            Pattern pattern = e66.a;
            if (!TextUtils.isEmpty(message.message)) {
                if (!TextUtils.isEmpty(dc7Var.k.originalLanguage)) {
                    wq2Var.a(dc7Var.k.originalLanguage);
                    return;
                }
                p31 p31Var = new p31(dc7Var);
                HashSet hashSet = this.U;
                if (!hashSet.contains(p31Var)) {
                    hashSet.add(p31Var);
                    e66.b(dc7Var.k.message, new y2f(this, dc7Var, p31Var, wq2Var), new y2f(this, dc7Var, p31Var, wq2Var), false);
                }
            }
        }
    }

    public final void n(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem != null && storyItem.detectedLng == null && (str = storyItem.caption) != null && str.length() != 0) {
            Pattern pattern = e66.a;
            ?? obj = new Object();
            HashSet hashSet = this.S;
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                e66.b(storyItem.caption, new h3f(this, storyItem, obj), new h3f(this, storyItem, obj), false);
            }
        }
    }

    public final String o(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = h2f.E0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = l();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final boolean r(long j) {
        bxb O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (this.x.contains(Long.valueOf(j))) {
            mk7 messagesController = getMessagesController();
            if (messagesController.getUserConfig().p() || messagesController.r4.w0.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean s(long j) {
        if (!LocalTranslate.g() && !r(j)) {
            return false;
        }
        return true;
    }

    public final void t(dc7 dc7Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            long E0 = dc7.E0(message);
            if (!z(E0)) {
                return;
            }
            TLRPC.Message message2 = dc7Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().e2(E0, dc7Var.k);
            nm.h3(new og2(this, dc7Var, E0, (byte) 8));
        }
    }

    public final boolean u(long j) {
        bxb O0;
        if (!x(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || !O0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        if ("disabled".equals((String) getMessagesController().r4.c3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean[] boolArr = this.r;
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_chat_button"), true));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean w() {
        Boolean[] boolArr = this.s;
        boolean z = false;
        if ("disabled".equals((String) getMessagesController().r4.b3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            if (g || mk7.g1().getBoolean("translate_button", false)) {
                z = true;
            }
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_button"), z));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean x(long j) {
        if (this.b.contains(Long.valueOf(j)) && z(j) && !gj3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        if (v()) {
            if (t9f.h(this.currentAccount).p() || LocalTranslate.g()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean z(long j) {
        if (!v()) {
            return false;
        }
        return s(j);
    }
}
