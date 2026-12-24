package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class w1c {
    public final String a;
    public final String b;

    public w1c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(w1c w1cVar, w1c w1cVar2) {
        if (w1cVar == w1cVar2) {
            return true;
        }
        if (w1cVar != null && w1cVar2 != null) {
            return w1cVar.equals(w1cVar2);
        }
        return false;
    }

    public static w1c c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new w1c(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new w1c(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static w1c d(String str) {
        return new w1c(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof w1c) {
            w1c w1cVar = (w1c) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = w1cVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, w1cVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.a;
        if (str != null) {
            i = str.replace("️", "").hashCode();
        } else {
            i = 0;
        }
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i ^ i2;
    }
}
