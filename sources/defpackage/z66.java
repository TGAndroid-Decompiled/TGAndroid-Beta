package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class z66 {
    public static final int a = 0;

    static {
        kt5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                eg6.i(to9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static dy6 b(by6 by6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        pm4 pm4Var = new pm4((byte) 15);
        pm4Var.d0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = by6Var.a;
        Bundle bundle = by6Var.K;
        Integer num = by6Var.q;
        Uri uri2 = by6Var.n;
        if (charSequence != null) {
            pm4Var.f0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = by6Var.e;
        if (charSequence2 != null) {
            pm4Var.f0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = by6Var.f;
        if (charSequence3 != null) {
            pm4Var.f0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = by6Var.g;
        if (charSequence4 != null) {
            pm4Var.f0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = by6Var.b;
        if (charSequence5 != null) {
            pm4Var.f0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = by6Var.c;
        if (charSequence6 != null) {
            pm4Var.f0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = by6Var.d;
        if (charSequence7 != null) {
            pm4Var.f0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = by6Var.u;
        if (num2 != null) {
            pm4Var.b0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = by6Var.A;
        if (charSequence8 != null) {
            pm4Var.f0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = by6Var.B;
        if (charSequence9 != null) {
            pm4Var.f0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            pm4Var.d0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            pm4Var.d0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            pm4Var.d0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            pm4Var.d0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            pm4Var.a0("android.media.metadata.DISPLAY_ICON", bitmap);
            pm4Var.a0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            pm4Var.b0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = by6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        pm4Var.b0(j, "android.media.metadata.DURATION");
        w99 d = d(by6Var.i);
        if (d != null) {
            pm4Var.c0("android.media.metadata.USER_RATING", d);
        }
        w99 d2 = d(by6Var.j);
        if (d2 != null) {
            pm4Var.c0("android.media.metadata.RATING", d2);
        }
        Integer num3 = by6Var.J;
        if (num3 != null) {
            pm4Var.b0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        pm4Var.b0(((Number) obj).longValue(), str2);
                    }
                } else {
                    pm4Var.f0((CharSequence) obj, str2);
                }
            }
        }
        return new dy6((Bundle) pm4Var.a);
    }

    public static u99 c(w99 w99Var) {
        if (w99Var != null) {
            float f = w99Var.b;
            int i = w99Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (w99Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new ek5(z);
                    }
                    return new ek5();
                case 2:
                    if (w99Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new ezb(z);
                    }
                    return new ezb();
                case 3:
                    if (w99Var.b()) {
                        return new u2b(3, w99Var.a());
                    }
                    return new u2b(3);
                case 4:
                    if (w99Var.b()) {
                        return new u2b(4, w99Var.a());
                    }
                    return new u2b(4);
                case 5:
                    if (w99Var.b()) {
                        return new u2b(5, w99Var.a());
                    }
                    return new u2b(5);
                case 6:
                    if (w99Var.b()) {
                        return new jd8((i == 6 && w99Var.b()) ? -1.0f : -1.0f);
                    }
                    return new jd8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static w99 d(u99 u99Var) {
        if (u99Var != null) {
            int e = e(u99Var);
            if (!u99Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new w99(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((ek5) u99Var).c) {
                        f = 1.0f;
                    }
                    return new w99(1, f);
                case 2:
                    if (((ezb) u99Var).c) {
                        f = 1.0f;
                    }
                    return new w99(2, f);
                case 3:
                case 4:
                case 5:
                    return w99.d(((u2b) u99Var).c, e);
                case 6:
                    return w99.c(((jd8) u99Var).b);
            }
        }
        return null;
    }

    public static int e(u99 u99Var) {
        if (u99Var instanceof ek5) {
            return 1;
        }
        if (u99Var instanceof ezb) {
            return 2;
        }
        if (u99Var instanceof u2b) {
            int i = ((u2b) u99Var).b;
            int i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return i2;
        } else if (u99Var instanceof jd8) {
            return 6;
        } else {
            return 0;
        }
    }
}
