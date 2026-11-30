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
public final class xe implements RequestDelegate {
    public final byte a;
    public final Object b;

    public xe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator saVar;
        Locale locale;
        Comparator saVar2;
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
                    ce7.s1(k5Var.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                gl.d3(new ht6((hs) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                gl.d3(new ht6((dd0) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                gl.d3(new z20((pj0) obj, tLObject, (byte) 7));
                return;
            case 4:
                c5a c5aVar = (c5a) obj;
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
                        if (sc6.D0().y != null) {
                            locale = sc6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        saVar = new kn0(collator, (byte) 0);
                    } else {
                        saVar = new sa((byte) 9);
                    }
                    Collections.sort(arrayList, saVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new ln0(saVar, (byte) 0));
                    }
                    gl.d3(new ht6(c5aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                cf2 cf2Var = (cf2) obj;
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
                                String M0 = sc6.M0(2131750473, null);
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
                        if (sc6.D0().y != null) {
                            locale2 = sc6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        saVar2 = new kn0(collator2, (byte) 0);
                    } else {
                        saVar2 = new sa((byte) 9);
                    }
                    Collections.sort(arrayList2, saVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new ln0(saVar2, (byte) 1));
                    }
                    gl.d3(new ht6(cf2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                gl.d3(new z20((ht0) obj, tLObject, (byte) 16));
                return;
            case 7:
                gl.d3(new z20((it0) obj, tLObject, (byte) 17));
                return;
            case 8:
                gl.d3(new a31((z31) obj, tLObject, (byte) 1));
                return;
            case 9:
                h41 h41Var = (h41) obj;
                h41Var.getClass();
                gl.d3(new tu0(h41Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                gl.d3(new tu0((k91) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                gl.d3(new gy1((o22) obj, tL_error, (byte) 10));
                return;
            case 12:
                gl.d3(new io1((j92) obj, (byte) 26));
                return;
            case 13:
                gl.d3(new la2((ua2) obj, tLObject, (byte) 0));
                return;
            case 14:
                kg2 kg2Var = (kg2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kg2Var.getMessagesController().Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        gl.e3(new la2(kg2Var, updates, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                lu2 lu2Var = (lu2) obj;
                lu2Var.getClass();
                gl.d3(new zt2(lu2Var, (byte) 2));
                return;
            case 16:
                gl.d3(new kv2((h23) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                gl.d3(new k73(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                gl.d3(new fe3((vk3) obj, tLObject, (byte) 8));
                return;
            case 19:
                sz9 sz9Var = (sz9) obj;
                sz9Var.getClass();
                gl.d3(new fe3(sz9Var, tLObject, (byte) 10));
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
                    synchronized (ao3.class) {
                        ao3.a = arrayList3;
                        ao3.k(arrayList3);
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
                    ks2.x(sb, str, "Dictation");
                }
                synchronized (ao3.class) {
                    ao3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                gl.d3(new ef2((vq3) obj, tLObject, (byte) 2));
                return;
            case 22:
                gl.d3(new fe3((ow3) obj, tLObject, (byte) 29));
                return;
            case 23:
                gl.d3(new ey3((t04) obj, tLObject, (byte) 2));
                return;
            case 24:
                c24 c24Var = (c24) obj;
                if (tLObject != null) {
                    gl.d3(new ey3(c24Var, tLObject, (byte) 6));
                    return;
                }
                return;
            case 25:
                af afVar = (af) obj;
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
                ab4.e.postRunnable(new rl3(afVar, i5, (byte) 7), 0L);
                return;
            case 26:
                dc4 dc4Var = (dc4) obj;
                if (tL_error != null) {
                    dc4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    dc4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (dc4Var.q0 == null) {
                            dc4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            dc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < dc4Var.I0.size(); i7++) {
                        cc4 cc4Var = (cc4) dc4Var.I0.get(i7);
                        if (dc4Var.M != null || dc4Var.a0 == cc4Var.e) {
                            dc4Var.I0.remove(i7);
                            if (!dc4Var.k(cc4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = cc4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = cc4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = cc4Var.h;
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
                gl.d3(new of4((xf4) obj, tL_error, tLObject, (byte) 1));
                return;
            case 28:
                yh4 yh4Var = (yh4) obj;
                if (yh4Var != null) {
                    gl.d3(yh4Var);
                    return;
                }
                return;
            default:
                gl.d3(new pt2((zec) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
