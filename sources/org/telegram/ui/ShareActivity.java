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
import org.telegram.tgnet.TLRPC;
public class ShareActivity extends Activity {
    public static final int b = 0;
    public noa a;

    @Override
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        nm.v(this, getResources().getConfiguration());
        nm.w3(getWindow());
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
                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                if (TLdeserialize == null) {
                    finish();
                    return;
                }
                TLdeserialize.readAttachPath(serializedData, 0L);
                serializedData.cleanup();
                String string2 = sharedPreferences.getString(queryParameter + "_link", null);
                dc7 dc7Var = new dc7(t9f.w0, TLdeserialize, false, true);
                dc7Var.k.with_my_score = true;
                try {
                    noa C0 = noa.C0(this, dc7Var, null, false, string2);
                    this.a = C0;
                    C0.setCanceledOnTouchOutside(true);
                    this.a.setOnDismissListener(new jk8(this, (byte) 8));
                    this.a.show();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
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
            noa noaVar = this.a;
            if (noaVar != null && noaVar.isShowing()) {
                this.a.dismiss();
                this.a = null;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
