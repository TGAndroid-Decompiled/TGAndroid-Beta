package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;
public final class xx6 {
    public final Bundle a;

    public xx6(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        z17.E(bundle);
    }

    public static boolean f(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return false;
        }
        return true;
    }

    public static String k(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    public final boolean a(String str) {
        String e = e(str);
        if (!"1".equals(e) && !Boolean.parseBoolean(e)) {
            return false;
        }
        return true;
    }

    public final Integer b(String str) {
        String e = e(str);
        if (!TextUtils.isEmpty(e)) {
            try {
                return Integer.valueOf(Integer.parseInt(e));
            } catch (NumberFormatException unused) {
                Log.w("NotificationParams", "Couldn't parse value of " + k(str) + "(" + e + ") into an int");
                return null;
            }
        }
        return null;
    }

    public final JSONArray c(String str) {
        String e = e(str);
        if (!TextUtils.isEmpty(e)) {
            try {
                return new JSONArray(e);
            } catch (JSONException unused) {
                Log.w("NotificationParams", "Malformed JSON for key " + k(str) + ": " + e + ", falling back to default");
                return null;
            }
        }
        return null;
    }

    public final String d(Resources resources, String str, String str2) {
        String[] strArr;
        String e = e(str2);
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String e2 = e(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(e2)) {
            return null;
        }
        int identifier = resources.getIdentifier(e2, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", k(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray c = c(str2.concat("_loc_args"));
        if (c == null) {
            strArr = null;
        } else {
            int length = c.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = c.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e3) {
            Log.w("NotificationParams", "Missing format argument for " + k(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e3);
            return null;
        }
    }

    public final String e(String str) {
        String replace;
        Bundle bundle = this.a;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            if (!str.startsWith("gcm.n.")) {
                replace = str;
            } else {
                replace = str.replace("gcm.n.", "gcm.notification.");
            }
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    public final Bundle g() {
        Bundle bundle = this.a;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public final void h(String str, Bitmap bitmap) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey(str) && ((Integer) ctVar.get(str)).intValue() != 2) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            this.a.putParcelable(str, bitmap);
        }
    }

    public final void i(long j) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey("android.media.metadata.DURATION") && ((Integer) ctVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            zf6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            this.a.putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void j(String str, String str2) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey(str) && ((Integer) ctVar.get(str)).intValue() != 1) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a String"));
        } else {
            this.a.putCharSequence(str, str2);
        }
    }

    public xx6() {
        this.a = new Bundle();
    }

    public xx6(Bundle bundle) {
        this.a = new Bundle(bundle);
    }
}
