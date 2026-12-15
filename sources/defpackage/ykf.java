package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class ykf {
    public static final bl6 i = new bl6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static ykf k;
    public final xle a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ai9 e = new ai9(Looper.getMainLooper(), (byte) 3);
    public final t3e d = new t3e(this, (byte) 3);

    public ykf(SharedPreferences sharedPreferences, xle xleVar, String str) {
        this.b = sharedPreferences;
        this.a = xleVar;
        this.c = str;
    }

    public static void a(ahf ahfVar) {
        ykf ykfVar;
        if (xle.j && (ykfVar = k) != null) {
            SharedPreferences sharedPreferences = ykfVar.b;
            String num = Integer.toString(ahfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(j2)) {
                j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(j2, System.currentTimeMillis()).apply();
            ykfVar.f.add(ahfVar);
            ykfVar.e.post(ykfVar.d);
        }
    }

    public static ahf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return ahf.CAF_CAST_BUTTON;
                case 2:
                    return ahf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return ahf.CAF_MINI_CONTROLLER;
                case 4:
                    return ahf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return ahf.CAST_CONTEXT;
                case 6:
                    return ahf.IMAGE_CACHE;
                case 7:
                    return ahf.IMAGE_PICKER;
                case 8:
                    return ahf.AD_BREAK_PARSER;
                case 9:
                    return ahf.UI_STYLE;
                case 10:
                    return ahf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return ahf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return ahf.PAUSE_CONTROLLER;
                case 13:
                    return ahf.SEEK_CONTROLLER;
                case 14:
                    return ahf.STREAM_VOLUME;
                case 15:
                    return ahf.UI_MEDIA_CONTROLLER;
                case 16:
                    return ahf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return ahf.PRECACHE;
                case 18:
                    return ahf.INSTRUCTIONS_VIEW;
                case 19:
                    return ahf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return ahf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return ahf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return ahf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return ahf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return ahf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return ahf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return ahf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return ahf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return ahf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return ahf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return ahf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return ahf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return ahf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return ahf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return ahf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return ahf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return ahf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return ahf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return ahf.CAST_BUTTON_DELEGATE;
                case 39:
                    return ahf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return ahf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return ahf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return ahf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return ahf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return ahf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return ahf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return ahf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return ahf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return ahf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return ahf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return ahf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return ahf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return ahf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return ahf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return ahf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return ahf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return ahf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
