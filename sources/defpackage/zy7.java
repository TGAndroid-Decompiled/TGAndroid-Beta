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
public final class zy7 {
    public static final zy7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final wn4 d;

    static {
        zy7 zy7Var = new zy7("roboto", "PhotoEditorTypefaceRoboto", new wn4((xy7) new xr7((byte) 12)));
        e = zy7Var;
        f = Arrays.asList(zy7Var, new zy7("italic", "PhotoEditorTypefaceItalic", new wn4((xy7) new xr7((byte) 13))), new zy7("serif", "PhotoEditorTypefaceSerif", new wn4((xy7) new xr7((byte) 14))), new zy7("condensed", "PhotoEditorTypefaceCondensed", new wn4((xy7) new xr7((byte) 15))), new zy7("mono", "PhotoEditorTypefaceMono", new wn4((xy7) new xr7((byte) 16))), new zy7("mw_bold", "PhotoEditorTypefaceMerriweather", new wn4((xy7) new xr7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public zy7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new wn4(new xy7() {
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
                Utilities.i.c(new zi6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy7.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, yy7 yy7Var) {
        Charset charset;
        if (yy7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + yy7Var.d);
        byte[] bArr = new byte[yy7Var.c];
        randomAccessFile.read(bArr);
        if (yy7Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        wn4 wn4Var = this.d;
        Typeface typeface = (Typeface) wn4Var.c;
        if (typeface == null) {
            Typeface a = ((xy7) wn4Var.b).a();
            wn4Var.c = a;
            return a;
        }
        return typeface;
    }

    public zy7(String str, String str2, wn4 wn4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = wn4Var;
    }
}
