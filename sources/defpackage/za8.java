package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.Utilities;
public final class za8 {
    public static final za8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final lu4 d;

    static {
        za8 za8Var = new za8("roboto", "PhotoEditorTypefaceRoboto", new lu4(new tr7((byte) 22), (byte) 17));
        e = za8Var;
        f = Arrays.asList(za8Var, new za8("italic", "PhotoEditorTypefaceItalic", new lu4(new tr7((byte) 23), (byte) 17)), new za8("serif", "PhotoEditorTypefaceSerif", new lu4(new tr7((byte) 24), (byte) 17)), new za8("condensed", "PhotoEditorTypefaceCondensed", new lu4(new tr7((byte) 25), (byte) 17)), new za8("mono", "PhotoEditorTypefaceMono", new lu4(new tr7((byte) 26), (byte) 17)), new za8("mw_bold", "PhotoEditorTypefaceMerriweather", new lu4(new tr7((byte) 27), (byte) 17)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public za8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new lu4(new xa8() {
            @Override
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        }, (byte) 17);
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList == null) {
            if (arrayList == null && !i) {
                i = true;
                Utilities.i.b(new us6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za8.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, ya8 ya8Var) {
        Charset charset;
        if (ya8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + ya8Var.d);
        byte[] bArr = new byte[ya8Var.c];
        randomAccessFile.read(bArr);
        if (ya8Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        lu4 lu4Var = this.d;
        Typeface typeface = (Typeface) lu4Var.c;
        if (typeface == null) {
            Typeface a = ((xa8) lu4Var.b).a();
            lu4Var.c = a;
            return a;
        }
        return typeface;
    }

    public za8(String str, String str2, lu4 lu4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = lu4Var;
    }
}
