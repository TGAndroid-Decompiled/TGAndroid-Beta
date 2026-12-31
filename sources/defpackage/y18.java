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
public final class y18 {
    public static final y18 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final nw3 d;

    static {
        y18 y18Var = new y18("roboto", "PhotoEditorTypefaceRoboto", new nw3((w18) new xi7((byte) 21)));
        e = y18Var;
        f = Arrays.asList(y18Var, new y18("italic", "PhotoEditorTypefaceItalic", new nw3((w18) new xi7((byte) 22))), new y18("serif", "PhotoEditorTypefaceSerif", new nw3((w18) new xi7((byte) 23))), new y18("condensed", "PhotoEditorTypefaceCondensed", new nw3((w18) new xi7((byte) 24))), new y18("mono", "PhotoEditorTypefaceMono", new nw3((w18) new xi7((byte) 25))), new y18("mw_bold", "PhotoEditorTypefaceMerriweather", new nw3((w18) new xi7((byte) 26))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public y18(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new nw3(new w18() {
            @Override
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        });
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList == null) {
            if (arrayList == null && !i) {
                i = true;
                Utilities.i.b(new uj6((byte) 13));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y18.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, x18 x18Var) {
        Charset charset;
        if (x18Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + x18Var.d);
        byte[] bArr = new byte[x18Var.c];
        randomAccessFile.read(bArr);
        if (x18Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        nw3 nw3Var = this.d;
        Typeface typeface = (Typeface) nw3Var.c;
        if (typeface == null) {
            Typeface a = ((w18) nw3Var.b).a();
            nw3Var.c = a;
            return a;
        }
        return typeface;
    }

    public y18(String str, String str2, nw3 nw3Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = nw3Var;
    }
}
