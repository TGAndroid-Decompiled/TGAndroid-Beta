package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;
public class ApplicationLoaderImpl extends a {
    @Override
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            ud4.s(null, document);
            ud4.H(yfc.t0);
            File L = ud4.L(document, null, true, true);
            z = L.exists();
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    a.d();
                    intent.setDataAndType(FileProvider.c(activity, "org.telegram.messenger.beta.provider", L), "application/vnd.android.package-archive");
                } else {
                    intent.setDataAndType(Uri.fromFile(L), "application/vnd.android.package-archive");
                }
                try {
                    activity.startActivityForResult(intent, 500);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        return z;
    }
}
