package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ye6 {
    public static void a(TLRPC.TL_textWithEntities tL_textWithEntities) {
        String url;
        ?? r5;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableString spannableString = new SpannableString(tL_textWithEntities.text);
            try {
                z77.e(false, spannableString, true, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
                if (uRLSpanArr != null) {
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        int spanStart = spannableString.getSpanStart(uRLSpan);
                        int spanEnd = spannableString.getSpanEnd(uRLSpan);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            ArrayList<fec> arrayList = tL_textWithEntities.entities;
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    fec fecVar = arrayList.get(i);
                                    i++;
                                    fec fecVar2 = fecVar;
                                    if ((fecVar2 instanceof bfc) || (fecVar2 instanceof mec) || (fecVar2 instanceof yec) || (fecVar2 instanceof nec) || h(fecVar2)) {
                                        int i2 = fecVar2.offset;
                                        if (i2 < spanEnd && spanStart < i2 + fecVar2.length) {
                                            break;
                                        }
                                    }
                                } else {
                                    if (uRLSpan.getURL() == null) {
                                        url = "";
                                    } else {
                                        url = uRLSpan.getURL();
                                    }
                                    char charAt = tL_textWithEntities.text.charAt(spanStart);
                                    if (charAt == '#') {
                                        r5 = new TLObject();
                                    } else if (charAt == '@') {
                                        r5 = new TLObject();
                                    } else if (charAt == '/') {
                                        r5 = new TLObject();
                                    } else if (charAt == '$') {
                                        r5 = new TLObject();
                                    } else if (url.startsWith("mailto:")) {
                                        r5 = new TLObject();
                                    } else if (url.startsWith("tel:")) {
                                        r5 = new TLObject();
                                    } else {
                                        r5 = new TLObject();
                                    }
                                    r5.offset = spanStart;
                                    r5.length = spanEnd - spanStart;
                                    tL_textWithEntities.entities.add(r5);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(StringBuilder sb, ArrayList arrayList, TLRPC.TL_textWithEntities tL_textWithEntities, int i, int i2) {
        int max;
        int min;
        int i3;
        if (i2 > i) {
            int length = sb.length();
            sb.append((CharSequence) tL_textWithEntities.text, i, i2);
            ArrayList<fec> arrayList2 = tL_textWithEntities.entities;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    fec fecVar = arrayList2.get(i4);
                    i4++;
                    fec fecVar2 = fecVar;
                    if (fecVar2 != null && (min = Math.min(fecVar2.offset + fecVar2.length, i2)) > (max = Math.max(fecVar2.offset, i)) && (!(fecVar2 instanceof nec) || (max == (i3 = fecVar2.offset) && min == i3 + fecVar2.length))) {
                        fec f = f(fecVar2);
                        if (f != null) {
                            f.offset = (max - i) + length;
                            f.length = min - max;
                            arrayList.add(f);
                        }
                    }
                }
            }
        }
    }

    public static String c(String str, String str2) {
        int indexOf = str.indexOf(str2.concat("=\""));
        if (indexOf < 0) {
            return null;
        }
        int length = str2.length() + indexOf + 2;
        int indexOf2 = str.indexOf(34, length);
        if (indexOf2 < 0) {
            return str.substring(length);
        }
        return str.substring(length, indexOf2);
    }

    public static String d(fec fecVar) {
        if (fecVar instanceof jec) {
            return "</b>";
        }
        if (fecVar instanceof uec) {
            return "</i>";
        }
        if (fecVar instanceof dfc) {
            return "</u>";
        }
        if (fecVar instanceof afc) {
            return "</s>";
        }
        if (fecVar instanceof zec) {
            return "</spoiler>";
        }
        if (fecVar instanceof iec) {
            return "</blockquote>";
        }
        if (fecVar instanceof bfc) {
            return "</a>";
        }
        if (fecVar instanceof mec) {
            return "</code>";
        }
        if (fecVar instanceof yec) {
            if (TextUtils.isEmpty(fecVar.language)) {
                return "</pre>";
            }
            return "</code></pre>";
        } else if (fecVar instanceof nec) {
            return "</emoji>";
        } else {
            return "";
        }
    }

    public static defpackage.ue6 e(org.telegram.tgnet.TLRPC.TL_textWithEntities r18, org.telegram.tgnet.TLRPC.TL_textWithEntities r19, java.lang.String r20, java.lang.String r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye6.e(org.telegram.tgnet.TLRPC$TL_textWithEntities, org.telegram.tgnet.TLRPC$TL_textWithEntities, java.lang.String, java.lang.String):ue6");
    }

    public static fec f(fec fecVar) {
        try {
            SerializedData serializedData = new SerializedData(fecVar.getObjectSize());
            fecVar.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            serializedData.cleanup();
            fec TLdeserialize = fec.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
            serializedData2.cleanup();
            if ((TLdeserialize instanceof nec) && (fecVar instanceof nec)) {
                ((nec) TLdeserialize).document = ((nec) fecVar).document;
            }
            return TLdeserialize;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static org.telegram.tgnet.TLRPC.TL_textWithEntities g(java.lang.String r22, boolean r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye6.g(java.lang.String, boolean, java.util.ArrayList):org.telegram.tgnet.TLRPC$TL_textWithEntities");
    }

    public static boolean h(fec fecVar) {
        if (!(fecVar instanceof ffc) && !(fecVar instanceof vec) && !(fecVar instanceof rec) && !(fecVar instanceof kec)) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1999048254:
                if (str.equals("spoiler")) {
                    c = 0;
                    break;
                }
                break;
            case -891985998:
                if (str.equals("strike")) {
                    c = 1;
                    break;
                }
                break;
            case -891980137:
                if (str.equals("strong")) {
                    c = 2;
                    break;
                }
                break;
            case 97:
                if (str.equals("a")) {
                    c = 3;
                    break;
                }
                break;
            case 98:
                if (str.equals("b")) {
                    c = 4;
                    break;
                }
                break;
            case 105:
                if (str.equals("i")) {
                    c = 5;
                    break;
                }
                break;
            case 115:
                if (str.equals("s")) {
                    c = 6;
                    break;
                }
                break;
            case 117:
                if (str.equals("u")) {
                    c = 7;
                    break;
                }
                break;
            case 3240:
                if (str.equals("em")) {
                    c = '\b';
                    break;
                }
                break;
            case 3518:
                if (str.equals("nl")) {
                    c = '\t';
                    break;
                }
                break;
            case 97782:
                if (str.equals("bqe")) {
                    c = '\n';
                    break;
                }
                break;
            case 99339:
                if (str.equals("del")) {
                    c = 11;
                    break;
                }
                break;
            case 111267:
                if (str.equals("pre")) {
                    c = '\f';
                    break;
                }
                break;
            case 3059181:
                if (str.equals("code")) {
                    c = '\r';
                    break;
                }
                break;
            case 96632902:
                if (str.equals("emoji")) {
                    c = 14;
                    break;
                }
                break;
            case 608026728:
                if (str.equals("tg-spoiler")) {
                    c = 15;
                    break;
                }
                break;
            case 1303202319:
                if (str.equals("blockquote")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
                return true;
            default:
                if (str.length() < 2 || str.length() > 4 || !Character.isLetter(str.charAt(0)) || !TextUtils.isDigitsOnly(str.substring(1))) {
                    return false;
                }
                return true;
        }
    }

    public static String j(fec fecVar) {
        if (fecVar instanceof jec) {
            return "<b>";
        }
        if (fecVar instanceof uec) {
            return "<i>";
        }
        if (fecVar instanceof dfc) {
            return "<u>";
        }
        if (fecVar instanceof afc) {
            return "<s>";
        }
        if (fecVar instanceof zec) {
            return "<spoiler>";
        }
        if (fecVar instanceof iec) {
            if (fecVar.collapsed) {
                return "<blockquote expandable>";
            }
            return "<blockquote>";
        }
        String str = "";
        if (fecVar instanceof bfc) {
            StringBuilder sb = new StringBuilder("<a href=\"");
            String str2 = fecVar.url;
            if (str2 != null) {
                str = str2.replace("\"", "%22");
            }
            return c50.k(sb, str, "\">");
        } else if (fecVar instanceof mec) {
            return "<code>";
        } else {
            if (fecVar instanceof yec) {
                if (TextUtils.isEmpty(fecVar.language)) {
                    return "<pre>";
                }
                return "<pre><code class=\"language-" + fecVar.language.replace("\"", "") + "\">";
            } else if (!(fecVar instanceof nec)) {
                return "";
            } else {
                return zo6.r(new StringBuilder("<emoji doc-id=\""), ((nec) fecVar).document_id, "\">");
            }
        }
    }

    public static defpackage.xe6 k(defpackage.ue6 r13, android.text.TextPaint r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye6.k(ue6, android.text.TextPaint, int):xe6");
    }

    public static ArrayList l(String str, ArrayList arrayList, int i, int i2) {
        int i3;
        ArrayList arrayList2 = new ArrayList();
        while (i < i2) {
            if (str.charAt(i) == '\n') {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        fec fecVar = (fec) obj;
                        if (fecVar == null || !m(fecVar) || (i3 = fecVar.offset) >= i || i >= i3 + fecVar.length) {
                        }
                    }
                }
                int i5 = i;
                while (i5 < i2 && str.charAt(i5) == '\n') {
                    i5++;
                }
                arrayList2.add(new int[]{i, i5});
                i = i5;
            }
            i++;
        }
        return arrayList2;
    }

    public static boolean m(fec fecVar) {
        if (!(fecVar instanceof jec) && !(fecVar instanceof uec) && !(fecVar instanceof dfc) && !(fecVar instanceof afc) && !(fecVar instanceof zec) && !(fecVar instanceof iec) && !(fecVar instanceof bfc) && !(fecVar instanceof mec) && !(fecVar instanceof yec) && !(fecVar instanceof nec)) {
            return false;
        }
        return true;
    }

    public static String n(String str, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ArrayList<fec> arrayList4;
        int i;
        int i2;
        if (str == null) {
            return "";
        }
        if (arrayList2 == null) {
            arrayList3 = new ArrayList();
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
            tL_textWithEntities2.text = str;
            tL_textWithEntities2.entities = new ArrayList<>();
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    fec fecVar = (fec) obj;
                    if (fecVar != null) {
                        tL_textWithEntities2.entities.add(fecVar);
                    }
                }
            }
            a(tL_textWithEntities2);
            ArrayList arrayList5 = new ArrayList();
            ArrayList<fec> arrayList6 = tL_textWithEntities2.entities;
            int size2 = arrayList6.size();
            int i4 = 0;
            while (i4 < size2) {
                fec fecVar2 = arrayList6.get(i4);
                i4++;
                fec fecVar3 = fecVar2;
                int i5 = fecVar3.offset;
                int i6 = fecVar3.length + i5;
                if (h(fecVar3) && i5 >= 0 && i6 > i5 && i6 <= str.length()) {
                    ArrayList<fec> arrayList7 = tL_textWithEntities2.entities;
                    int size3 = arrayList7.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size3) {
                            fec fecVar4 = arrayList7.get(i7);
                            i7++;
                            fec fecVar5 = fecVar4;
                            if (fecVar5 != fecVar3 && (m(fecVar5) || h(fecVar5))) {
                                int i8 = fecVar5.offset;
                                tL_textWithEntities = tL_textWithEntities2;
                                int i9 = fecVar5.length + i8;
                                if (i9 > i5 && i8 < i6) {
                                    arrayList4 = arrayList6;
                                    if ((fecVar5 instanceof bfc) || (fecVar5 instanceof mec) || (fecVar5 instanceof yec) || (fecVar5 instanceof nec) || ((h(fecVar5) && (i8 < i5 || (i8 == i5 && i9 > i6))) || i8 > i5 || i9 < i6)) {
                                        break;
                                    }
                                    tL_textWithEntities2 = tL_textWithEntities;
                                    arrayList6 = arrayList4;
                                } else {
                                    tL_textWithEntities2 = tL_textWithEntities;
                                }
                            }
                        } else {
                            tL_textWithEntities = tL_textWithEntities2;
                            arrayList4 = arrayList6;
                            arrayList5.add(fecVar3);
                            break;
                        }
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    arrayList6 = arrayList4;
                }
            }
            Collections.sort(arrayList5, new ic6((byte) 5));
            for (int size4 = arrayList5.size() - 1; size4 > 0; size4--) {
                int i10 = size4 - 1;
                if (((fec) arrayList5.get(size4)).offset < ((fec) arrayList5.get(i10)).offset + ((fec) arrayList5.get(i10)).length) {
                    arrayList5.remove(size4);
                }
            }
            arrayList3 = arrayList5;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (arrayList != null) {
            int size5 = arrayList.size();
            int i11 = 0;
            while (i11 < size5) {
                Object obj2 = arrayList.get(i11);
                i11++;
                fec fecVar6 = (fec) obj2;
                if (fecVar6 != null && m(fecVar6) && fecVar6.length > 0 && (i2 = fecVar6.offset) >= 0 && i2 < str.length()) {
                    arrayList9.add(fecVar6);
                }
            }
            Collections.sort(arrayList9, new ic6((byte) 4));
        }
        StringBuilder sb = new StringBuilder(str.length() + (arrayList9.size() << 4));
        ArrayList arrayList10 = new ArrayList();
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 <= length) {
            int size6 = arrayList10.size();
            int i15 = 0;
            while (true) {
                if (i15 < size6) {
                    Object obj3 = arrayList10.get(i15);
                    i15++;
                    fec fecVar7 = (fec) obj3;
                    if (Math.min(length, fecVar7.offset + fecVar7.length) == i12) {
                        ArrayList arrayList11 = new ArrayList();
                        int size7 = arrayList10.size();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= arrayList10.size()) {
                                break;
                            }
                            fec fecVar8 = (fec) arrayList10.get(i16);
                            if (Math.min(length, fecVar8.offset + fecVar8.length) == i12) {
                                size7 = i16;
                                break;
                            }
                            i16++;
                        }
                        int size8 = arrayList10.size() - 1;
                        while (size8 >= size7) {
                            fec fecVar9 = (fec) arrayList10.remove(size8);
                            sb.append(d(fecVar9));
                            int i17 = i14;
                            if (Math.min(length, fecVar9.offset + fecVar9.length) != i12) {
                                arrayList11.add(0, fecVar9);
                            }
                            size8--;
                            i14 = i17;
                        }
                        i = i14;
                        int size9 = arrayList11.size();
                        int i18 = 0;
                        while (i18 < size9) {
                            Object obj4 = arrayList11.get(i18);
                            i18++;
                            fec fecVar10 = (fec) obj4;
                            sb.append(j(fecVar10));
                            arrayList10.add(fecVar10);
                        }
                    }
                } else {
                    i = i14;
                    break;
                }
            }
            if (i12 == length) {
                break;
            }
            int i19 = i;
            while (i19 < arrayList9.size() && ((fec) arrayList9.get(i19)).offset == i12) {
                int i20 = i19 + 1;
                fec fecVar11 = (fec) arrayList9.get(i19);
                sb.append(j(fecVar11));
                arrayList10.add(fecVar11);
                i19 = i20;
            }
            if (i13 < arrayList3.size() && ((fec) arrayList3.get(i13)).offset == i12) {
                int i21 = i13 + 1;
                fec fecVar12 = (fec) arrayList3.get(i13);
                int size10 = arrayList8.size();
                if (size10 >= 16 && sb.length() - ((Integer) arrayList8.get(size10 - 16)).intValue() < 520) {
                    i13 = i21;
                } else {
                    arrayList8.add(Integer.valueOf(sb.length()));
                    sb.append("<a href=\"");
                    sb.append(arrayList2.size());
                    sb.append("\" />");
                    arrayList2.add(new ve6(str.substring(i12, fecVar12.length + i12), fecVar12));
                    i12 += fecVar12.length - 1;
                    i13 = i21;
                    i12++;
                    i14 = i19;
                }
            }
            char charAt = str.charAt(i12);
            if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i12++;
            i14 = i19;
        }
        for (int size11 = arrayList10.size() - 1; size11 >= 0; size11--) {
            sb.append(d((fec) arrayList10.get(size11)));
        }
        return sb.toString();
    }

    public static float o(String str) {
        if ("zh".equals(str)) {
            return 0.33f;
        }
        if ("ko".equals(str)) {
            return 0.55f;
        }
        if (!"ar".equals(str) && !"fa".equals(str)) {
            return 1.0f;
        }
        return 0.9f;
    }
}
