package defpackage;

import android.view.View;
public abstract class vzg {
    public static dc7 a(View view) {
        if (view instanceof pd2) {
            return ((pd2) view).getMessageObject();
        }
        if (view instanceof pm1) {
            return ((pm1) view).getMessageObject();
        }
        return null;
    }

    public static dc7 b(View view) {
        if (view instanceof pd2) {
            return ((pd2) view).getPrimaryMessageObject();
        }
        if (view instanceof pm1) {
            return ((pm1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof pd2) && !(view instanceof pm1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof pd2) {
            if (((pd2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof pm1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof pd2) {
            ((pd2) view).setShowTopic(z);
        } else if (view instanceof pm1) {
            ((pm1) view).setShowTopic(z);
        }
    }
}
