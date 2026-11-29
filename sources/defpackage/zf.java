package defpackage;

import android.os.Build;
import android.util.Log;
import j$.util.Objects;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
public final class zf implements RequestDelegate {
    public final byte a;
    public final Object b;

    public zf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator taVar;
        Locale locale;
        Comparator taVar2;
        Locale locale2;
        String str;
        int i;
        byte b = this.a;
        String str2 = null;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                k5 k5Var = (k5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ye7.t1(k5Var.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                hm.c3(new bu6((Object) ((ht) obj), (Object) tL_error, (Object) tLObject, (byte) 9));
                return;
            case 2:
                hm.c3(new bu6((Object) ((de0) obj), (Object) tL_error, (Object) tLObject, (byte) 15));
                return;
            case 3:
                hm.c3(new x30((pk0) obj, tLObject, (byte) 8));
                return;
            case 4:
                j5a j5aVar = (j5a) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_help_countriesList.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i3);
                        String str3 = tL_help_country.name;
                        if (str3 != null) {
                            tL_help_country.default_name = str3;
                        }
                        if (!tL_help_country.hidden && !tL_help_country.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = tL_help_country.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(tL_help_country);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (nd6.D0().y != null) {
                            locale = nd6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        taVar = new ko0(collator, (byte) 0);
                    } else {
                        taVar = new ta((byte) 9);
                    }
                    Collections.sort(arrayList, taVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new lo0(taVar, (byte) 0));
                    }
                    hm.c3(new bu6(j5aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                zf2 zf2Var = (zf2) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList2 = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < tL_help_countriesList2.countries.size(); i4++) {
                        TLRPC.TL_help_country tL_help_country2 = tL_help_countriesList2.countries.get(i4);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str4 = tL_help_country2.name;
                        if (str4 != null) {
                            tL_help_country2.default_name = str4;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = nd6.M0(2131750449, null);
                                tL_help_country2.default_name = M0;
                                tL_help_country2.name = M0;
                            }
                            String upperCase2 = tL_help_country2.default_name.substring(0, 1).toUpperCase();
                            List list3 = (List) hashMap2.get(upperCase2);
                            if (list3 == null) {
                                list3 = new ArrayList();
                                hashMap2.put(upperCase2, list3);
                                arrayList2.add(upperCase2);
                            }
                            list3.add(tL_help_country2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (nd6.D0().y != null) {
                            locale2 = nd6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        taVar2 = new ko0(collator2, (byte) 0);
                    } else {
                        taVar2 = new ta((byte) 9);
                    }
                    Collections.sort(arrayList2, taVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new lo0(taVar2, (byte) 1));
                    }
                    hm.c3(new bu6(zf2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                hm.c3(new x30((hu0) obj, tLObject, (byte) 17));
                return;
            case 7:
                hm.c3(new x30((iu0) obj, tLObject, (byte) 18));
                return;
            case 8:
                hm.c3(new z31((y41) obj, tLObject, (byte) 2));
                return;
            case 9:
                g51 g51Var = (g51) obj;
                g51Var.getClass();
                hm.c3(new tv0(g51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                hm.c3(new tv0((ka1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                hm.c3(new zy1((k32) obj, tL_error, (byte) 11));
                return;
            case 12:
                hm.c3(new zo1((ga2) obj, (byte) 28));
                return;
            case 13:
                hm.c3(new hb2((rb2) obj, tLObject, (byte) 1));
                return;
            case 14:
                hh2 hh2Var = (hh2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    hh2Var.getMessagesController().Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        hm.d3(new hb2(hh2Var, updates, (byte) 16), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                hv2 hv2Var = (hv2) obj;
                hv2Var.getClass();
                hm.c3(new vu2(hv2Var, (byte) 2));
                return;
            case 16:
                hm.c3(new hw2((e33) obj, tLObject, (byte) 15));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                hm.c3(new j83(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                hm.c3(new ye3((sl3) obj, tLObject, (byte) 9));
                return;
            case 19:
                a0a a0aVar = (a0a) obj;
                a0aVar.getClass();
                hm.c3(new ye3(a0aVar, tLObject, (byte) 11));
                return;
            case 20:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = ((Vector) tLObject).objects;
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        if (obj2 instanceof TLRPC.TL_transcriptionModel) {
                            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj2;
                            if (tL_transcriptionModel.document instanceof TLRPC.TL_document) {
                                arrayList3.add(tL_transcriptionModel);
                            }
                        }
                    }
                    synchronized (xo3.class) {
                        xo3.a = arrayList3;
                        xo3.k(arrayList3);
                    }
                    Log.d("Dictation", "speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.T();
                    DictationAsr.o();
                } else {
                    StringBuilder sb = new StringBuilder("speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    ht2.x(sb, str, "Dictation");
                }
                synchronized (xo3.class) {
                    xo3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                hm.c3(new bg2((sr3) obj, tLObject, (byte) 2));
                return;
            case 22:
                hm.c3(new lx3((mx3) obj, tLObject, (byte) 0));
                return;
            case 23:
                hm.c3(new lx3((p14) obj, tLObject, (byte) 3));
                return;
            case 24:
                y24 y24Var = (y24) obj;
                if (tLObject != null) {
                    hm.c3(new lx3(y24Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                cg cgVar = (cg) obj;
                if (tL_error != null) {
                    str2 = tL_error.text;
                    i = tL_error.code;
                } else {
                    i = 0;
                }
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i5 = -3;
                if (str2 == null) {
                    if (z) {
                        i5 = -1;
                    }
                } else if (str2.equals("ACCESS_DENIED")) {
                    i5 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i5 = Math.max(0, Integer.parseInt(str2.substring(str2.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str2.contains("TIMEOUT") || str2.equals("ENGINE_SWITCHED") || str2.equals("TL_VERIFICATION_ERROR")) {
                        i5 = -4;
                    }
                }
                hb4.e.postRunnable(new om3(cgVar, i5, (byte) 7), 0L);
                return;
            case 26:
                kc4 kc4Var = (kc4) obj;
                if (tL_error != null) {
                    kc4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    kc4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (kc4Var.q0 == null) {
                            kc4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            kc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < kc4Var.I0.size(); i7++) {
                        jc4 jc4Var = (jc4) kc4Var.I0.get(i7);
                        if (kc4Var.M != null || kc4Var.a0 == jc4Var.e) {
                            kc4Var.I0.remove(i7);
                            if (!kc4Var.k(jc4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = jc4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = jc4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = jc4Var.h;
                                if (tL_upload_cdnFile != null) {
                                    tL_upload_cdnFile.disableFree = false;
                                    tL_upload_cdnFile.freeResources();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 27:
                hm.c3(new wf4((Object) ((eg4) obj), (Object) tL_error, (Object) tLObject, (byte) 1));
                return;
            case 28:
                hi4 hi4Var = (hi4) obj;
                if (hi4Var != null) {
                    hm.c3(hi4Var);
                    return;
                }
                return;
            default:
                hm.c3(new mu2((kfc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
