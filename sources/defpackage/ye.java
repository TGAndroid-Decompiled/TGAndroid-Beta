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
public final class ye implements RequestDelegate {
    public final byte a;
    public final Object b;

    public ye(Object obj, byte b) {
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
                    ef7.s1(k5Var.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                hl.d3(new ju6((hs) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                hl.d3(new ju6((dd0) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                hl.d3(new z20((pj0) obj, tLObject, (byte) 7));
                return;
            case 4:
                j6a j6aVar = (j6a) obj;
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
                        if (xd6.D0().y != null) {
                            locale = xd6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        taVar = new kn0(collator, (byte) 0);
                    } else {
                        taVar = new ta((byte) 9);
                    }
                    Collections.sort(arrayList, taVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new ln0(taVar, (byte) 0));
                    }
                    hl.d3(new ju6(j6aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                df2 df2Var = (df2) obj;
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
                                String M0 = xd6.M0(2131750473, null);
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
                        if (xd6.D0().y != null) {
                            locale2 = xd6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        taVar2 = new kn0(collator2, (byte) 0);
                    } else {
                        taVar2 = new ta((byte) 9);
                    }
                    Collections.sort(arrayList2, taVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new ln0(taVar2, (byte) 1));
                    }
                    hl.d3(new ju6(df2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                hl.d3(new z20((ht0) obj, tLObject, (byte) 16));
                return;
            case 7:
                hl.d3(new z20((it0) obj, tLObject, (byte) 17));
                return;
            case 8:
                hl.d3(new a31((z31) obj, tLObject, (byte) 1));
                return;
            case 9:
                h41 h41Var = (h41) obj;
                h41Var.getClass();
                hl.d3(new tu0(h41Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                hl.d3(new tu0((k91) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                hl.d3(new gy1((o22) obj, tL_error, (byte) 10));
                return;
            case 12:
                hl.d3(new io1((k92) obj, (byte) 26));
                return;
            case 13:
                hl.d3(new ma2((va2) obj, tLObject, (byte) 0));
                return;
            case 14:
                lg2 lg2Var = (lg2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lg2Var.getMessagesController().Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        hl.e3(new ma2(lg2Var, updates, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                mu2 mu2Var = (mu2) obj;
                mu2Var.getClass();
                hl.d3(new zt2(mu2Var, (byte) 2));
                return;
            case 16:
                hl.d3(new mv2((i23) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                hl.d3(new n73(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                hl.d3(new ie3((xk3) obj, tLObject, (byte) 8));
                return;
            case 19:
                z0a z0aVar = (z0a) obj;
                z0aVar.getClass();
                hl.d3(new ie3(z0aVar, tLObject, (byte) 10));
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
                    synchronized (do3.class) {
                        do3.a = arrayList3;
                        do3.k(arrayList3);
                    }
                    Log.d("Dictation", "speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.U();
                    DictationAsr.o();
                } else {
                    StringBuilder sb = new StringBuilder("speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    ls2.w(sb, str, "Dictation");
                }
                synchronized (do3.class) {
                    do3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                hl.d3(new ff2((yq3) obj, tLObject, (byte) 2));
                return;
            case 22:
                hl.d3(new ie3((rw3) obj, tLObject, (byte) 29));
                return;
            case 23:
                hl.d3(new hy3((w04) obj, tLObject, (byte) 2));
                return;
            case 24:
                f24 f24Var = (f24) obj;
                if (tLObject != null) {
                    hl.d3(new hy3(f24Var, tLObject, (byte) 6));
                    return;
                }
                return;
            case 25:
                bf bfVar = (bf) obj;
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
                gb4.e.postRunnable(new tl3(bfVar, i5, (byte) 7), 0L);
                return;
            case 26:
                jc4 jc4Var = (jc4) obj;
                if (tL_error != null) {
                    jc4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    jc4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (jc4Var.q0 == null) {
                            jc4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            jc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < jc4Var.I0.size(); i7++) {
                        ic4 ic4Var = (ic4) jc4Var.I0.get(i7);
                        if (jc4Var.M != null || jc4Var.a0 == ic4Var.e) {
                            jc4Var.I0.remove(i7);
                            if (!jc4Var.k(ic4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = ic4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = ic4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = ic4Var.h;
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
                hl.d3(new uf4((dg4) obj, tL_error, tLObject, (byte) 1));
                return;
            case 28:
                fi4 fi4Var = (fi4) obj;
                if (fi4Var != null) {
                    hl.d3(fi4Var);
                    return;
                }
                return;
            default:
                hl.d3(new qt2((ggc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
