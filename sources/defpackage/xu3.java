package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
public final class xu3 {
    public static final ArrayList c = new ArrayList();
    public final CharsetEncoder[] a;
    public final int b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i = 0; i < 20; i++) {
            String str = strArr[i];
            gl1 gl1Var = (gl1) gl1.e.get(str);
            if (gl1Var != null && gl1Var.b == null && !Charset.isSupported(gl1Var.name())) {
                gl1Var = null;
            }
            if (gl1Var != null) {
                try {
                    c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public xu3(String str, Charset charset) {
        boolean z;
        int i;
        String str2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i2 = 0;
        if (charset != null && charset.name().startsWith("UTF")) {
            z = true;
        } else {
            z = false;
        }
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i3);
            boolean c2 = c(i3, str);
            if (c2) {
                str2 = str.substring(i3, i3 + 2);
            } else {
                str2 = null;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                CharsetEncoder charsetEncoder = (CharsetEncoder) obj;
                if (str2 != null) {
                    if (charsetEncoder.canEncode(str2)) {
                        z2 = true;
                        break;
                    }
                } else {
                    if (charAt != 65535 && !b(charsetEncoder, charAt)) {
                    }
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            if (!z2) {
                ArrayList arrayList2 = c;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    CharsetEncoder charsetEncoder2 = (CharsetEncoder) obj2;
                    if (str2 != null) {
                        if (charsetEncoder2.canEncode(str2)) {
                            arrayList.add(charsetEncoder2);
                            z2 = true;
                            break;
                        }
                    } else if (b(charsetEncoder2, charAt)) {
                        arrayList.add(charsetEncoder2);
                        z2 = true;
                        break;
                    }
                }
            }
            z = z2 ? z : true;
            if (c2) {
                i3++;
            }
            i3++;
        }
        if (arrayList.size() == 1 && !z) {
            this.a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        } else {
            this.a = new CharsetEncoder[arrayList.size() + 2];
            int size3 = arrayList.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList.get(i7);
                i7++;
                this.a[i6] = (CharsetEncoder) obj3;
                i6++;
            }
            this.a[i6] = StandardCharsets.UTF_8.newEncoder();
            this.a[i6 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.a;
                if (i2 < charsetEncoderArr.length) {
                    if (charsetEncoderArr[i2] != null && charset.name().equals(this.a[i2].charset().name())) {
                        i = i2;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        this.b = i;
    }

    public static boolean b(CharsetEncoder charsetEncoder, char c2) {
        if (!charsetEncoder.canEncode(c2)) {
            return false;
        }
        Charset charset = charsetEncoder.charset();
        if (charset.equals(xfb.b)) {
            if (c2 == '\\' || c2 == '~' || c2 == 165 || c2 == 8254) {
                String valueOf = String.valueOf(c2);
                return valueOf.equals(new String(valueOf.getBytes(charset), charset));
            }
            return true;
        }
        return true;
    }

    public static boolean c(int i, String str) {
        int i2 = i + 1;
        if (i2 < str.length() && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i2))) {
            return true;
        }
        return false;
    }

    public final boolean a(int i, String str) {
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = this.a;
        if (length == 1) {
            return b(charsetEncoderArr[i], str.charAt(0));
        }
        return charsetEncoderArr[i].canEncode(str);
    }
}
