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
        boolean z = z21.a;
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
                mk7.w1(t9f.w0).g2(stringExtra);
            }
            boolean z = z21.a;
            return;
        }
        for (int i = 0; i < 4; i++) {
            if (t9f.h(i).o()) {
                cn7 c0 = cn7.c0(i);
                c0.a.b(new rk7(c0, (byte) 0));
            }
        }
        Log.i("WidgetConformance", "widget heights cleared");
    }
}
