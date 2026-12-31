package org.telegram.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public class ShareActivity extends Activity {
    public static final int b = 0;
    public bia a;

    @Override
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        pm.v(this, getResources().getConfiguration());
        pm.w3(getWindow());
        requestWindowFeature(1);
        setTheme(2131755339);
        super.onCreate(bundle);
        setContentView(new View(this), new ViewGroup.LayoutParams(-1, -1));
        Intent intent = getIntent();
        if (intent != null && "android.intent.action.VIEW".equals(intent.getAction()) && intent.getData() != null) {
            Uri data = intent.getData();
            String scheme = data.getScheme();
            String uri = data.toString();
            String queryParameter = data.getQueryParameter("hash");
            if ("tgb".equals(scheme) && uri.toLowerCase().startsWith("tgb://share_game_score") && !TextUtils.isEmpty(queryParameter)) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("botshare", 0);
                String string = sharedPreferences.getString(queryParameter + "_m", null);
                if (TextUtils.isEmpty(string)) {
                    finish();
                    return;
                }
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                fac TLdeserialize = fac.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                if (TLdeserialize == null) {
                    finish();
                    return;
                }
                kvd.b(TLdeserialize, serializedData, 0L);
                serializedData.cleanup();
                String string2 = sharedPreferences.getString(queryParameter + "_link", null);
                z77 z77Var = new z77(zhf.w0, TLdeserialize, false, true);
                z77Var.k.with_my_score = true;
                try {
                    bia B0 = bia.B0(this, z77Var, null, false, string2);
                    this.a = B0;
                    B0.setCanceledOnTouchOutside(true);
                    this.a.setOnDismissListener(new of8(this, (byte) 8));
                    this.a.show();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    finish();
                    return;
                }
            }
            finish();
            return;
        }
        finish();
    }

    @Override
    public final void onPause() {
        super.onPause();
        try {
            bia biaVar = this.a;
            if (biaVar != null && biaVar.isShowing()) {
                this.a.dismiss();
                this.a = null;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
