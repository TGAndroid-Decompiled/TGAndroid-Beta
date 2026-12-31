package org.telegram.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
public final class WidgetConformanceActivity extends Activity {
    @Override
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        super.onCreate(bundle);
        boolean z = n21.a;
        finish();
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (!intent.getBooleanExtra("clearHeights", false)) {
            if (intent.getStringExtra("profile") == null) {
                return;
            }
            long longExtra = intent.getLongExtra("bot", 0L);
            String stringExtra = intent.getStringExtra("botUsername");
            if (longExtra == 0 && stringExtra != null) {
                gg7.w1(zhf.w0).g2(stringExtra);
            }
            boolean z = n21.a;
            return;
        }
        for (int i = 0; i < 4; i++) {
            if (zhf.h(i).o()) {
                wi7 c0 = wi7.c0(i);
                c0.a.b(new sg7(c0, (byte) 3));
            }
        }
        Log.i("WidgetConformance", "widget heights cleared");
    }
}
