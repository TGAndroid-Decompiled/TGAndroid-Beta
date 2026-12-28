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
        boolean z = y21.a;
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
                gj7.w1(b6f.w0).g2(stringExtra);
            }
            boolean z = y21.a;
            return;
        }
        for (int i = 0; i < 4; i++) {
            if (b6f.h(i).o()) {
                xl7 b0 = xl7.b0(i);
                b0.a.b(new lj7(b0, (byte) 0));
            }
        }
        Log.i("WidgetConformance", "widget heights cleared");
    }
}
