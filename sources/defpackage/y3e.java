package defpackage;

import org.xmlpull.v1.XmlPullParser;
public abstract class y3e {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static defpackage.mk2 a(java.lang.String r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3e.a(java.lang.String):mk2");
    }

    public static hp9 b(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        sz5 p = uz5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (spf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = spf.a(xmlPullParser, concat3);
                String a3 = spf.a(xmlPullParser, concat4);
                String a4 = spf.a(xmlPullParser, concat5);
                String a5 = spf.a(xmlPullParser, concat6);
                if (a2 != null && a3 != null) {
                    long j2 = 0;
                    if (a4 != null) {
                        j = Long.parseLong(a4);
                    } else {
                        j = 0;
                    }
                    if (a5 != null) {
                        j2 = Long.parseLong(a5);
                    }
                    p.c(new st7(a2, a3, j, j2));
                } else {
                    return hp9.e;
                }
            }
        } while (!spf.b(xmlPullParser, concat2));
        return p.g();
    }
}
