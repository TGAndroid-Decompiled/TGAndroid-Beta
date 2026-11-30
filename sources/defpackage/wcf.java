package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class wcf {
    public static final mf6 i = new mf6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static wcf k;
    public final tde a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final jb9 e = new jb9(Looper.getMainLooper(), (byte) 3);
    public final ake d = new ake(this, (byte) 1);

    public wcf(SharedPreferences sharedPreferences, tde tdeVar, String str) {
        this.b = sharedPreferences;
        this.a = tdeVar;
        this.c = str;
    }

    public static void a(y8f y8fVar) {
        wcf wcfVar;
        if (tde.j && (wcfVar = k) != null) {
            SharedPreferences sharedPreferences = wcfVar.b;
            String num = Integer.toString(y8fVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            wcfVar.f.add(y8fVar);
            wcfVar.e.post(wcfVar.d);
        }
    }

    public static y8f b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return y8f.CAF_CAST_BUTTON;
                case 2:
                    return y8f.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return y8f.CAF_MINI_CONTROLLER;
                case 4:
                    return y8f.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return y8f.CAST_CONTEXT;
                case 6:
                    return y8f.IMAGE_CACHE;
                case 7:
                    return y8f.IMAGE_PICKER;
                case 8:
                    return y8f.AD_BREAK_PARSER;
                case 9:
                    return y8f.UI_STYLE;
                case 10:
                    return y8f.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return y8f.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return y8f.PAUSE_CONTROLLER;
                case 13:
                    return y8f.SEEK_CONTROLLER;
                case 14:
                    return y8f.STREAM_VOLUME;
                case 15:
                    return y8f.UI_MEDIA_CONTROLLER;
                case 16:
                    return y8f.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return y8f.PRECACHE;
                case 18:
                    return y8f.INSTRUCTIONS_VIEW;
                case 19:
                    return y8f.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return y8f.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return y8f.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return y8f.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return y8f.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return y8f.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return y8f.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return y8f.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return y8f.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return y8f.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return y8f.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return y8f.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return y8f.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return y8f.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return y8f.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return y8f.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return y8f.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return y8f.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return y8f.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return y8f.CAST_BUTTON_DELEGATE;
                case 39:
                    return y8f.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return y8f.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return y8f.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return y8f.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return y8f.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return y8f.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return y8f.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return y8f.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return y8f.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return y8f.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return y8f.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return y8f.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return y8f.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return y8f.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return y8f.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return y8f.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return y8f.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return y8f.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
