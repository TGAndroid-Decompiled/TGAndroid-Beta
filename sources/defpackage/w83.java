package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
public final class w83 extends DefaultHandler implements t68 {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory a;

    public w83() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            gfc.h("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            String str = gmc.a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new g8a(j, j2));
            j += j2;
        }
        return j;
    }

    public static void b(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i--;
                }
            }
        }
    }

    public static int c(org.xmlpull.v1.XmlPullParser r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.c(org.xmlpull.v1.XmlPullParser, java.lang.String):int");
    }

    public static long d(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return Float.parseFloat(attributeValue) * 1000000.0f;
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z) {
        int i;
        int i2;
        String str;
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else if (z) {
            i = 1;
        } else {
            i = Integer.MIN_VALUE;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        if (attributeValue2 != null) {
            i2 = Integer.parseInt(attributeValue2);
        } else {
            i2 = 1;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!ief.b(xmlPullParser, "BaseURL"));
        if (str2 != null && edf.a(str2)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = str2;
            }
            return o3f.a(new gi0(i, i2, str2, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            gi0 gi0Var = (gi0) arrayList.get(i3);
            String c2 = edf.c(gi0Var.a, str2);
            if (attributeValue3 == null) {
                str = c2;
            } else {
                str = attributeValue3;
            }
            if (z) {
                i = gi0Var.c;
                i2 = gi0Var.d;
                str = gi0Var.b;
            }
            arrayList2.add(new gi0(i, i2, c2, str));
        }
        return arrayList2;
    }

    public static android.util.Pair f(org.xmlpull.v1.XmlPullParser r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.f(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (!TextUtils.isEmpty(attributeValue)) {
            if ("audio".equals(attributeValue)) {
                return 1;
            }
            if ("video".equals(attributeValue)) {
                return 2;
            }
            if ("text".equals(attributeValue)) {
                return 3;
            }
            if ("image".equals(attributeValue)) {
                return 4;
            }
            return -1;
        }
        return -1;
    }

    public static oh3 h(XmlPullParser xmlPullParser, String str) {
        String str2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        if (attributeValue3 != null) {
            str2 = attributeValue3;
        }
        do {
            xmlPullParser.next();
        } while (!ief.b(xmlPullParser, str));
        return new oh3(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = gmc.e.matcher(attributeValue);
        if (matcher.matches()) {
            boolean isEmpty = TextUtils.isEmpty(matcher.group(1));
            String group = matcher.group(3);
            double d7 = 0.0d;
            if (group != null) {
                d2 = Double.parseDouble(group) * 3.1556908E7d;
            } else {
                d2 = 0.0d;
            }
            String group2 = matcher.group(5);
            if (group2 != null) {
                d3 = Double.parseDouble(group2) * 2629739.0d;
            } else {
                d3 = 0.0d;
            }
            double d8 = d2 + d3;
            String group3 = matcher.group(7);
            if (group3 != null) {
                d4 = Double.parseDouble(group3) * 86400.0d;
            } else {
                d4 = 0.0d;
            }
            double d9 = d8 + d4;
            String group4 = matcher.group(10);
            if (group4 != null) {
                d5 = Double.parseDouble(group4) * 3600.0d;
            } else {
                d5 = 0.0d;
            }
            double d10 = d9 + d5;
            String group5 = matcher.group(12);
            if (group5 != null) {
                d6 = Double.parseDouble(group5) * 60.0d;
            } else {
                d6 = 0.0d;
            }
            double d11 = d10 + d6;
            String group6 = matcher.group(14);
            if (group6 != null) {
                d7 = Double.parseDouble(group6);
            }
            long j2 = (long) ((d11 + d7) * 1000.0d);
            if (!isEmpty) {
                return -j2;
            }
            return j2;
        }
        return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
    }

    public static float j(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                String group = matcher.group(2);
                if (!TextUtils.isEmpty(group)) {
                    return parseInt / Integer.parseInt(group);
                }
                return parseInt;
            }
        }
        return f2;
    }

    public static defpackage.u83 k(org.xmlpull.v1.XmlPullParser r161, android.net.Uri r162) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.k(org.xmlpull.v1.XmlPullParser, android.net.Uri):u83");
    }

    public static mb9 l(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return new mb9(j, j2, attributeValue);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return new mb9(j, j2, attributeValue);
    }

    public static int m(String str) {
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -2060497896:
                    if (str.equals("subtitle")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1724546052:
                    if (str.equals("description")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1580883024:
                    if (str.equals("enhanced-audio-intelligibility")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1574842690:
                    if (str.equals("forced_subtitle")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -1408024454:
                    if (str.equals("alternate")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -1396432756:
                    if (str.equals("forced-subtitle")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 99825:
                    if (str.equals("dub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 3343801:
                    if (str.equals("main")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 3530173:
                    if (str.equals("sign")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 552573414:
                    if (str.equals("caption")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 899152809:
                    if (str.equals("commentary")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 1629013393:
                    if (str.equals("emergency")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case 1855372047:
                    if (str.equals("supplementary")) {
                        c2 = '\f';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 3:
                case 5:
                    return 128;
                case 1:
                    return 512;
                case 2:
                    return 2048;
                case 4:
                    return 2;
                case 6:
                    return 16;
                case 7:
                    return 1;
                case '\b':
                    return 256;
                case '\t':
                    return 64;
                case '\n':
                    return 8;
                case 11:
                    return 32;
                case '\f':
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (f2e.a("http://dashif.org/guidelines/trickmode", ((oh3) arrayList.get(i2)).a)) {
                i = 16384;
            }
        }
        return i;
    }

    public static h8a o(XmlPullParser xmlPullParser, h8a h8aVar) {
        long j;
        long j2;
        long j3;
        if (h8aVar != null) {
            j = h8aVar.b;
        } else {
            j = 1;
        }
        mb9 mb9Var = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j = Long.parseLong(attributeValue);
        }
        long j4 = j;
        long j5 = 0;
        if (h8aVar != null) {
            j2 = h8aVar.c;
        } else {
            j2 = 0;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j2 = Long.parseLong(attributeValue2);
        }
        long j6 = j2;
        if (h8aVar != null) {
            j3 = h8aVar.d;
            j5 = h8aVar.e;
        } else {
            j3 = 0;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] split = attributeValue3.split("-");
            j3 = Long.parseLong(split[0]);
            j5 = (Long.parseLong(split[1]) - j3) + 1;
        }
        long j7 = j5;
        long j8 = j3;
        if (h8aVar != null) {
            mb9Var = h8aVar.a;
        }
        while (true) {
            xmlPullParser.next();
            if (ief.c(xmlPullParser, "Initialization")) {
                mb9Var = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            mb9 mb9Var2 = mb9Var;
            if (ief.b(xmlPullParser, "SegmentBase")) {
                return new h8a(mb9Var2, j4, j6, j8, j7);
            }
            mb9Var = mb9Var2;
        }
    }

    public static e8a p(XmlPullParser xmlPullParser, e8a e8aVar, long j, long j2, long j3, long j4, long j5) {
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11 = 1;
        if (e8aVar != null) {
            j6 = e8aVar.b;
        } else {
            j6 = 1;
        }
        ArrayList arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j12 = j6;
        if (e8aVar != null) {
            j7 = e8aVar.c;
        } else {
            j7 = 0;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j7 = Long.parseLong(attributeValue2);
        }
        long j13 = j7;
        if (e8aVar != null) {
            j8 = e8aVar.e;
        } else {
            j8 = -9223372036854775807L;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j8 = Long.parseLong(attributeValue3);
        }
        long j14 = j8;
        if (e8aVar != null) {
            j11 = e8aVar.d;
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j11 = Long.parseLong(attributeValue4);
        }
        long j15 = j11;
        if (j4 == -9223372036854775807L) {
            j9 = j3;
        } else {
            j9 = j4;
        }
        if (j9 == Long.MAX_VALUE) {
            j10 = -9223372036854775807L;
        } else {
            j10 = j9;
        }
        mb9 mb9Var = null;
        ArrayList arrayList2 = null;
        do {
            xmlPullParser.next();
            if (ief.c(xmlPullParser, "Initialization")) {
                mb9Var = l(xmlPullParser, "sourceURL", "range");
            } else if (ief.c(xmlPullParser, "SegmentTimeline")) {
                arrayList2 = r(xmlPullParser, j12, j2);
            } else if (ief.c(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!ief.b(xmlPullParser, "SegmentList"));
        if (e8aVar != null) {
            if (mb9Var == null) {
                mb9Var = e8aVar.a;
            }
            if (arrayList2 == null) {
                arrayList2 = e8aVar.f;
            }
            if (arrayList == null) {
                arrayList = e8aVar.j;
            }
        }
        return new e8a(mb9Var, j12, j13, j15, j14, arrayList2, j10, arrayList, gmc.T(j5), gmc.T(j));
    }

    public static f8a q(XmlPullParser xmlPullParser, f8a f8aVar, List list, long j, long j2, long j3, long j4, long j5) {
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        ym9 ym9Var;
        ym9 ym9Var2;
        long j12 = 1;
        if (f8aVar != null) {
            j6 = f8aVar.b;
        } else {
            j6 = 1;
        }
        mb9 mb9Var = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j13 = j6;
        if (f8aVar != null) {
            j7 = f8aVar.c;
        } else {
            j7 = 0;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j7 = Long.parseLong(attributeValue2);
        }
        long j14 = j7;
        if (f8aVar != null) {
            j8 = f8aVar.e;
        } else {
            j8 = -9223372036854775807L;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j8 = Long.parseLong(attributeValue3);
        }
        long j15 = j8;
        if (f8aVar != null) {
            j12 = f8aVar.d;
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j16 = j12;
        int i = 0;
        while (true) {
            if (i < list.size()) {
                oh3 oh3Var = (oh3) list.get(i);
                if (f2e.a("http://dashif.org/guidelines/last-segment-number", oh3Var.a)) {
                    j9 = Long.parseLong(oh3Var.b);
                    break;
                }
                i++;
            } else {
                j9 = -1;
                break;
            }
        }
        long j17 = j9;
        if (j4 == -9223372036854775807L) {
            j10 = j3;
        } else {
            j10 = j4;
        }
        if (j10 == Long.MAX_VALUE) {
            j11 = -9223372036854775807L;
        } else {
            j11 = j10;
        }
        if (f8aVar != null) {
            ym9Var = f8aVar.k;
        } else {
            ym9Var = null;
        }
        ym9 t = t(xmlPullParser, "media", ym9Var);
        if (f8aVar != null) {
            ym9Var2 = f8aVar.j;
        } else {
            ym9Var2 = null;
        }
        ym9 t2 = t(xmlPullParser, "initialization", ym9Var2);
        ArrayList arrayList = null;
        do {
            xmlPullParser.next();
            if (ief.c(xmlPullParser, "Initialization")) {
                mb9Var = l(xmlPullParser, "sourceURL", "range");
            } else if (ief.c(xmlPullParser, "SegmentTimeline")) {
                arrayList = r(xmlPullParser, j13, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!ief.b(xmlPullParser, "SegmentTemplate"));
        if (f8aVar != null) {
            if (mb9Var == null) {
                mb9Var = f8aVar.a;
            }
            if (arrayList == null) {
                arrayList = f8aVar.f;
            }
        }
        return new f8a(mb9Var, j13, j14, j16, j17, j15, arrayList, j11, t2, t, gmc.T(j5), gmc.T(j));
    }

    public static ArrayList r(XmlPullParser xmlPullParser, long j, long j2) {
        long parseLong;
        long j3;
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        long j5 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (ief.c(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                if (attributeValue == null) {
                    parseLong = -9223372036854775807L;
                } else {
                    parseLong = Long.parseLong(attributeValue);
                }
                if (z) {
                    int i2 = i;
                    j3 = parseLong;
                    j4 = a(arrayList, j4, j5, i2, j3);
                } else {
                    j3 = parseLong;
                }
                if (j3 != -9223372036854775807L) {
                    j4 = j3;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                if (attributeValue2 == null) {
                    j5 = -9223372036854775807L;
                } else {
                    j5 = Long.parseLong(attributeValue2);
                }
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                if (attributeValue3 == null) {
                    i = 0;
                } else {
                    i = Integer.parseInt(attributeValue3);
                }
                z = true;
            } else {
                b(xmlPullParser);
            }
        } while (!ief.b(xmlPullParser, "SegmentTimeline"));
        if (z) {
            String str = gmc.a;
            a(arrayList, j4, j5, i, gmc.b0(j2, j, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    public static ym9 t(XmlPullParser xmlPullParser, String str, ym9 ym9Var) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList.add("");
            int i = 0;
            while (i < attributeValue.length()) {
                int indexOf = attributeValue.indexOf("$", i);
                char c2 = 65535;
                if (indexOf == -1) {
                    arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i));
                    i = attributeValue.length();
                } else if (indexOf != i) {
                    arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i, indexOf));
                    i = indexOf;
                } else if (attributeValue.startsWith("$$", i)) {
                    arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                    i += 2;
                } else {
                    arrayList3.add("");
                    int i2 = i + 1;
                    int indexOf2 = attributeValue.indexOf("$", i2);
                    String substring = attributeValue.substring(i2, indexOf2);
                    if (substring.equals("RepresentationID")) {
                        arrayList2.add(1);
                    } else {
                        int indexOf3 = substring.indexOf("%0");
                        if (indexOf3 != -1) {
                            str2 = substring.substring(indexOf3);
                            if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                                str2 = str2.concat("d");
                            }
                            substring = substring.substring(0, indexOf3);
                        } else {
                            str2 = "%01d";
                        }
                        switch (substring.hashCode()) {
                            case -1950496919:
                                if (substring.equals("Number")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case 2606829:
                                if (substring.equals("Time")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case 38199441:
                                if (substring.equals("Bandwidth")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c2) {
                            case 0:
                                arrayList2.add(2);
                                break;
                            case 1:
                                arrayList2.add(4);
                                break;
                            case 2:
                                arrayList2.add(3);
                                break;
                            default:
                                ei6.j("Invalid template: ".concat(attributeValue));
                                return null;
                        }
                        arrayList3.set(arrayList2.size() - 1, str2);
                    }
                    arrayList.add("");
                    i = indexOf2 + 1;
                }
            }
            return new ym9(arrayList, arrayList2, arrayList3, false, (byte) 14);
        }
        return ym9Var;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            newPullParser.setInput(ga3Var, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return k(newPullParser, uri);
            }
            throw s68.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            if (e2.getDetail() instanceof IOException) {
                throw ((IOException) e2.getDetail());
            }
            throw s68.b(null, e2);
        }
    }
}
