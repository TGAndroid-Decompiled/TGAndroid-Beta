package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class zd7 {
    public static final c16 f;
    public static final en1 g;
    public static final HashMap h;
    public static final zd7 i;
    public static final lo4 j;
    public final String a;
    public final String b;
    public final c16 c;
    public String d;
    public int e;

    static {
        c16 c16Var;
        String c = mge.c(StandardCharsets.UTF_8.name());
        int i2 = 0;
        lo4 lo4Var = new lo4((byte) 11, false);
        ime.a("charset", c);
        eu2 eu2Var = (eu2) lo4Var.b;
        if (eu2Var == null) {
            eu2Var = eu2.b();
            lo4Var.b = eu2Var;
        }
        v06 v06Var = (v06) eu2Var.get("charset");
        if (v06Var == null) {
            bw4 bw4Var = b16.b;
            ime.b(4, "expectedSize");
            v06Var = new u06(4);
            eu2 eu2Var2 = (eu2) lo4Var.b;
            if (eu2Var2 == null) {
                eu2Var2 = eu2.b();
                lo4Var.b = eu2Var2;
            }
            eu2Var2.put("charset", v06Var);
        }
        v06Var.a(c);
        eu2 eu2Var3 = (eu2) lo4Var.b;
        if (eu2Var3 == null) {
            c16Var = w94.h;
        } else {
            Set entrySet = eu2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                c16Var = w94.h;
            } else {
                bu2 bu2Var = (bu2) entrySet;
                lr lrVar = new lr(bu2Var.b.size());
                Iterator it = bu2Var.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    zq9 g2 = ((z06) entry.getValue()).g();
                    lrVar.x(key, g2);
                    i2 += g2.d;
                }
                c16Var = new c16(lrVar.e(true), i2);
            }
        }
        f = c16Var;
        fn1 fn1Var = fn1.d;
        fn1 fn1Var2 = fn1.e;
        fn1Var2.getClass();
        gn1 gn1Var = new gn1(fn1Var2);
        fn1Var.getClass();
        g = new en1(new en1(new en1(fn1Var, gn1Var), new in1(' ', (byte) 1)), ln1.a("()<>@,;:\\\"/[]?=").c());
        ln1.a("\"\\\r").c().getClass();
        ln1.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a("audio", "*");
        a("video", "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a("audio", "mp4");
        a("audio", "mpeg");
        a("audio", "ogg");
        a("audio", "webm");
        a("audio", "l16");
        a("audio", "l24");
        a("audio", "basic");
        a("audio", "aac");
        a("audio", "vorbis");
        a("audio", "x-ms-wma");
        a("audio", "x-ms-wax");
        a("audio", "vnd.rn-realaudio");
        a("audio", "vnd.wave");
        a("video", "mp4");
        a("video", "mpeg");
        a("video", "ogg");
        a("video", "quicktime");
        a("video", "webm");
        a("video", "x-ms-wmv");
        a("video", "x-flv");
        a("video", "3gpp");
        a("video", "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new lo4(new ly2("; "), (byte) 12);
    }

    public zd7(String str, String str2, c16 c16Var) {
        this.a = str;
        this.b = str2;
        this.c = c16Var;
    }

    public static void a(String str, String str2) {
        zd7 zd7Var = new zd7(str, str2, w94.h);
        h.put(zd7Var, zd7Var);
    }

    public static zd7 b(String str, String str2) {
        zd7 zd7Var = new zd7(str, str2, f);
        h.put(zd7Var, zd7Var);
        StandardCharsets.UTF_8.getClass();
        return zd7Var;
    }

    public final sy6 c() {
        return new sy6(this.c.a(), new up4(new p61((byte) 13), (byte) 17));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof zd7) {
                zd7 zd7Var = (zd7) obj;
                if (this.a.equals(zd7Var.a) && this.b.equals(zd7Var.b) && c().equals(zd7Var.c())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 == 0) {
            int hashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
            this.e = hashCode;
            return hashCode;
        }
        return i2;
    }

    public final String toString() {
        String str = this.d;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append('/');
            sb.append(this.b);
            c16 c16Var = this.c;
            if (c16Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new bx7(c16Var, new up4(new p61((byte) 12), (byte) 17)).g();
                lo4 lo4Var = j;
                lo4Var.getClass();
                try {
                    lo4Var.E0(sb, g2.iterator());
                } catch (IOException e) {
                    ft7.h(e);
                    return null;
                }
            }
            String sb2 = sb.toString();
            this.d = sb2;
            return sb2;
        }
        return str;
    }
}
