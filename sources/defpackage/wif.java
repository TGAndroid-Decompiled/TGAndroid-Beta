package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class wif {
    public static final dk6 i = new dk6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static wif k;
    public final uje a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final vg9 e = new vg9(Looper.getMainLooper(), (byte) 3);
    public final r1e d = new r1e(this, (byte) 2);

    public wif(SharedPreferences sharedPreferences, uje ujeVar, String str) {
        this.b = sharedPreferences;
        this.a = ujeVar;
        this.c = str;
    }

    public static void a(yef yefVar) {
        wif wifVar;
        if (uje.j && (wifVar = k) != null) {
            SharedPreferences sharedPreferences = wifVar.b;
            String num = Integer.toString(yefVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = j10.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = j10.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            wifVar.f.add(yefVar);
            wifVar.e.post(wifVar.d);
        }
    }

    public static yef b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return yef.CAF_CAST_BUTTON;
                case 2:
                    return yef.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return yef.CAF_MINI_CONTROLLER;
                case 4:
                    return yef.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return yef.CAST_CONTEXT;
                case 6:
                    return yef.IMAGE_CACHE;
                case 7:
                    return yef.IMAGE_PICKER;
                case 8:
                    return yef.AD_BREAK_PARSER;
                case 9:
                    return yef.UI_STYLE;
                case 10:
                    return yef.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return yef.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return yef.PAUSE_CONTROLLER;
                case 13:
                    return yef.SEEK_CONTROLLER;
                case 14:
                    return yef.STREAM_VOLUME;
                case 15:
                    return yef.UI_MEDIA_CONTROLLER;
                case 16:
                    return yef.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return yef.PRECACHE;
                case 18:
                    return yef.INSTRUCTIONS_VIEW;
                case 19:
                    return yef.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return yef.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return yef.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return yef.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return yef.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return yef.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return yef.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return yef.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return yef.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return yef.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return yef.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return yef.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return yef.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return yef.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return yef.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return yef.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return yef.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return yef.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return yef.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return yef.CAST_BUTTON_DELEGATE;
                case 39:
                    return yef.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return yef.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return yef.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return yef.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return yef.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return yef.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return yef.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return yef.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return yef.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return yef.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return yef.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return yef.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return yef.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return yef.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return yef.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return yef.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return yef.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return yef.DEVELOPER_FEATURE_FLAG_UNKNOWN;
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}
