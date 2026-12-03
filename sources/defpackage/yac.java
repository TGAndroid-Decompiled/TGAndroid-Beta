package defpackage;

import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import j$.util.Comparator$CC;
import j$.util.Objects;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
public final class yac extends og0 {
    public static final List N = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List O = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet P = null;
    public final HashMap E;
    public final HashMap F;
    public final HashSet G;
    public final HashMap H;
    public final HashMap I;
    public final HashSet J;
    public final HashSet K;
    public final HashSet L;
    public final HashSet M;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final yg7 n;
    public Boolean r;
    public Boolean s;
    public final ArrayList w;
    public final HashSet x;
    public final HashSet y;

    public yac(yg7 yg7Var) {
        super(yg7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new ArrayList();
        this.x = new HashSet();
        this.y = new HashSet();
        this.E = new HashMap();
        this.F = new HashMap();
        this.G = new HashSet();
        this.H = new HashMap();
        this.I = new HashMap();
        this.J = new HashSet();
        this.K = new HashSet();
        this.L = new HashSet();
        this.M = new HashSet();
        this.n = yg7Var;
        ol.e3(new cyb(this, (byte) 9), 150L);
    }

    public static String D(String str) {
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

    public static String i() {
        String str = of6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList m() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = O;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = o9c.z0(o9c.E0(obj.a, null, null));
            obj.c = o9c.z0(o9c.M0(obj.a, true));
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
                    compare = collator.compare(((rac) obj2).b, ((rac) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new w00((byte) 16)));
        return arrayList;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = P;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(of6.D0().B.f);
            } catch (Exception e) {
                ue4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(oj9.c0());
            } catch (Exception e3) {
                ue4.g(e3, true);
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
                            if (o9c.E0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                ue4.g(e4, true);
            }
            P = linkedHashSet2;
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
                    obj.b = o9c.z0(o9c.E0(obj.a, null, null));
                    obj.c = o9c.z0(o9c.M0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean w(s87 s87Var) {
        TLRPC.Message message;
        if (s87Var != null && (message = s87Var.k) != null && message.summary_from_language != null && !s87Var.O3() && !s87Var.G0 && !s87Var.q4()) {
            int i = s87Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(s87Var.k.message) && s87Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean x(s87 s87Var) {
        if (s87Var != null && s87Var.k != null && !s87Var.O3() && !s87Var.G0 && !s87Var.q4() && !(s87.m1(s87Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = s87Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(s87Var.k.message) && !(s87.m1(s87Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = s87Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !s87Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean A(long j) {
        if (u(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(s87 s87Var) {
        if (s87Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(s87.B0(s87Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(s87.B0(s87Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(s87Var.e1()), s87Var);
    }

    public final void E(s87 s87Var, String str, oac oacVar) {
        yac yacVar;
        Throwable th;
        sac sacVar;
        int i;
        if (s87Var != null && s87Var.e1() >= 0) {
            long B0 = s87.B0(s87Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.H.get(Long.valueOf(B0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.H;
                                Long valueOf = Long.valueOf(B0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                yacVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            sacVar = new sac();
                            arrayList.add(sacVar);
                        } else {
                            sacVar = (sac) arrayList.get(arrayList.size() - 1);
                        }
                        if (sacVar.b.contains(Integer.valueOf(s87Var.e1()))) {
                            return;
                        }
                        TLRPC.MessageMedia m1 = s87.m1(s87Var);
                        if (!(m1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        vac a = vac.a((TLRPC.TL_messageMediaPoll) m1);
                        vac vacVar = s87Var.k.translatedPoll;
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
                            if (sacVar.g + i >= 25000 || sacVar.b.size() + 1 >= 20) {
                                ol.r(sacVar.a);
                                ol.d3(sacVar.a);
                                sacVar = new sac();
                                arrayList.add(sacVar);
                            }
                            dbb dbbVar = sacVar.a;
                            if (dbbVar != null) {
                                ol.r(dbbVar);
                            }
                            this.x.add(Integer.valueOf(s87Var.e1()));
                            sacVar.b.add(Integer.valueOf(s87Var.e1()));
                            ue4.b("pending translation +" + s87Var.e1() + " poll message");
                            sacVar.c.add(new Pair(a, vacVar));
                            sacVar.d.add(oacVar);
                            sacVar.e = str;
                            sacVar.g = sacVar.g + i;
                            sac sacVar2 = sacVar;
                            dbb dbbVar2 = new dbb(this, B0, sacVar2, (byte) 10);
                            sacVar2.a = dbbVar2;
                            ol.e3(dbbVar2, sacVar2.f);
                            sacVar2.f /= 2;
                        } catch (Throwable th3) {
                            yacVar = this;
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
                    yacVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void F(s87 s87Var, String str, pic picVar) {
        int i;
        Long valueOf = Long.valueOf(s87.B0(s87Var.k));
        Integer valueOf2 = Integer.valueOf(s87Var.e1());
        if (str != null) {
            i = 1;
        } else {
            i = 0;
        }
        int hash = Objects.hash(valueOf, valueOf2, Integer.valueOf(i));
        Integer valueOf3 = Integer.valueOf(hash);
        HashSet hashSet = this.G;
        if (hashSet.contains(valueOf3)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = yg7.s1(this.currentAccount).j1(s87.B0(s87Var.k));
        tL_messages_summarizeText.id = s87Var.e1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = D(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new pc((byte) 0), new qo1(this, hash, picVar, (byte) 4));
    }

    public final void G(s87 s87Var, String str, qac qacVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        uac uacVar;
        String str2;
        if (s87Var != null && s87Var.k != null && s87Var.e1() >= 0) {
            TLRPC.Message message = s87Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = s87.B0(message);
            if (z) {
                hashMap = this.F;
                hashSet = this.y;
            } else {
                hashMap = this.E;
                hashSet = this.x;
            }
            HashMap hashMap2 = hashMap;
            HashSet hashSet2 = hashSet;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = s87Var.k;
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
                ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(B0));
                if (arrayList == null) {
                    Long valueOf = Long.valueOf(B0);
                    ArrayList arrayList2 = new ArrayList();
                    hashMap2.put(valueOf, arrayList2);
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    uacVar = new uac();
                    arrayList.add(uacVar);
                } else {
                    uacVar = (uac) arrayList.get(arrayList.size() - 1);
                }
                if (uacVar.b.contains(Integer.valueOf(s87Var.e1()))) {
                    return;
                }
                TLRPC.Message message3 = s87Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = s87Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = s87Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (uacVar.g + i >= 25000 || uacVar.b.size() + 1 >= 20) {
                    ol.r(uacVar.a);
                    ol.d3(uacVar.a);
                    uacVar = new uac();
                    arrayList.add(uacVar);
                }
                uac uacVar2 = uacVar;
                st0 st0Var = uacVar2.a;
                if (st0Var != null) {
                    ol.r(st0Var);
                }
                hashSet2.add(Integer.valueOf(s87Var.e1()));
                uacVar2.b.add(Integer.valueOf(s87Var.e1()));
                ue4.b("pending translation +" + s87Var.e1() + " message");
                uacVar2.c.add(tL_textWithEntities);
                uacVar2.d.add(qacVar);
                uacVar2.e = str;
                uacVar2.g += i;
                st0 st0Var2 = new st0(this, hashMap2, B0, uacVar2, z, hashSet2, (byte) 11);
                uacVar2.a = st0Var2;
                ol.e3(st0Var2, uacVar2.f);
                uacVar2.f /= 2;
            }
        }
    }

    public final void H() {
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
                String l = l(keyAt);
                if (l != null) {
                    str2 = l;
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
                ue4.g(e, true);
            }
        }
        yg7.s1(this.currentAccount).Y3.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void I(long j, String str) {
        yac yacVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(l(j), str)) {
            return;
        }
        if (A(j)) {
            yacVar = this;
            j2 = j;
            str2 = str;
            ol.e3(new kg2(yacVar, j2, str2, (byte) 9), 150L);
        } else {
            yacVar = this;
            j2 = j;
            str2 = str;
            synchronized (yacVar) {
                yacVar.d.put(Long.valueOf(j2), str2);
            }
        }
        yacVar.b(j2);
        synchronized (yacVar) {
            LongSparseArray longSparseArray = yacVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ds7.f(yacVar.currentAccount).k(ds7.P1, Long.valueOf(j2), bool);
        o9c.J0(str2);
    }

    public final void J(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().P1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().l2(Y1, true);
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
        H();
        if (!z2) {
            ds7.f(this.currentAccount).k(ds7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
        }
    }

    public final boolean K(long j, boolean z) {
        boolean A = A(j);
        int i = ds7.P1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!A) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ds7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (A) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ds7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                b(j);
            }
            z2 = false;
        }
        H();
        return z2;
    }

    public final void L(s87 s87Var, of8 of8Var) {
        if (s87Var != null && s87Var.k != null) {
            t21 t21Var = new t21(s87Var);
            String B0 = o9c.B0();
            TLRPC.Message message = s87Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, B0)) {
                of8Var.run();
                return;
            }
            HashSet hashSet = this.M;
            if (hashSet.contains(t21Var)) {
                of8Var.run();
                return;
            }
            hashSet.add(t21Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = s87Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = D(B0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new xd7(this, s87Var, B0, t21Var, of8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void M(long j) {
        boolean z;
        if (u(j) && s(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                z = N0.translations_disabled;
            } else {
                TLRPC.UserFull Y1 = getMessagesController().Y1(j);
                if (Y1 != null) {
                    z = Y1.translations_disabled;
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
                H();
                ds7.f(this.currentAccount).k(ds7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
            }
        }
    }

    public final boolean a(defpackage.s87 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yac.a(s87, java.lang.String):boolean");
    }

    public final void b(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.E.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uac uacVar = (uac) obj;
                    ol.r(uacVar.a);
                    if (uacVar.h != -1) {
                        getConnectionsManager().cancelRequest(uacVar.h, true);
                        ArrayList arrayList2 = uacVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.x.remove((Integer) obj2);
                        }
                    }
                }
                this.E.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.F.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    uac uacVar2 = (uac) obj3;
                    ol.r(uacVar2.a);
                    if (uacVar2.h != -1) {
                        getConnectionsManager().cancelRequest(uacVar2.h, true);
                        ArrayList arrayList4 = uacVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.y.remove((Integer) obj4);
                        }
                    }
                }
                this.F.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.H.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    sac sacVar = (sac) obj5;
                    ol.r(sacVar.a);
                    if (sacVar.h != -1) {
                        getConnectionsManager().cancelRequest(sacVar.h, true);
                        ArrayList arrayList6 = sacVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.x.remove((Integer) obj6);
                        }
                    }
                }
                this.H.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    tac tacVar = (tac) obj7;
                    ol.r(tacVar.a);
                    if (tacVar.f != -1) {
                        getConnectionsManager().cancelRequest(tacVar.f, true);
                        ArrayList arrayList8 = tacVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.x.remove((Integer) obj8);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
        }
    }

    public final void c(long j) {
        if (u(j)) {
            d(j);
        }
    }

    public final void d(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.c(new iac(this, j, (byte) 1));
    }

    public final void e(s87 s87Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (s87Var != null && (message = s87Var.k) != null) {
            long B0 = s87.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            xac xacVar = (xac) hashMap.get(valueOf);
            if (xacVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                xacVar = obj;
            }
            HashSet hashSet2 = xacVar.c;
            HashSet hashSet3 = xacVar.a;
            HashSet hashSet4 = xacVar.b;
            boolean z2 = true;
            if (x(s87Var) && ((str2 = s87Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!x(s87Var) || (str = s87Var.k.originalLanguage) == null || "und".equals(str) || v(s87Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(s87Var.e1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(s87Var.e1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), s87Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean p = p(B0);
            if (p) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (p) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (p) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(B0));
                    hashMap.remove(Long.valueOf(B0));
                    ol.e3(new iac(this, B0, (byte) 0), 450L);
                }
            }
        }
    }

    public final void f() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && v(str)) {
                    b(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            H();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                ds7.f(this.currentAccount).k(ds7.P1, l2, Boolean.FALSE);
            }
        }
    }

    public final void g(s87 s87Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final s87 s87Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        vac vacVar;
        tac tacVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        vac vacVar2;
        s87 s87Var3;
        if (s87Var != null && (message = s87Var.k) != null) {
            final long B0 = s87.B0(message);
            s87 s87Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = s87Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !A(s87.B0(message2))) {
                    nac nacVar = new nac(this, s87Var, B0, (byte) 0);
                    B0 = B0;
                    F(s87Var, null, nacVar);
                }
            }
            if (u(B0)) {
                if (!z2 && (s87Var3 = s87Var.C) != null) {
                    g(s87Var3, z, true);
                }
                if (x(s87Var)) {
                    if (!A(B0)) {
                        TLRPC.Message message3 = s87Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = s87Var.k.message;
                            } else if (s87Var.D == 36 && !TextUtils.isEmpty(s87Var.v)) {
                                str = s87Var.v.toString();
                            }
                        }
                        if (x(s87Var) && s87Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = s87Var.k;
                            if (message4.originalLanguage != null) {
                                e(s87Var);
                                return;
                            }
                            long B02 = s87.B0(message4);
                            int hash = Objects.hash(Long.valueOf(s87.B0(s87Var.k)), Integer.valueOf(s87Var.e1()));
                            if (!s(B02) && !this.w.contains(Integer.valueOf(hash))) {
                                this.w.add(Integer.valueOf(hash));
                                Utilities.d.c(new fac(this, str, s87Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!y(B0)) {
                        String l = l(B0);
                        if (!z2 && s87Var.D != 36) {
                            TLRPC.Message message5 = s87Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((vacVar2 = message5.translatedPoll) != null && !vac.b(s87Var, vacVar2)) || !l.equals(s87Var.k.translatedToLanguage))) {
                                int e1 = s87Var.e1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    s87Var4 = (s87) hashMap.get(Integer.valueOf(e1));
                                }
                                if (s87Var4 != null) {
                                    TLRPC.Message message6 = s87Var.k;
                                    TLRPC.Message message7 = s87Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    s87Var2 = s87Var4;
                                    if (!z && A(B0)) {
                                        int i = s87Var2.D;
                                        TLRPC.Message message8 = s87Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !l.equals(message8.translatedToLanguage)) {
                                                ds7.f(this.currentAccount).k(ds7.N1, s87Var2);
                                                kic kicVar = new kic(this) {
                                                    public final yac b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        s87 s87Var5 = s87Var2;
                                                        yac yacVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (s87Var5.e1() != num.intValue()) {
                                                                    ue4.d("wtf, asked to translate " + s87Var5.e1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = s87Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    yacVar.B(s87Var5);
                                                                }
                                                                yacVar.getMessagesStorage().Z1(j, s87Var5.k);
                                                                ds7.f(yacVar.currentAccount).k(129, s87Var5);
                                                                ArrayList arrayList = (ArrayList) yacVar.n.S.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        s87 s87Var6 = (s87) arrayList.get(i2);
                                                                        if (s87Var6 != null && s87Var6.e1() == s87Var5.e1()) {
                                                                            TLRPC.Message message10 = s87Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (s87Var6.g6(false)) {
                                                                                ds7.f(yacVar.currentAccount).k(2, 0);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                            default:
                                                                Integer num2 = (Integer) obj;
                                                                vac vacVar3 = (vac) obj2;
                                                                String str3 = (String) obj3;
                                                                if (s87Var5.e1() != num2.intValue()) {
                                                                    ue4.d("wtf, asked to translate " + s87Var5.e1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = s87Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = vacVar3;
                                                                if (z3) {
                                                                    yacVar.B(s87Var5);
                                                                }
                                                                yacVar.getMessagesStorage().Z1(j, s87Var5.k);
                                                                ds7.f(yacVar.currentAccount).k(129, s87Var5);
                                                                ArrayList arrayList2 = (ArrayList) yacVar.n.S.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        s87 s87Var7 = (s87) arrayList2.get(i3);
                                                                        if (s87Var7 != null && s87Var7.e1() == s87Var5.e1()) {
                                                                            TLRPC.Message message12 = s87Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = vacVar3;
                                                                            if (s87Var7.g6(false)) {
                                                                                ds7.f(yacVar.currentAccount).k(2, 0);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                };
                                                if (s87Var2.k != null && s87Var2.e1() >= 0) {
                                                    TLRPC.Message message9 = s87Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = s87.B0(message9);
                                                        synchronized (this) {
                                                            ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(B03));
                                                            if (arrayList == null) {
                                                                HashMap hashMap2 = this.I;
                                                                Long valueOf = Long.valueOf(B03);
                                                                ArrayList arrayList2 = new ArrayList();
                                                                hashMap2.put(valueOf, arrayList2);
                                                                arrayList = arrayList2;
                                                            }
                                                            if (arrayList.isEmpty()) {
                                                                tacVar = new tac();
                                                                arrayList.add(tacVar);
                                                            } else {
                                                                tacVar = (tac) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (tacVar.b.contains(Integer.valueOf(s87Var2.e1()))) {
                                                                return;
                                                            }
                                                            if (tacVar.b.size() + 1 >= 20) {
                                                                ol.r(tacVar.a);
                                                                ol.d3(tacVar.a);
                                                                tacVar = new tac();
                                                                arrayList.add(tacVar);
                                                            }
                                                            dbb dbbVar = tacVar.a;
                                                            if (dbbVar != null) {
                                                                ol.r(dbbVar);
                                                            }
                                                            this.x.add(Integer.valueOf(s87Var2.e1()));
                                                            tacVar.b.add(Integer.valueOf(s87Var2.e1()));
                                                            ue4.b("pending translation +" + s87Var2.e1() + " rich message");
                                                            tacVar.c.add(kicVar);
                                                            tacVar.d = l;
                                                            tac tacVar2 = tacVar;
                                                            dbb dbbVar2 = new dbb(this, B03, tacVar2, (byte) 9);
                                                            tacVar2.a = dbbVar2;
                                                            ol.e3(dbbVar2, tacVar2.e);
                                                            tacVar2.e /= 2;
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        } else if (message8.summarizedOpen) {
                                            if (message8.translatedSummaryText == null || !l.equals(message8.translatedSummaryLanguage)) {
                                                F(s87Var2, l, new pac(this, s87Var2, l, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((vacVar = message8.translatedPoll) != null && !vac.b(s87Var2, vacVar)) || !l.equals(s87Var2.k.translatedToLanguage))) {
                                                ds7.f(this.currentAccount).k(ds7.N1, s87Var2);
                                                if (s87.m1(s87Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    E(s87Var2, l, new kic(this) {
                                                        public final yac b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            s87 s87Var5 = s87Var2;
                                                            yac yacVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (s87Var5.e1() != num.intValue()) {
                                                                        ue4.d("wtf, asked to translate " + s87Var5.e1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = s87Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        yacVar.B(s87Var5);
                                                                    }
                                                                    yacVar.getMessagesStorage().Z1(j, s87Var5.k);
                                                                    ds7.f(yacVar.currentAccount).k(129, s87Var5);
                                                                    ArrayList arrayList3 = (ArrayList) yacVar.n.S.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            s87 s87Var6 = (s87) arrayList3.get(i2);
                                                                            if (s87Var6 != null && s87Var6.e1() == s87Var5.e1()) {
                                                                                TLRPC.Message message10 = s87Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (s87Var6.g6(false)) {
                                                                                    ds7.f(yacVar.currentAccount).k(2, 0);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                default:
                                                                    Integer num2 = (Integer) obj;
                                                                    vac vacVar3 = (vac) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (s87Var5.e1() != num2.intValue()) {
                                                                        ue4.d("wtf, asked to translate " + s87Var5.e1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = s87Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = vacVar3;
                                                                    if (z3) {
                                                                        yacVar.B(s87Var5);
                                                                    }
                                                                    yacVar.getMessagesStorage().Z1(j, s87Var5.k);
                                                                    ds7.f(yacVar.currentAccount).k(129, s87Var5);
                                                                    ArrayList arrayList22 = (ArrayList) yacVar.n.S.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            s87 s87Var7 = (s87) arrayList22.get(i3);
                                                                            if (s87Var7 != null && s87Var7.e1() == s87Var5.e1()) {
                                                                                TLRPC.Message message12 = s87Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = vacVar3;
                                                                                if (s87Var7.g6(false)) {
                                                                                    ds7.f(yacVar.currentAccount).k(2, 0);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                } else {
                                                    G(s87Var2, l, new mic() {
                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                            Boolean bool = (Boolean) obj;
                                                            Integer num = (Integer) obj2;
                                                            TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                            String str2 = (String) obj4;
                                                            s87 s87Var5 = s87Var2;
                                                            if (s87Var5.e1() != num.intValue()) {
                                                                ue4.d("wtf, asked to translate " + s87Var5.e1() + " but got " + num + "!");
                                                            }
                                                            s87Var5.k.translatedToLanguage = str2;
                                                            boolean booleanValue = bool.booleanValue();
                                                            TLRPC.Message message10 = s87Var5.k;
                                                            if (booleanValue) {
                                                                message10.translatedVoiceTranscription = tL_textWithEntities3;
                                                            } else {
                                                                message10.translatedText = tL_textWithEntities3;
                                                            }
                                                            message10.translatedPoll = null;
                                                            yac yacVar = yac.this;
                                                            if (z2) {
                                                                yacVar.B(s87Var5);
                                                            }
                                                            oj7 messagesStorage = yacVar.getMessagesStorage();
                                                            TLRPC.Message message11 = s87Var5.k;
                                                            long j = B0;
                                                            messagesStorage.Z1(j, message11);
                                                            ds7.f(yacVar.currentAccount).k(ds7.M1, s87Var5);
                                                            ArrayList arrayList3 = (ArrayList) yacVar.n.S.f(j);
                                                            if (arrayList3 != null) {
                                                                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                    s87 s87Var6 = (s87) arrayList3.get(i2);
                                                                    if (s87Var6 != null && s87Var6.e1() == s87Var5.e1()) {
                                                                        s87Var6.k.translatedToLanguage = str2;
                                                                        boolean booleanValue2 = bool.booleanValue();
                                                                        TLRPC.Message message12 = s87Var6.k;
                                                                        if (booleanValue2) {
                                                                            message12.translatedVoiceTranscription = tL_textWithEntities3;
                                                                        } else {
                                                                            message12.translatedText = tL_textWithEntities3;
                                                                        }
                                                                        message12.translatedPoll = null;
                                                                        if (s87Var6.g6(false)) {
                                                                            ds7.f(yacVar.currentAccount).k(2, 0);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (z2) {
                                                B(s87Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        s87Var2 = s87Var;
                        if (!z) {
                        }
                    }
                }
            }
        }
    }

    public final void h() {
        synchronized (this) {
            for (ArrayList arrayList : this.E.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uac uacVar = (uac) obj;
                        ol.r(uacVar.a);
                        if (uacVar.h != -1) {
                            getConnectionsManager().cancelRequest(uacVar.h, true);
                            ArrayList arrayList2 = uacVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.x.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.F.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        uac uacVar2 = (uac) obj3;
                        ol.r(uacVar2.a);
                        if (uacVar2.h != -1) {
                            getConnectionsManager().cancelRequest(uacVar2.h, true);
                            ArrayList arrayList4 = uacVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.y.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.H.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        sac sacVar = (sac) obj5;
                        ol.r(sacVar.a);
                        if (sacVar.h != -1) {
                            getConnectionsManager().cancelRequest(sacVar.h, true);
                            ArrayList arrayList6 = sacVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.x.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.I.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        tac tacVar = (tac) obj7;
                        ol.r(tacVar.a);
                        if (tacVar.f != -1) {
                            getConnectionsManager().cancelRequest(tacVar.f, true);
                            ArrayList arrayList8 = tacVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.x.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        yg7.s1(this.currentAccount).Y3.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.y.clear();
    }

    public final void j(s87 s87Var, pq2 pq2Var) {
        TLRPC.Message message = s87Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(s87Var.k.originalLanguage)) {
                pq2Var.a(s87Var.k.originalLanguage);
                return;
            }
            t21 t21Var = new t21(s87Var);
            HashSet hashSet = this.L;
            if (!hashSet.contains(t21Var)) {
                hashSet.add(t21Var);
                jye.b(s87Var.k.message, new eac(this, s87Var, t21Var, pq2Var), new eac(this, s87Var, t21Var, pq2Var), false);
            }
        }
    }

    public final void k(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem != null && storyItem.detectedLng == null && (str = storyItem.caption) != null && str.length() != 0) {
            ?? obj = new Object();
            HashSet hashSet = this.J;
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                jye.b(storyItem.caption, new mac(this, storyItem, obj), new mac(this, storyItem, obj), false);
            }
        }
    }

    public final String l(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = o9c.B0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = i();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void o(s87 s87Var) {
        TLRPC.Message message = s87Var.k;
        if (message != null) {
            long B0 = s87.B0(message);
            if (!u(B0)) {
                return;
            }
            TLRPC.Message message2 = s87Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().Z1(B0, s87Var.k);
            ol.d3(new kg2(this, s87Var, B0, (byte) 8));
        }
    }

    public final boolean p(long j) {
        TLRPC.Chat M0;
        if (!s(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || !M0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean q() {
        if (!getMessagesController().L2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean r() {
        if (!getMessagesController().M2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_button", yg7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s(long j) {
        if (this.b.contains(Long.valueOf(j)) && u(j) && !uh3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (q() && xgc.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean u(long j) {
        if (!q()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!xgc.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean v(String str) {
        if (getUserConfig().p()) {
            return oj9.c0().contains(str);
        }
        try {
            return TextUtils.equals(of6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean y(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            return N0.translations_disabled;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            return Y1.translations_disabled;
        }
        return false;
    }

    public final boolean z(defpackage.s87 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yac.z(s87):boolean");
    }
}
