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
public final class z77 {
    public static final mv5 f;
    public static final hl1 g;
    public static final HashMap h;
    public static final z77 i;
    public static final zd3 j;
    public final String a;
    public final String b;
    public final mv5 c;
    public String d;
    public int e;

    static {
        mv5 mv5Var;
        String c = b6e.c(StandardCharsets.UTF_8.name());
        uae.a("charset", c);
        ur2 b = ur2.b();
        ev5 ev5Var = (ev5) b.get("charset");
        if (ev5Var == null) {
            jv5 jv5Var = lv5.b;
            uae.b(4, "expectedSize");
            ev5Var = new dv5(4);
            b.put("charset", ev5Var);
        }
        ev5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            mv5Var = u54.h;
        } else {
            rr2 rr2Var = (rr2) entrySet;
            kq kqVar = new kq(rr2Var.b.size());
            Iterator it = rr2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                gk9 f2 = ((iv5) entry.getValue()).f();
                kqVar.x(key, f2);
                i2 += f2.d;
            }
            mv5Var = new mv5(kqVar.d(true), i2);
        }
        f = mv5Var;
        il1 il1Var = il1.d;
        il1 il1Var2 = il1.e;
        il1Var2.getClass();
        jl1 jl1Var = new jl1(il1Var2);
        il1Var.getClass();
        g = new hl1(new hl1(new hl1(il1Var, jl1Var), new ll1(' ', (byte) 1)), ol1.a("()<>@,;:\\\"/[]?=").c());
        ol1.a("\"\\\r").c().getClass();
        ol1.a(" \t\r\n");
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
        j = new zd3(new o36("; "));
    }

    public z77(String str, String str2, mv5 mv5Var) {
        this.a = str;
        this.b = str2;
        this.c = mv5Var;
    }

    public static void a(String str, String str2) {
        z77 z77Var = new z77(str, str2, u54.h);
        h.put(z77Var, z77Var);
    }

    public static z77 b(String str, String str2) {
        z77 z77Var = new z77(str, str2, f);
        h.put(z77Var, z77Var);
        StandardCharsets.UTF_8.getClass();
        return z77Var;
    }

    public final qs6 c() {
        return new qs6(this.c.a(), new pr4(new v41((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z77) {
                z77 z77Var = (z77) obj;
                if (this.a.equals(z77Var.a) && this.b.equals(z77Var.b) && c().equals(z77Var.c())) {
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
            mv5 mv5Var = this.c;
            if (mv5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new xq7(mv5Var, new pr4(new v41((byte) 12), (byte) 14)).g();
                zd3 zd3Var = j;
                zd3Var.getClass();
                try {
                    zd3Var.A0(sb, g2.iterator());
                } catch (IOException e) {
                    o67.b(e);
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
