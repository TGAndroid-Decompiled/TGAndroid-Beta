package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
public final class xec implements bnb {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern h = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern n = Pattern.compile("^(\\d+) (\\d+)$");
    public static final wec r = new wec(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public xec() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            odc.g("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static zec a(zec zecVar) {
        if (zecVar == null) {
            return new zec();
        }
        return zecVar;
    }

    public static boolean b(String str) {
        if (!str.equals("tt") && !str.equals("head") && !str.equals("body") && !str.equals("div") && !str.equals("p") && !str.equals("span") && !str.equals("br") && !str.equals("style") && !str.equals("styling") && !str.equals("layout") && !str.equals("region") && !str.equals("metadata") && !str.equals("image") && !str.equals("data") && !str.equals("information")) {
            return false;
        }
        return true;
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = n.matcher(attributeValue);
        if (!matcher.matches()) {
            hod.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            g5f.b(parseInt, parseInt2, "Invalid cell resolution %s %s", (parseInt == 0 || parseInt2 == 0) ? false : false);
            return parseInt2;
        } catch (NumberFormatException unused) {
            hod.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, zec zecVar) {
        Matcher matcher;
        String str2 = nkc.a;
        char c2 = 65535;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else if (split.length == 2) {
            matcher = pattern.matcher(split[1]);
            hod.f("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new Exception(gp9.l(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.getClass();
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals("em")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    zecVar.j = 3;
                    break;
                case 1:
                    zecVar.j = 2;
                    break;
                case 2:
                    zecVar.j = 1;
                    break;
                default:
                    throw new Exception(ah4.y("Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            group2.getClass();
            zecVar.k = Float.parseFloat(group2);
            return;
        }
        throw new Exception(ah4.y("Invalid expression for fontSize: '", str, "'."));
    }

    public static wec e(XmlPullParser xmlPullParser) {
        int i;
        float f2;
        String[] split;
        boolean z;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else {
            i = 30;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = nkc.a;
            if (attributeValue2.split(" ", -1).length == 2) {
                z = true;
            } else {
                z = false;
            }
            g5f.e("frameRateMultiplier doesn't have 2 parts", z);
            f2 = Integer.parseInt(split[0]) / Integer.parseInt(split[1]);
        } else {
            f2 = 1.0f;
        }
        wec wecVar = r;
        int i2 = wecVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = wecVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new wec(i * f2, i2, i3);
    }

    public static void f(org.xmlpull.v1.XmlPullParser r21, java.util.HashMap r22, int r23, defpackage.k89 r24, java.util.HashMap r25, java.util.HashMap r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xec.f(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, k89, java.util.HashMap, java.util.HashMap):void");
    }

    public static vec g(XmlPullParser xmlPullParser, vec vecVar, HashMap hashMap, wec wecVar) {
        long j;
        char c2;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        zec h2 = h(xmlPullParser, null);
        String str = null;
        String str2 = "";
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if (hashMap.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    j4 = j(attributeValue, wecVar);
                    break;
                case 2:
                    j3 = j(attributeValue, wecVar);
                    break;
                case 3:
                    j2 = j(attributeValue, wecVar);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str3 = nkc.a;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    } else {
                        break;
                    }
            }
        }
        if (vecVar != null) {
            long j5 = vecVar.d;
            if (j5 != -9223372036854775807L) {
                if (j2 != -9223372036854775807L) {
                    j2 += j5;
                } else {
                    j2 = j5;
                }
                if (j3 != -9223372036854775807L) {
                    j3 += j5;
                }
            }
        }
        if (j3 == -9223372036854775807L) {
            if (j4 != -9223372036854775807L) {
                j3 = j2 + j4;
            } else if (vecVar != null) {
                long j6 = vecVar.e;
                if (j6 != -9223372036854775807L) {
                    j = j6;
                    return new vec(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, vecVar);
                }
            }
        }
        j = j3;
        return new vec(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, vecVar);
    }

    public static defpackage.zec h(org.xmlpull.v1.XmlPullParser r18, defpackage.zec r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xec.h(org.xmlpull.v1.XmlPullParser, zec):zec");
    }

    public static long j(java.lang.String r13, defpackage.wec r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xec.j(java.lang.String, wec):long");
    }

    public static k89 k(XmlPullParser xmlPullParser) {
        String a = pcf.a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = h.matcher(a);
        if (!matcher.matches()) {
            hod.f("TtmlParser", "Ignoring non-pixel tts extent: ".concat(a));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new k89(parseInt, Integer.parseInt(group2), (byte) 7);
        } catch (NumberFormatException unused) {
            hod.f("TtmlParser", "Ignoring malformed tts extent: ".concat(a));
            return null;
        }
    }

    @Override
    public final rmb i(int i, int i2, byte[] bArr) {
        rmb rmbVar;
        rmb rmbVar2 = null;
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new yec("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            wec wecVar = r;
            int i3 = 15;
            int i4 = 0;
            ao2 ao2Var = null;
            k89 k89Var = null;
            while (eventType != 1) {
                vec vecVar = (vec) arrayDeque.peek();
                if (i4 == 0) {
                    String name = newPullParser.getName();
                    rmbVar = rmbVar2;
                    if (eventType == 2) {
                        try {
                            if ("tt".equals(name)) {
                                wecVar = e(newPullParser);
                                i3 = c(newPullParser);
                                k89Var = k(newPullParser);
                            }
                            wec wecVar2 = wecVar;
                            int i5 = i3;
                            k89 k89Var2 = k89Var;
                            if (!b(name)) {
                                hod.e("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            } else {
                                if ("head".equals(name)) {
                                    f(newPullParser, hashMap, i5, k89Var2, hashMap2, hashMap3);
                                } else {
                                    try {
                                        vec g = g(newPullParser, vecVar, hashMap2, wecVar2);
                                        arrayDeque.push(g);
                                        if (vecVar != null) {
                                            ArrayList arrayList = vecVar.m;
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                vecVar.m = arrayList;
                                            }
                                            arrayList.add(g);
                                        }
                                    } catch (tmb e2) {
                                        hod.g("TtmlParser", "Suppressing parser error", e2);
                                    }
                                }
                                k89Var = k89Var2;
                                i3 = i5;
                                wecVar = wecVar2;
                            }
                            i4++;
                            k89Var = k89Var2;
                            i3 = i5;
                            wecVar = wecVar2;
                        } catch (IOException e3) {
                            e = e3;
                            fu3.e("Unexpected error when reading input.", e);
                            return rmbVar;
                        } catch (XmlPullParserException e4) {
                            e = e4;
                            fu3.e("Unable to decode source", e);
                            return rmbVar;
                        }
                    } else if (eventType == 4) {
                        vecVar.getClass();
                        vec a = vec.a(newPullParser.getText());
                        ArrayList arrayList2 = vecVar.m;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            vecVar.m = arrayList2;
                        }
                        arrayList2.add(a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            vec vecVar2 = (vec) arrayDeque.peek();
                            vecVar2.getClass();
                            ao2Var = new ao2(vecVar2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    rmbVar = rmbVar2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                newPullParser.next();
                eventType = newPullParser.getEventType();
                rmbVar2 = rmbVar;
            }
            rmbVar = rmbVar2;
            ao2Var.getClass();
            return ao2Var;
        } catch (IOException e5) {
            e = e5;
            rmbVar = rmbVar2;
        } catch (XmlPullParserException e6) {
            e = e6;
            rmbVar = rmbVar2;
        }
    }

    @Override
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        k1f.b(i(i, i2, bArr), anbVar, sv2Var);
    }

    @Override
    public final int s() {
        return 1;
    }

    @Override
    public final void reset() {
    }
}
